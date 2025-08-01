package borislavk.gestione_eventi.services;


import borislavk.gestione_eventi.entities.User;
import borislavk.gestione_eventi.enums.Role;
import borislavk.gestione_eventi.payload.NewUserDTO;
import borislavk.gestione_eventi.payload.UserRegistrationDTO;
import borislavk.gestione_eventi.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(UserRegistrationDTO dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Il username è in uso.");
        }
        User user = User.builder().username(dto.getUsername()).password(passwordEncoder.encode(dto.getPassword())).role(dto.getRole() != null ? dto.getRole() : Role.USER
        ).build();
        return userRepository.save(user);
    }

    public User save(NewUserDTO dto) {
        if (userRepository.existsByUsername(dto.username())) {
            throw new RuntimeException("Username già in uso.");
        }

        User user = User.builder()
                .username(dto.username())
                .password(passwordEncoder.encode(dto.password()))
                .role(dto.role() != null ? dto.role() : Role.USER)
                .build();

        return userRepository.save(user);
    }
}
