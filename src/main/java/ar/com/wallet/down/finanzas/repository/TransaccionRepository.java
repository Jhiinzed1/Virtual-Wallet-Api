package ar.com.wallet.down.finanzas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import ar.com.wallet.down.finanzas.model.Cuenta;
import ar.com.wallet.down.finanzas.model.Transaccion;

public interface TransaccionRepository extends JpaRepository<Transaccion, Long> {
    List<Transaccion> findByCuentaOrderByFechaDesc(Cuenta cuenta);
}
