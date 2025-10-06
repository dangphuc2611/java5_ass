package com.example.java5_ass.Controller;

import com.example.java5_ass.Entity.Question;
import com.example.java5_ass.Repository.QuestionRepository;
import com.example.java5_ass.Repository.TopicRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
@RequestMapping("/question")
public class QuestionController {

    QuestionRepository repository = new QuestionRepository();
        TopicRepository topicRepository = new TopicRepository();
    @PostMapping("/update")
    public String updateQuestion(@ModelAttribute("question") Question question) {
        repository.update(question);
        return "redirect:/question/display";
    }

    @GetMapping("/display")
    public String display(Model model){
        model.addAttribute("questions", repository.getAll());
        return "question-display";
    }

        @GetMapping("/form")
            public String form(Model model){
                model.addAttribute("question", new Question());
                model.addAttribute("topics", topicRepository.getAll());
                return "question-form";
        }

            @PostMapping("/form")
            public String addQuestion(@ModelAttribute("question") Question question) {
                // if (topicId != null) {
                //     TopicRepository topicRepository = new TopicRepository();
                //     question.setTopic(topicRepository.getOne(topicId));
                // }
                repository.add(question);
                return "redirect:/question/display";
            }

    @GetMapping("/detail/{maQuestion}")
    public String detail(@PathVariable("maQuestion") int maQuestion, Model model) {
           Question question = repository.getOne(maQuestion);
           model.addAttribute("question", question);
           model.addAttribute("topics", topicRepository.getAll());
           return "question-form";
    }
    @GetMapping("/delete/{maQuestion}")
    public String deleteMonHoc(@PathVariable("maQuestion") int maQuestion) {
        repository.delete(repository.getOne(maQuestion));
        return "redirect:/question/display";
    }
}
