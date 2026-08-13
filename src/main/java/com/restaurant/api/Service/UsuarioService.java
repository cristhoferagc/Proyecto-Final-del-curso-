package com.restaurant.api.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.restaurant.api.DTO.UsuarioDTO;
import com.restaurant.api.Model.Rol;
import com.restaurant.api.Model.Usuario;
import com.restaurant.api.Repository.RolRepository;
import com.restaurant.api.Repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    // ==========================================
    // POST - Registrar usuario
    // ==========================================
    public Usuario registrarUsuario(UsuarioDTO dto) {

        // Verificar username
        if (usuarioRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException(
                    "Error: El nombre de usuario ya existe."
            );
        }

        // Verificar email
        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException(
                    "Error: El correo electrónico ya está registrado."
            );
        }

        // Crear usuario
        Usuario usuario = new Usuario();

        usuario.setUsername(dto.getUsername());
        usuario.setEmail(dto.getEmail());

        // Encriptar contraseña
        String passwordEncriptada =
                passwordEncoder.encode(dto.getPassword());

        usuario.setPassword(passwordEncriptada);


        // Asignar roles
        Set<Rol> roles = new HashSet<>();

        if (dto.getRoles() == null || dto.getRoles().isEmpty()) {

            // Rol por defecto
            Rol rolDefault = rolRepository
                   .findByNombre("ROLE_CLIENTE")
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Error: Rol por defecto no encontrado."
                            ));

            roles.add(rolDefault);

        } else {

            dto.getRoles().forEach(nombreRol -> {

                Rol rol = rolRepository
                        .findByNombre(nombreRol)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Error: El rol "
                                        + nombreRol
                                        + " no existe."
                                ));

                roles.add(rol);
            });
        }

        usuario.setRoles(roles);

        // Guardar
        return usuarioRepository.save(usuario);
    }


    // ==========================================
    // GET - Obtener todos los usuarios
    // ==========================================
    public List<Usuario> obtenerTodos() {

        return usuarioRepository.findAll();
    }


    // ==========================================
    // GET - Obtener usuario por ID
    // ==========================================
    public Usuario obtenerPorId(Long id) {

        return usuarioRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Usuario no encontrado con ID: " + id
                        )
                );
    }


    // ==========================================
    // PUT - Actualizar usuario
    // ==========================================
    public Usuario actualizarUsuario(Long id, UsuarioDTO dto) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Usuario no encontrado con ID: " + id
                        )
                );

        // Actualizar username
        usuario.setUsername(dto.getUsername());

        // Actualizar email
        usuario.setEmail(dto.getEmail());


        // Actualizar contraseña solamente
        // si se envió una nueva
        if (dto.getPassword() != null
                && !dto.getPassword().isEmpty()) {

            String passwordEncriptada =
                    passwordEncoder.encode(dto.getPassword());

            usuario.setPassword(passwordEncriptada);
        }


        // Actualizar roles
        if (dto.getRoles() != null
                && !dto.getRoles().isEmpty()) {

            Set<Rol> roles = new HashSet<>();

            dto.getRoles().forEach(nombreRol -> {

                Rol rol = rolRepository
                        .findByNombre(nombreRol)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Error: El rol "
                                        + nombreRol
                                        + " no existe."
                                ));

                roles.add(rol);
            });

            usuario.setRoles(roles);
        }

        return usuarioRepository.save(usuario);
    }


    // ==========================================
    // DELETE - Eliminar usuario
    // ==========================================
    public void eliminarUsuario(Long id) {

        if (!usuarioRepository.existsById(id)) {

            throw new RuntimeException(
                    "Usuario no encontrado con ID: " + id
            );
        }

        usuarioRepository.deleteById(id);
    }
}