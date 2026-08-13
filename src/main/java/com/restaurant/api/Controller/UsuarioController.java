package com.restaurant.api.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restaurant.api.DTO.UsuarioDTO;
import com.restaurant.api.Model.Usuario;
import com.restaurant.api.Service.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;


    // =========================
    // POST - Registrar usuario // // http://localhost:7090/api/usuarios/registro
    // =========================
    @PostMapping("/registro")
    public ResponseEntity<Usuario> registrarUsuario(
            @RequestBody UsuarioDTO dto) {

        Usuario usuario = usuarioService.registrarUsuario(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(usuario);
    }


    // =========================
    // GET - Obtener todos // http://localhost:8090/api/usuarios/registro
    // =========================
    @GetMapping
    public ResponseEntity<List<Usuario>> obtenerTodos() {

        return ResponseEntity.ok(
                usuarioService.obtenerTodos()
        );
    }


    // =========================
    // GET - Obtener por ID // http://localhost:8090/api/usuarios/registro
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                usuarioService.obtenerPorId(id)
        );
    }


    // =========================
    // PUT - Actualizar usuario // http://localhost:8090/api/usuarios/registro
    // =========================
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizarUsuario(
            @PathVariable Long id,
            @RequestBody UsuarioDTO dto) {

        return ResponseEntity.ok(
                usuarioService.actualizarUsuario(id, dto)
        );
    }


    // =========================
    // DELETE - Eliminar usuario // http://localhost:8090/api/usuarios/registro
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(
            @PathVariable Long id) {

        usuarioService.eliminarUsuario(id);

        return ResponseEntity.noContent().build();
    }
}