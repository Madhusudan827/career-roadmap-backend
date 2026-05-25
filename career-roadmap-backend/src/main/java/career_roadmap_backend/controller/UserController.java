package career_roadmap_backend.controller;

import career_roadmap_backend.dto.LoginRequest;
import career_roadmap_backend.entity.User;
import career_roadmap_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @PostMapping("/login")
    public User loginUser(@RequestBody LoginRequest loginRequest) {

        return userService.loginUser(loginRequest);

    }
}