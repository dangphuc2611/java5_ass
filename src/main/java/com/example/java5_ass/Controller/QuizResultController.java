package com.example.java5_ass.Controller;

import com.example.java5_ass.Entity.QuizResult;
import com.example.java5_ass.Repository.QuizResultRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
@RequestMapping("/result")
public class QuizResultController {
    QuizResultRepository repository = new QuizResultRepository();
    com.example.java5_ass.Repository.UserRepository userRepository = new com.example.java5_ass.Repository.UserRepository();
    com.example.java5_ass.Repository.TopicRepository topicRepository = new com.example.java5_ass.Repository.TopicRepository();

    @GetMapping("/display")
    public String display(Model model){
        model.addAttribute("results", repository.getAll());
        return "result-display";
    }

        @GetMapping("/form")
            public String form(Model model){
                model.addAttribute("quizResult", new QuizResult());
                model.addAttribute("users", userRepository.getAll());
                model.addAttribute("topics", topicRepository.getAll());
                return "result-form";
        }
    @GetMapping("/detail/{maMon}")
    public String detail(@PathVariable("maMon") int maQuiz, Model model) {
           QuizResult quizResult = repository.getOne(maQuiz);
           model.addAttribute("quizResult", quizResult);
           model.addAttribute("users", userRepository.getAll());
           model.addAttribute("topics", topicRepository.getAll());
           return "result-form";
    }
    @PostMapping("/form")
    public String addQuizResult(@ModelAttribute("quizResult") QuizResult quizResult) {
        repository.add(quizResult);
        return "redirect:/result/display";
    }

    @PostMapping("/update")
    public String updateQuizResult(@ModelAttribute("quizResult") QuizResult quizResult) {
        repository.update(quizResult);
        return "redirect:/result/display";
    }

    @GetMapping("/delete/{maResult}")
    public String deleteMonHoc(@PathVariable("maResult") int maResult) {
        repository.delete(repository.getOne(maResult));
        return "redirect:/result/display";
    }
}
