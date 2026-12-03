package cl.duoc.scoutcars.catalogo.security;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JwtUserPrincipal {
    private Long id;
    private String correo;
    private String nombre;
    private String rol;
}