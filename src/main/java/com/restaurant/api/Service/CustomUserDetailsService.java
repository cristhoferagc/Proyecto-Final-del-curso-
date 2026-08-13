package com.restaurant.api.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.restaurant.api.Model.Usuario;
import com.restaurant.api.Repository.UsuarioRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
public UserDetails loadUserByUsername(String username)
        throws UsernameNotFoundException {

    Usuario usuario = usuarioRepository
            .findByUsername(username)
            .orElseThrow(() ->
                    new UsernameNotFoundException(
                            "Usuario no encontrado: " + username
                    )
            );

    String[] roles = usuario.getRoles()
            .stream()
            .map(rol -> "ROLE_" + rol.getNombre())
            .toArray(String[]::new);

    return User.builder()
            .username(usuario.getUsername())
            .password(usuario.getPassword())
            .authorities(roles)
            .build();
}
}