package com.programacion4.unidad4ej5.feature.membresia.mappers;

import com.programacion4.unidad4ej5.feature.membresia.dtos.request.PagoRequestDto;
import com.programacion4.unidad4ej5.feature.membresia.dtos.response.PagoResponseDto;
import com.programacion4.unidad4ej5.feature.membresia.model.Pago;
import org.springframework.stereotype.Component;

@Component
public class PagoMapper {

    public Pago toEntity(PagoRequestDto dto) {
        Pago pago = new Pago();
        pago.setMonto(dto.getMonto());
        pago.setCodigoTransaccion(dto.getCodigoTransaccion());
        pago.setFechaVencimiento(dto.getFechaVencimiento());
        pago.setTipoPago(dto.getTipoPago());
        return pago;
    }

    public PagoResponseDto toResponseDto(Pago pago) {
        PagoResponseDto dto = new PagoResponseDto();
        dto.setId(pago.getId());
        dto.setMonto(pago.getMonto());
        dto.setCodigoTransaccion(pago.getCodigoTransaccion());
        dto.setFechaVencimiento(pago.getFechaVencimiento());
        dto.setTipoPago(pago.getTipoPago());
        return dto;
    }
}
