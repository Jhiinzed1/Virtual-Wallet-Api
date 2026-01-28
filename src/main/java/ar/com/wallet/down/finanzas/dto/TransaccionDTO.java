package ar.com.wallet.down.finanzas.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import ar.com.wallet.down.finanzas.model.TipoTransaccion;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransaccionDTO {
    private Long id;
    private BigDecimal monto;
    private LocalDateTime fecha;
    private TipoTransaccion tipo;
    private String descripcion;

}
