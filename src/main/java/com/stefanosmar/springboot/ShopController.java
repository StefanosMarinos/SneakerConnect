package com.stefanosmar.springboot;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ShopController {

    @Autowired
    private UserRepository userRepository; // Σύνδεση με τη βάση

    @GetMapping("/")
    public String redirect() {
        return "forward:/LoginPage.html";
    }
    @GetMapping("/admin/database")
    public String viewDatabase(Model model) {
        List<User> allUsers = userRepository.findAll();
        model.addAttribute("users", allUsers);
        System.out.println("DEBUG: Βρέθηκαν " + allUsers.size() + " χρήστες στη βάση.");
        return "Database";
    }

    @PostMapping("/api/login")
    @ResponseBody
    public String processLogin(@RequestBody LoginRequest request) { // Χρήση @RequestBody

        String name = request.getName();
        String password = request.getPassword();
        boolean isLogin = request.isIsLogin();

        if (isLogin) {
            User user = userRepository.findByUsername(name);
            if (user != null && user.getPassword().equals(password)) {
                return "Success " + name;
            } else {
                return "Error: username or password incorrect";
            }
        } else {
            User user = userRepository.findByUsername(name);
            if (user == null) {
                User newUser = new User();
                newUser.setUsername(name);
                newUser.setPassword(password);
                userRepository.save(newUser);
                return "Success";
            } else {
                return "Username already exists";
            }
        }
    }
}