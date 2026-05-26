package com.facens.devWeb2005.auth;

import com.facens.devWeb2005.security.JwtService;
import com.facens.devWeb2005.user.AppUser;
import com.facens.devWeb2005.user.Role;
import com.facens.devWeb2005.user.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final UserRepository userRepo;
    private final PasswordEncoder encoder;

    public AuthController(
            AuthenticationManager authManager,
            JwtService jwtService,
            UserRepository userRepo,
            PasswordEncoder encoder
    ) {
        this.authManager = authManager;
        this.jwtService = jwtService;
        this.userRepo = userRepo;
        this.encoder = encoder;
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest req) {
        var tokenAuth = new UsernamePasswordAuthenticationToken(req.username(), req.password());
        authManager.authenticate(tokenAuth); // dispara erro se falhar
        String token = jwtService.generateToken(req.username());
        return ResponseEntity.ok(new TokenResponse(token));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        if (userRepo.existsByUsername(req.username())) {
            return ResponseEntity.badRequest().body("Username já existe");
        }
        var user = new AppUser(req.username(), encoder.encode(req.password()), Role.USER);
        userRepo.save(user);
        return ResponseEntity.ok("Usuário criado com role USER");
    }
}
