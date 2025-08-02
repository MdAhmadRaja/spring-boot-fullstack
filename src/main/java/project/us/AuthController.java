package project.us;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // ✅ Sign Up (now expects email param)
    @PostMapping("/signup")
    public String signup(@RequestParam String email, @RequestParam String password) {
        if (userRepository.findByEmail(email) != null) {
            return "User already exists";
        }
        userRepository.save(new User(email, password));
        return "Signup successful";
    }

    // ✅ Login with JSON
    @PostMapping("/login")
    public String login(@RequestBody User loginData) {
        User user = userRepository.findByEmail(loginData.getEmail());
        if (user == null || !user.getPassword().equals(loginData.getPassword())) {
            return "Invalid credentials";
        }
        return "Login successful";
    }

    // ✅ Get all users
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ✅ Get user by email
    @GetMapping("/user")
    public User getUserByEmail(@RequestParam String email) {
        return userRepository.findByEmail(email);
    }
}
