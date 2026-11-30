// Lógica de negocio de usuarios: normaliza datos, evita duplicados y cifra la contraseña con BCrypt.
package cl.duoc.pasteleria.service.backend.service;

import cl.duoc.pasteleria.service.backend.model.Usuario;
import cl.duoc.pasteleria.service.backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> buscar(String run) {
        return usuarioRepository.findById(run.trim().toUpperCase());
    }

    public Usuario crear(Usuario usuario) {
        String run = usuario.getRun().trim().toUpperCase();
        String correo = usuario.getCorreo().trim().toLowerCase();

        validarPassword(usuario.getPassword());
        if (usuarioRepository.existsByRunIgnoreCase(run)) {
            throw new IllegalArgumentException("Ya existe una cuenta registrada con ese run.");
        }
        if (usuarioRepository.existsByCorreoIgnoreCase(correo)) {
            throw new IllegalArgumentException("Ya existe una cuenta registrada con este correo.");
        }

        usuario.setRun(run);
        usuario.setCorreo(correo);
        usuario.setTipo(normalizarTipo(usuario.getTipo()));
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        return usuarioRepository.save(usuario);
    }

    // Registro público: siempre crea un Cliente, aunque el cuerpo diga otra cosa.
    public Usuario registrar(Usuario usuario) {
        usuario.setTipo("Cliente");
        return crear(usuario);
    }

    public Optional<Usuario> actualizar(String run, Usuario datos) {
        return buscar(run).map(u -> {
            String correo = datos.getCorreo().trim().toLowerCase();
            usuarioRepository.findByCorreoIgnoreCase(correo)
                    .filter(otro -> !otro.getRun().equals(u.getRun()))
                    .ifPresent(otro -> {
                        throw new IllegalArgumentException("Ya existe una cuenta registrada con este correo.");
                    });

            u.setNombre(datos.getNombre());
            u.setApellidos(datos.getApellidos());
            u.setCorreo(correo);
            u.setTipo(normalizarTipo(datos.getTipo()));
            u.setFechaNacimiento(datos.getFechaNacimiento());
            u.setRegion(datos.getRegion());
            u.setComuna(datos.getComuna());
            u.setDireccion(datos.getDireccion());
            if (datos.getPassword() != null && !datos.getPassword().isBlank()) {
                validarPassword(datos.getPassword());
                u.setPassword(passwordEncoder.encode(datos.getPassword()));
            }
            return usuarioRepository.save(u);
        });
    }

    public boolean eliminar(String run) {
        return buscar(run).map(u -> {
            usuarioRepository.delete(u);
            return true;
        }).orElse(false);
    }

    // 72 bytes es el máximo que admite BCrypt.
    private void validarPassword(String password) {
        if (password == null || password.length() < 4 || password.length() > 72) {
            throw new IllegalArgumentException("La contraseña debe tener entre 4 y 72 caracteres.");
        }
    }

    private String normalizarTipo(String tipo) {
        return "administrador".equalsIgnoreCase(tipo.trim()) ? "Administrador" : "Cliente";
    }
}
