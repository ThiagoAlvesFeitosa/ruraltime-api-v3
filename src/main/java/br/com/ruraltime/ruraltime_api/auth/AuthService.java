package br.com.ruraltime.ruraltime_api.auth;

import br.com.ruraltime.ruraltime_api.auth.dto.AuthResponse;
import br.com.ruraltime.ruraltime_api.auth.dto.LoginRequest;
import br.com.ruraltime.ruraltime_api.auth.dto.RegisterRequest;
import br.com.ruraltime.ruraltime_api.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public void register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.email())) {
            throw new IllegalArgumentException("E-mail já cadastrado.");
        }
        User u = User.builder()
                .name(req.name())
                .email(req.email())
                .passwordHash(passwordEncoder.encode(req.password()))
                .build();
        userRepository.save(u);
    }

    public AuthResponse login(LoginRequest req) {
        User u = userRepository.findByEmail(req.email())
                .orElseThrow(() -> new IllegalArgumentException("Usuário ou senha inválidos."));

        if (!passwordEncoder.matches(req.password(), u.getPasswordHash())) {
            throw new IllegalArgumentException("Usuário ou senha inválidos.");
        }

        String token = jwtUtil.generateToken(
                u.getEmail(),
                Map.of("uid", u.getId(), "name", u.getName(), "roles", u.getRoles())
        );

        Map<String, Object> userMap = Map.of(
                "id", u.getId(),
                "name", u.getName(),
                "email", u.getEmail()
        );

        return new AuthResponse(token, userMap);
    }
}
