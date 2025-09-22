package pe.edu.upeu.samanacafe.infraestructure.adapter.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.samanacafe.domain.model.Usuario;
import pe.edu.upeu.samanacafe.domain.port.in.UsuarioUseCase;
import pe.edu.upeu.samanacafe.infraestructure.adapter.controller.dto.UsuarioDto;
import pe.edu.upeu.samanacafe.infraestructure.entity.Role;


@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {

    @Autowired
    private final UsuarioUseCase usuarioUseCase;

    public UsuarioController(UsuarioUseCase usuarioUseCase) {
        this.usuarioUseCase = usuarioUseCase;
    }

    @PostMapping("/register")
    public ResponseEntity<UsuarioDto.UserResponse>registerUsuario(@RequestBody UsuarioDto.UserRequest userRequest){

        Usuario u = new Usuario();
        u.setFull_name(userRequest.name());
        u.setEmail(userRequest.email());
        u.setPassword(userRequest.password());
        u.setRole(userRequest.role()!= null? userRequest.role(): Role.ADMINISTRADOR );

        Usuario registerUsuario = usuarioUseCase.registerUser(u);

        UsuarioDto.UserResponse response = new UsuarioDto.UserResponse (
            registerUsuario.getId(),
            registerUsuario.getFull_name(),
            registerUsuario.getEmail(),
            registerUsuario.getRole()
    );

        return new ResponseEntity<>(response, HttpStatus.CREATED );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        usuarioUseCase.deleteById(id);
    return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDto.UserResponse> getUserById(@PathVariable Long id) {
        return usuarioUseCase.getUserById(id)
                .map(usuario -> ResponseEntity.ok(mapToUserResponse(usuario)))
                .orElse(ResponseEntity.notFound().build());
    }

    // Método de ayuda para el mapeo
    private UsuarioDto.UserResponse mapToUserResponse(Usuario usuario) {
        return new UsuarioDto.UserResponse(
                usuario.getId(),
                usuario.getFull_name(),
                usuario.getEmail(),
                usuario.getRole()
        );
    }
}
