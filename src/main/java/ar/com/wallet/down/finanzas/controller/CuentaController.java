package ar.com.wallet.down.finanzas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ar.com.wallet.down.finanzas.dto.CuentaDTO;
import ar.com.wallet.down.finanzas.dto.TransaccionDTO;
import ar.com.wallet.down.finanzas.service.CuentaService;
import java.util.List;

@RestController
@RequestMapping("/api/cuentas")
@CrossOrigin(origins = "*")
public class CuentaController {

    @Autowired
    private CuentaService cuentaService;

    // Endpoint para ver el detalle de la cuenta por ID
    @GetMapping("/{id}")
    public ResponseEntity<CuentaDTO> obtenerDetalleCuenta(@PathVariable Long id) {
        return ResponseEntity.ok(cuentaService.obtenerDetalle(id));
    }

    // Endpoint para ver el historial de transacciones
    @GetMapping("/{id}/transacciones")
    public ResponseEntity<List<TransaccionDTO>> obtenerHistorialCuenta(@PathVariable Long id) {
        return ResponseEntity.ok(cuentaService.obtenerHistorial(id));
    }
}
