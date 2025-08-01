package borislavk.gestione_eventi.controllers;

import borislavk.gestione_eventi.entities.User;
import borislavk.gestione_eventi.exeptions.ValidationException;
import borislavk.gestione_eventi.payload.LoginDTO;
import borislavk.gestione_eventi.payload.LoginRespDTO;
import borislavk.gestione_eventi.payload.NewUserDTO;
import borislavk.gestione_eventi.payload.UserRegistrationDTO;
import borislavk.gestione_eventi.services.AuthService;
import borislavk.gestione_eventi.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public LoginRespDTO login(@RequestBody LoginDTO body) {
        String accessToken = authService.checkCredentialsAndGenerateToken(body);
        return new LoginRespDTO(accessToken);
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserRegistrationDTO save(@RequestBody @Validated NewUserDTO payload, BindingResult validationResult) {
        if (validationResult.hasErrors()) {
            throw new ValidationException(validationResult.getFieldErrors()
                    .stream().map(fieldError -> fieldError.getDefaultMessage()).toList());
        }
        User newUser = this.userService.save(payload);
        return new NewUserDTO(newUser.getId());
    }

}
