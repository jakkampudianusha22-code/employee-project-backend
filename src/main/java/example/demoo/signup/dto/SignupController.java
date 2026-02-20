package example.demoo.signup.dto;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import example.demoo.signup.dto.LoginRequestDTO;
import example.demoo.signup.dto.SignupRequestDTO;
import example.demoo.signup.dto.SignupResponseDTO;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/signup")
public class SignupController {

    private final SignupUserService service;

    public SignupController(SignupUserService service) {
        this.service = service;
    }

    // -------- REGISTER --------
    @PostMapping
    public ResponseEntity<ApiResponse<SignupResponseDTO>> register(
            @RequestBody SignupRequestDTO dto) {

        // normalize email
        String email = dto.getEmail().trim().toLowerCase();
        dto.setEmail(email);

        System.out.println("REGISTER REQUEST EMAIL = [" + email + "]");

        // check existing
        if (service.findByEmail(email).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new ApiResponse<>(false, "Email already exists", null));
        }

        SignupResponseDTO savedUser = service.register(dto);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Registered successfully", savedUser)
        );
    }

    // -------- LOGIN --------
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<SignupResponseDTO>> login(
            @RequestBody LoginRequestDTO dto) {

        // normalize
        String email = dto.getEmail().trim().toLowerCase();
        dto.setEmail(email);

        System.out.println("LOGIN REQUEST EMAIL = [" + email + "]");

        return service.login(dto)
                .map(user -> ResponseEntity.ok(
                        new ApiResponse<>(true, "Login success", user)))
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new ApiResponse<>(false, "Invalid credentials", null)));
    }
}
