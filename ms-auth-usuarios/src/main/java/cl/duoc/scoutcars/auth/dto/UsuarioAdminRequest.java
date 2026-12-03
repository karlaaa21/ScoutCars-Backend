package cl.duoc.scoutcars.auth.dto;

import cl.duoc.scoutcars.auth.model.Rol;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UsuarioAdminRequest {
    @NotBlank
    @Size(min = 7, max = 9)
    private String run;

    @NotBlank
    @Size(max = 50)
    private String nombre;

    @NotBlank
    @Size(max = 100)
    private String apellidos;

    @NotBlank
    @Email
    @Pattern(
        regexp = "^[A-Za-z0-9._%+-]+@(duoc\\.cl|profesor\\.duoc\\.cl|gmail\\.com)$",
        message = "Solo se permiten correos @duoc.cl, @profesor.duoc.cl o @gmail.com"
    )
    private String correo;

    private String password;
    private String telefono;
    private String region;
    private String comuna;

    @NotBlank
    @Size(max = 300)
    private String direccion;

    @NotNull
    private Rol rol;
}