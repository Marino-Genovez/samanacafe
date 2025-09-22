package pe.edu.upeu.samanacafe.domain.port.in;

import pe.edu.upeu.samanacafe.domain.model.Usuario;

import java.util.Optional;


public interface UsuarioUseCase {

    Usuario registerUser(Usuario usuario);
    Optional<Usuario> getUserById(Long id);
    Optional<Usuario> getByEmail(String email);
    void deleteById(Long id);



}
