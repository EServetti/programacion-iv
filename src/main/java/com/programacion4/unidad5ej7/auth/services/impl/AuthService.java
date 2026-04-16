package com.programacion4.unidad5ej7.auth.services.impl;

import com.programacion4.unidad5ej7.auth.dtos.request.LoginRequestDto;
import com.programacion4.unidad5ej7.auth.dtos.request.RegisterRequestDto;
import com.programacion4.unidad5ej7.auth.dtos.response.AuthResponseDto;
import com.programacion4.unidad5ej7.auth.jwt.JwtProperties;
import com.programacion4.unidad5ej7.auth.jwt.JwtService;
import com.programacion4.unidad5ej7.auth.models.RefreshTokenEntity;
import com.programacion4.unidad5ej7.auth.models.UserEntity;
import com.programacion4.unidad5ej7.auth.models.UserRole;
import com.programacion4.unidad5ej7.auth.repository.RefreshTokenRepository;
import com.programacion4.unidad5ej7.auth.repository.UserRepository;
import com.programacion4.unidad5ej7.config.exceptions.InvalidCredentialsException;
import com.programacion4.unidad5ej7.config.exceptions.NotFoundException;
import com.programacion4.unidad5ej7.config.exceptions.UserAlreadyExistsException;

import io.jsonwebtoken.Claims;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.AllArgsConstructor;
import com.programacion4.unidad5ej7.auth.services.interfaces.IAuthService;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class AuthService implements IAuthService {

	private static final String TOKEN_TYPE_BEARER = "Bearer";

	private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;
	private final JwtProperties jwtProperties;


	/**
	 * Registro: rechaza username duplicado, codifica la contraseña y guarda el usuario con rol por defecto.
	 */
	@Transactional
	@Override
	public void register(RegisterRequestDto request) {
		if (userRepository.existsByUsername(request.username())) {
			throw new UserAlreadyExistsException();
		}
		UserEntity user = UserEntity.builder()
				.username(request.username())
				.password(passwordEncoder.encode(request.password()))
				.role(UserRole.ROLE_USER)
				.build();
		userRepository.save(user);
	}

	/**
	 * Login: el {@link AuthenticationManager} valida credenciales; si son correctas se emite un JWT con los
	 * mismos nombres de rol que {@link UserDetails#getAuthorities()}.
	 */
	@Override
	public AuthResponseDto login(LoginRequestDto request) {
		try {
			// Encapsular la autenticación en un try-catch para manejar el caso de credenciales inválidas
			// Si las credenciales son inválidas, se lanza una excepción de tipo InvalidCredentialsException
			Authentication authentication = authenticationManager.authenticate(
				UsernamePasswordAuthenticationToken.unauthenticated(request.username(), request.password())
			);

			// Obtener el usuario autenticado
			UserDetails principal = (UserDetails) authentication.getPrincipal();

			// Obtener los roles del usuario
			var roles = principal.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();

			// Generar el access token
			String accessToken = jwtService.generateAccessToken(principal.getUsername(), roles);

            // Generar el refresh token
            String refreshToken = jwtService.generateRefreshToken(principal.getUsername());

			// Devolver ambos tokens
			return new AuthResponseDto(accessToken, refreshToken, TOKEN_TYPE_BEARER, jwtProperties.accessTokenExpirationMs());

			// Si las credenciales son inválidas, se lanza una excepción de tipo InvalidCredentialsException
		} catch (BadCredentialsException e) {
			throw new InvalidCredentialsException();
		}
	}

    @Override
    public AuthResponseDto refreshAccessToken(String refreshToken) {
        RefreshTokenEntity storedToken = refreshTokenRepository.findByToken(refreshToken)
                .orElseThrow(() -> new InvalidCredentialsException());

        //Si el token expiró, se borra y devuelve una exepción
        if(storedToken.getExpiryDate().isBefore(Instant.now())) {
            refreshTokenRepository.delete(storedToken);
            throw new InvalidCredentialsException();
        }

        //Validar que exista una firma de tipo en el token y que sea "refresh"
        Optional<Claims> claims = jwtService.parseValidClaims(refreshToken);
        if (claims.isEmpty()) {
            throw new InvalidCredentialsException();
        }

        String type = claims.get().get("type", String.class);
        if (!"refresh".equals(type)) {
            throw new InvalidCredentialsException();
        }

        //Obtener roles del usuario
        String username = claims.get().getSubject();
        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado"));

        List<String> roles = List.of("ROLE_" + user.getRole().name());

        //Generar nuevo access token
        String newAccessToken = jwtService.generateAccessToken(username, roles);

        return new AuthResponseDto(
                newAccessToken,
                refreshToken,
                TOKEN_TYPE_BEARER,
                jwtProperties.accessTokenExpirationMs()
        );
    }
}
