package pe.edu.upeu.samanacafe.domain.port.on;

import pe.edu.upeu.samanacafe.domain.model.Usuario;

import java.util.Optional;

public interface UsuarioRepositoryPort {

    Usuario save(Usuario usuario);
    Optional<Usuario> findById (Long id);
    Optional<Usuario> findByEmail (String email);
    void deleteById(Long id);
}
