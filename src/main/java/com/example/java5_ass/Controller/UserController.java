package com.example.java5_ass.Controller;

import com.example.java5_ass.Entity.User;
import com.example.java5_ass.Repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
@RequestMapping("/user")
public class UserController {
    UserRepository repository = new UserRepository();

    @PostMapping("/update")
    public String updateUser(@ModelAttribute("user") User user) {
        repository.update(user);
        return "redirect:/user/display";
    }
    @GetMapping("/display")
    public String display(Model model){
        model.addAttribute("users", repository.getAll());
        return "user-display";
    }

    @GetMapping("/form")
    public String form(Model model){
        model.addAttribute("user", new User());
        return "user-form";
    }

    @PostMapping("/form")
    public String addUser(@ModelAttribute("user") User user) {
        repository.add(user);
        return "redirect:/user/display";
    }

    @GetMapping("/detail/{maUser}")
    public String detail(@PathVariable("maUser") int userId, Model model) {
        User user = repository.getOne(userId);
        model.addAttribute("user", user);
        return "user-form";
    }

    @GetMapping("/delete/{maUser}")
    public String deleteMonHoc(@PathVariable("maUser") int maUser) {
        repository.delete(repository.getOne(maUser));
        return "redirect:/user/display";
    }


}
