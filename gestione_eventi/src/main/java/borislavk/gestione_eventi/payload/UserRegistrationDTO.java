package borislavk.gestione_eventi.payload;

import borislavk.gestione_eventi.enums.Role;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserRegistrationDTO {
    @NotBlank
    private String username;

    @NotBlank
    private String password;

    private Role role;
}
