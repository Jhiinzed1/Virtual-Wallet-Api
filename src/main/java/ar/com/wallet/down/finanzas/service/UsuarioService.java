package ar.com.wallet.down.finanzas.service;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import ar.com.wallet.down.finanzas.dto.RegistroDTO;
import ar.com.wallet.down.finanzas.dto.UsuarioDTO;
import ar.com.wallet.down.finanzas.model.Cuenta;
import ar.com.wallet.down.finanzas.model.Usuario;
import ar.com.wallet.down.finanzas.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UsuarioDTO obtenerPerfil(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
        return convertirADTO(usuario);

    }

    // Método para crear usuario
    @Transactional
    public UsuarioDTO crearUsuario(RegistroDTO registroDTO) {

        Usuario usuario = new Usuario();
        usuario.setNombre(registroDTO.getNombre());
        usuario.setEmail(registroDTO.getEmail());
        usuario.setPassword(passwordEncoder.encode(registroDTO.getPassword()));

        Cuenta cuenta = new Cuenta();
        cuenta.setSaldo(new BigDecimal(1000));
        cuenta.setNumeroCuenta("CUE-" + System.currentTimeMillis());
        cuenta.setUsuario(usuario);

        usuario.setCuenta(cuenta);

        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        return convertirADTO(usuarioGuardado);
    }

    // Método interno para convertir Usuario a DTO
    private UsuarioDTO convertirADTO(Usuario usuario) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(usuario.getId());
        dto.setNombre(usuario.getNombre());
        dto.setEmail(usuario.getEmail());

        if (usuario.getCuenta() != null) {
            dto.setNumeroCuenta(usuario.getCuenta().getNumeroCuenta());
            dto.setSaldo(usuario.getCuenta().getSaldo());
        }
        return dto;
    }

    // Método para eliminar usuario
    @Transactional
    public void eliminarUsuario(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        usuarioRepository.delete(usuario);
    }
}
