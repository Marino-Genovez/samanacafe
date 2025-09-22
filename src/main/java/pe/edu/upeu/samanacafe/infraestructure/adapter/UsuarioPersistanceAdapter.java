package pe.edu.upeu.samanacafe.infraestructure.adapter;

import org.springframework.stereotype.Component;
import pe.edu.upeu.samanacafe.domain.model.Usuario;
import pe.edu.upeu.samanacafe.domain.port.on.UsuarioRepositoryPort;
import pe.edu.upeu.samanacafe.infraestructure.adapter.mapper.UsuarioMapper;
import pe.edu.upeu.samanacafe.infraestructure.entity.UsuarioEntity;

import java.util.Optional;

@Component
public class UsuarioPersistanceAdapter implements UsuarioRepositoryPort {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    public UsuarioPersistanceAdapter(UsuarioRepository usuarioRepository, UsuarioMapper usuarioMapper) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioMapper = usuarioMapper;
    }

    @Override
    public Usuario save(Usuario usuario) {
        UsuarioEntity usuarioEntity = usuarioMapper.toEntity(usuario);
        UsuarioEntity savedEntity = usuarioRepository.save(usuarioEntity);
        return usuarioMapper.toDomainModel(savedEntity);
    }

    @Override
    public Optional<Usuario> findById(Long id) {
        return usuarioRepository.findById(id).map(usuarioMapper::toDomainModel);
    }

    @Override
    public Optional<Usuario> findByEmail(String email) {
        return usuarioRepository.findByEmail(email).map(usuarioMapper::toDomainModel);
    }

    @Override
    public void deleteById(Long id) {
    usuarioRepository.deleteById(id);
    }
}
