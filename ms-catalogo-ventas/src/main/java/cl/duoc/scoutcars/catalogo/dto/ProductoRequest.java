package cl.duoc.scoutcars.catalogo.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ProductoRequest {
    @NotBlank(message = "El código es obligatorio")
    @Size(min = 3, message = "Mínimo 3 caracteres")
    private String codigo;

    @JsonAlias({"Nombre", "nombre"})
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100)
    private String nombre;

    @Size(max = 500)
    private String descripcion;

    @JsonAlias({"Precio", "precio"})
    @NotNull(message = "El precio es obligatorio")
    @Min(value = 0)
    private Double precio;

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0)
    private Integer stock;

    @Min(value = 0)
    private Integer stockCritico = 3;

    private String img;

    private Long categoriaId;
}