package ar.com.wallet.down.finanzas.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ar.com.wallet.down.finanzas.model.Cuenta;
import ar.com.wallet.down.finanzas.model.TipoTransaccion;
import ar.com.wallet.down.finanzas.model.Transaccion;
import ar.com.wallet.down.finanzas.repository.CuentaRepository;
import ar.com.wallet.down.finanzas.repository.TransaccionRepository;
import jakarta.transaction.Transactional;

@Service

public class TransaccionService {

    @Autowired
    private CuentaRepository cuentaRepository;

    @Autowired
    private TransaccionRepository transaccionRepository;

    @Transactional
    public void realizarTransferencia(Long idOrigen, Long idDestino, BigDecimal monto) {
        // Buscar Cuentas
        Cuenta origen = cuentaRepository.findById(idOrigen)
                .orElseThrow(() -> new RuntimeException("Cuenta Origen no encontrada"));
        Cuenta destino = cuentaRepository.findById(idDestino)
                .orElseThrow(() -> new RuntimeException("Cuenta Destino no encontrada"));

        // Validar saldo suficiente
        if (origen.getSaldo().compareTo(monto) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }

        // Ejecutar transferencia
        origen.setSaldo(origen.getSaldo().subtract(monto));
        destino.setSaldo(destino.getSaldo().add(monto));

        // Registrar transacciones
        // Registrar transacción SALIDA (Origen)
        Transaccion tOrigen = new Transaccion();
        tOrigen.setMonto(monto.negate()); // Opcional: mostrar negativo para salida
        tOrigen.setFecha(LocalDateTime.now());
        tOrigen.setTipo(TipoTransaccion.TRANSFERENCIA);
        tOrigen.setCuenta(origen);
        tOrigen.setDescripcion("Transferencia a " + destino.getUsuario().getNombre());

        // Registrar transacción ENTRADA (Destino)
        Transaccion tDestino = new Transaccion();
        tDestino.setMonto(monto);
        tDestino.setFecha(LocalDateTime.now());
        tDestino.setTipo(TipoTransaccion.TRANSFERENCIA);
        tDestino.setCuenta(destino);
        tDestino.setDescripcion("Transferencia recibida de " + origen.getUsuario().getNombre());

        // Guardar transacciones
        cuentaRepository.save(origen);
        cuentaRepository.save(destino);
        transaccionRepository.save(tOrigen);
        transaccionRepository.save(tDestino);

    }
}
