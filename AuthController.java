package com.example.shop.controller;

import com.example.shop.entity.Users;
import com.example.shop.repository.CategoryRepository;
import com.example.shop.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    // ================= LOGIN PAGE =================
    @Controller
    public class HomeController {

        @Autowired
        CategoryRepository categoryRepository;

        @GetMapping("/home")
        public String home(HttpSession session, Model model) {

            if (session.getAttribute("user") == null) {
                return "redirect:/login";
            }

            model.addAttribute("categories", categoryRepository.findAll());

            return "home";
        }
    }

    // ================= REGISTER PAGE =================
    @GetMapping("/register")
    public String registerPage(Model model){

        model.addAttribute("user",new Users());

        return "register";
    }

    // ================= REGISTER =================
    @PostMapping("/register")
    public String register(@ModelAttribute Users user){

        user.setRole("USER");

        userService.register(user);

        return "redirect:/login";
    }

    // ================= LOGOUT =================
    @GetMapping("/logout")
    public String logout(HttpSession session){

        session.invalidate();

        return "redirect:/login";
    }

}