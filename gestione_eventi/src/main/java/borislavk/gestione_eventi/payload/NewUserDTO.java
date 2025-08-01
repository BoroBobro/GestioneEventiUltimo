package borislavk.gestione_eventi.payload;

import borislavk.gestione_eventi.enums.Role;


public record NewUserDTO(String username, String password, Role role) {

}
