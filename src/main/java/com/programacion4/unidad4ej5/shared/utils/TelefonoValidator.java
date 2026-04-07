package com.programacion4.unidad4ej5.shared.utils;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.math.BigInteger;
import java.util.regex.Pattern;

public class TelefonoValidator implements ConstraintValidator<ValidTelefono, BigInteger> {

    // Ajustá el regex según el formato que necesites
    private static final Pattern TELEFONO_PATTERN = Pattern.compile("^\\d{10,13}$");

    @Override
    public boolean isValid(BigInteger value, ConstraintValidatorContext context) {
        if (value == null) return false;
        return TELEFONO_PATTERN.matcher(value.toString()).matches();
    }
}
