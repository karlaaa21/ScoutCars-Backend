package cl.duoc.scoutcars.auth.dto;

import cl.duoc.scoutcars.auth.model.Usuario;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthResponse {
    private String accessToken;
    private String refreshToken;
    private String tokenType;
    private Usuario usuario;
}