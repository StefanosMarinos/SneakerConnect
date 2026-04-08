package com.stefanosmar.springboot;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ShopController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @GetMapping("/index")
    public String showIndex(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/login";
        }
        return "index";
    }

    @GetMapping("/login")
    public String showLoginPage(HttpSession session) {
        if (session.getAttribute("loggedInUser") != null) {
            return "redirect:/index";
        }
        return "LoginPage";
    }

    @GetMapping("/admin/database")
    public String showDatabase(HttpSession session, Model model) {
        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/login";
        }
        List<User> userList = userRepository.findAll();
        model.addAttribute("users", userList);
        return "Database";
    }

    @GetMapping("/")
    public String root(HttpSession session) {
        return (session.getAttribute("loggedInUser") == null) ? "redirect:/login" : "redirect:/index";
    }

    @PostMapping("/api/login")
    @ResponseBody
    public String processLogin(@RequestBody LoginRequest request, HttpSession session) {
        User user = userRepository.findByUsername(request.getName());
        if (request.isIsLogin()) {
            if (user != null && encoder.matches(request.getPassword(), user.getPassword())) {
                session.setAttribute("loggedInUser", request.getName());
                return "Success";
            }
            return "Error: Wrong credentials";
        } else {
            if (user == null) {
                User newUser = new User();
                newUser.setUsername(request.getName());
                newUser.setPassword(encoder.encode(request.getPassword()));
                userRepository.save(newUser);
                session.setAttribute("loggedInUser", request.getName());
                return "Success";
            }
            return "Username already exists";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}