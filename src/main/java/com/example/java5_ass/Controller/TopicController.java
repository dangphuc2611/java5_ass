package com.example.java5_ass.Controller;

import com.example.java5_ass.Entity.Topic;
import com.example.java5_ass.Repository.TopicRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
@RequestMapping("/topic")
public class TopicController {
    TopicRepository repository = new TopicRepository();

    @PostMapping("/update")
    public String updateTopic(@ModelAttribute("topic") Topic topic) {
        repository.update(topic);
        return "redirect:/topic/display";
    }

    @GetMapping("/display")
    public String display(Model model){
        model.addAttribute("topics", repository.getAll());
        return "topic-display";
    }

    @GetMapping("/form")
        public String form(Model model){
            model.addAttribute("topic", new Topic());
            return "topic-form";
    }

        @PostMapping("/form")
        public String addTopic(@ModelAttribute("topic") Topic topic) {
            repository.add(topic);
            return "redirect:/topic/display";
        }

    @GetMapping("/detail/{maTopic}")
    public String detail(@PathVariable("maTopic") int maTopic, Model model) {
        Topic topic = repository.getOne(maTopic);
        model.addAttribute("topic", topic);
        return "topic-form";
    }

    @GetMapping("/delete/{maTopic}")
    public String deleteMonHoc(@PathVariable("maTopic") int maTopic) {
        repository.delete(repository.getOne(maTopic));
        return "redirect:/topic/display";
    }
}
