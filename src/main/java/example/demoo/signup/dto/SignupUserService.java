package example.demoo.signup.dto;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import example.demoo.signup.dto.*;

@Service
public class SignupUserService {

    private final SignupUserRepository repo;
    private final PasswordEncoder encoder;

    public SignupUserService(SignupUserRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public SignupResponseDTO register(SignupRequestDTO dto) {

        SignupUser user = new SignupUser();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(encoder.encode(dto.getPassword()));

        if (dto.getEmail().endsWith("@company.com"))
            user.setUserType("EMPLOYEE");
        else
            user.setUserType("STUDENT");

        SignupUser saved = repo.save(user);

        return new SignupResponseDTO(
                saved.getId(),
                saved.getName(),
                saved.getEmail(),
                saved.getUserType());
    }

    public Optional<SignupResponseDTO> login(LoginRequestDTO dto) {

        return repo.findByEmail(dto.getEmail())
                .filter(u -> encoder.matches(dto.getPassword(), u.getPassword()))
                .map(u -> new SignupResponseDTO(
                        u.getId(),
                        u.getName(),
                        u.getEmail(),
                        u.getUserType()));
    }

    public Optional<SignupUser> findByEmail(String email) {
        return repo.findByEmail(email);
    }
}
