package ar.com.wallet.down.finanzas.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class TransferenciaDTO {

    private Long cuentaOrigenId;
    private Long cuentaDestinoId;
    private BigDecimal monto;
}
