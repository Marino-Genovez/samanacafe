package pe.edu.upeu.samanacafe.app.usecase;

import org.springframework.stereotype.Service;
import pe.edu.upeu.samanacafe.domain.exception.UserAlreadyExistsException;
import pe.edu.upeu.samanacafe.domain.model.Usuario;
import pe.edu.upeu.samanacafe.domain.port.in.UsuarioUseCase;
import pe.edu.upeu.samanacafe.domain.port.on.UsuarioRepositoryPort;

import java.util.Optional;

@Service
public class UsuarioUseCaseImpl implements UsuarioUseCase {

    private final UsuarioRepositoryPort usuarioRepositoryPort;

    public UsuarioUseCaseImpl(UsuarioRepositoryPort usuarioRepositoryPort) {
        this.usuarioRepositoryPort = usuarioRepositoryPort;
    }


    @Override
    public Usuario registerUser(Usuario usuario) {
        if (usuarioRepositoryPort.findByEmail(usuario.getEmail()).isPresent()){
            throw new UserAlreadyExistsException("Ya existe un usuario con el email"+usuario.getEmail());
        }
        return usuarioRepositoryPort.save(usuario);
    }

    @Override
    public Optional<Usuario> getUserById(Long id) {
        return usuarioRepositoryPort.findById(id);
    }

    @Override
    public Optional<Usuario> getByEmail(String email) {
        return usuarioRepositoryPort.findByEmail(email);
    }

    @Override
    public void deleteById(Long id) {
        usuarioRepositoryPort.deleteById(id);
    }

    }

