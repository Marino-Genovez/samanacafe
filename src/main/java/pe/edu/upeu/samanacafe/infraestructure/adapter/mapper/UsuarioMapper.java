package pe.edu.upeu.samanacafe.infraestructure.adapter.mapper;

import org.mapstruct.Mapper;
import pe.edu.upeu.samanacafe.domain.model.Usuario;
import pe.edu.upeu.samanacafe.infraestructure.entity.UsuarioEntity;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    Usuario toDomainModel(UsuarioEntity entity);
    UsuarioEntity toEntity(Usuario usuario);
}
