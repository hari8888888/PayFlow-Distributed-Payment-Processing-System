package payflow_service.user.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import payflow_service.security.jwt.JwtUtil;
import payflow_service.user.entity.User;
import payflow_service.user.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository repo,
                       PasswordEncoder encoder,
                       JwtUtil jwtUtil) {
        this.repo = repo;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }

    public String register(User user) {

        user.setPassword(
                encoder.encode(user.getPassword()));

        repo.save(user);

        return "User Registered Successfully";
    }

    public String login(User request) {

        User user = repo.findByUsername(
                        request.getUsername())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (!encoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new RuntimeException("Invalid Credentials");
        }

        return jwtUtil.generateToken(user.getUsername());
    }
}
