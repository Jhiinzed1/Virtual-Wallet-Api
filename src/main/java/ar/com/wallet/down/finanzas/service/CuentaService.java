package ar.com.wallet.down.finanzas.service;

import ar.com.wallet.down.finanzas.dto.CuentaDTO;
import ar.com.wallet.down.finanzas.model.Cuenta;
import ar.com.wallet.down.finanzas.repository.CuentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ar.com.wallet.down.finanzas.dto.TransaccionDTO;
import ar.com.wallet.down.finanzas.model.Transaccion;
import ar.com.wallet.down.finanzas.repository.TransaccionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.stream.Collectors;
import java.math.BigDecimal;

@Service
public class CuentaService {

    @Autowired
    private CuentaRepository cuentaRepository;

    @Autowired
    private TransaccionRepository transaccionRepository;

    // Método para obtener el detalle de la cuenta transformado a DTO
    public CuentaDTO obtenerDetalle(Long id) {
        Cuenta cuenta = cuentaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cuenta no encontrada"));
        return convertirADto(cuenta);
    }

    // Método para consultar saldo de la cuenta
    public BigDecimal consultarSaldo(Long id) {
        Cuenta cuenta = cuentaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));
        return cuenta.getSaldo();
    }

    // Método para obtener el historial de transacciones
    public List<TransaccionDTO> obtenerHistorial(Long id) {
        Cuenta cuenta = cuentaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cuenta no encontrada"));

        return transaccionRepository.findByCuentaOrderByFechaDesc(cuenta).stream()
                .map(this::convertirTransaccionADto)
                .collect(Collectors.toList());
    }

    // Método interno para Transacciones
    private TransaccionDTO convertirTransaccionADto(Transaccion transaccion) {
        TransaccionDTO dto = new TransaccionDTO();
        dto.setId(transaccion.getId());
        dto.setMonto(transaccion.getMonto());
        dto.setFecha(transaccion.getFecha());
        dto.setTipo(transaccion.getTipo());
        dto.setDescripcion(transaccion.getDescripcion());
        return dto;
    }

    // Mapper interno para mantener la entidad protegida
    private CuentaDTO convertirADto(Cuenta cuenta) {
        CuentaDTO dto = new CuentaDTO();
        dto.setId(cuenta.getId());
        dto.setNumeroCuenta(cuenta.getNumeroCuenta());
        dto.setSaldo(cuenta.getSaldo());
        dto.setNombreTitular(cuenta.getUsuario().getNombre());
        return dto;
    }
}
