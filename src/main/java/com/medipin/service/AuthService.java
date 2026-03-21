package com.medipin.service;

import com.medipin.entity.User;
import com.medipin.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Register a new user (manual registration)
    public String registerUser(User user) {
        User existingUser = userRepository.findByEmail(user.getEmail());

        if (existingUser != null) {
            if ("GOOGLE".equals(existingUser.getAuthProvider())) {
                return "Account already exists with Google login";
            }
            return "User already exists with this email";
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("USER");
        user.setAuthProvider("MANUAL");

        userRepository.save(user);
        return "User registered successfully";
    }

    // Manual login validation (string-based result)
    public String loginUser(String email, String password) {
        User existingUser = userRepository.findByEmail(email);

        if (existingUser == null) {
            return "User not found";
        }

        if ("GOOGLE".equals(existingUser.getAuthProvider())) {
            return "Please log in using Google";
        }

        if (!passwordEncoder.matches(password, existingUser.getPassword())) {
            return "Invalid password";
        }

        return "Login successful";
    }

    // Validate and return User object (used by controller)
    public User validateUser(String email, String password) {
        User existingUser = userRepository.findByEmail(email);

        if (existingUser == null) {
            return null;
        }

        if ("GOOGLE".equals(existingUser.getAuthProvider())) {
            return null;
        }

        if (!passwordEncoder.matches(password, existingUser.getPassword())) {
            return null;
        }

        return existingUser;
    }

    // Register or update Google OAuth2 user
    public void registerGoogleUser(String name, String email, String pictureUrl) {
        User existingUser = userRepository.findByEmail(email);

        if (existingUser == null) {
            User googleUser = User.builder()
                    .name(name)
                    .email(email)
                    .password(null)
                    .role("USER")
                    .authProvider("GOOGLE")
                    .profilePicture(pictureUrl)
                    .build();

            userRepository.save(googleUser);
            return;
        }

        boolean updated = false;

        if (pictureUrl != null && !pictureUrl.equals(existingUser.getProfilePicture())) {
            existingUser.setProfilePicture(pictureUrl);
            updated = true;
        }

        if (name != null && !name.equals(existingUser.getName())) {
            existingUser.setName(name);
            updated = true;
        }

        if (updated) {
            userRepository.save(existingUser);
        }
    }

    // Fetch user by email
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
