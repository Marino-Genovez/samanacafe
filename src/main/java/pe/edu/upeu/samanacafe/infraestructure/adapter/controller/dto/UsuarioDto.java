package pe.edu.upeu.samanacafe.infraestructure.adapter.controller.dto;

import pe.edu.upeu.samanacafe.infraestructure.entity.Role;

public record UsuarioDto() {

    //DTO para la peticion del registro
    public record UserRequest(String name, String email,
                              String password, Role role){}

    //DTO de respuesta
    public record UserResponse(Long id,String name, String email,
                               Role role ){}
}
