package com.dev.tn.service.impl;
import com.dev.tn.entity.User;
import com.dev.tn.enums.Role;
import com.dev.tn.repository.UserRepository;
import com.dev.tn.service.IAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Optional  ;
@Service
public class AuthService implements IAuthService {

  @Autowired
   private UserRepository userRepository;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public String register(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            return "Email déjà utilisé";
        }
        if (user.getRole() == null) {
            user.setRole(Role.CLIENT);
        }
        // Hashage mot de passe avant sauvegarde
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "Utilisateur enregistré avec succès";
    }

    public User login(String email, String password) {
        return userRepository.findByEmail(email)
                .filter(u -> passwordEncoder.matches(password, u.getPassword()))
                .orElse(null);
    }

}
