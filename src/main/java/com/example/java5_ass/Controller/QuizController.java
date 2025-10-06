package com.example.java5_ass.Controller;

import com.example.java5_ass.Entity.Question;
import com.example.java5_ass.Entity.QuizResult;
import com.example.java5_ass.Entity.Topic;
import com.example.java5_ass.Repository.QuestionRepository;
import com.example.java5_ass.Repository.QuizResultRepository;
import com.example.java5_ass.Repository.TopicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/quiz")
public class QuizController {
    @Autowired
    private TopicRepository topicRepository;
    @Autowired
    private QuestionRepository questionRepository;
    @Autowired
    private QuizResultRepository quizResultRepository;

    // Hiển thị form chọn chủ đề để thi
    @GetMapping("/by-topic/{topicId}")
    public String quizByTopic(@PathVariable("topicId") int topicId, Model model) {
        List<Question> questions = questionRepository.getQuestionsByTopicId(topicId);
        model.addAttribute("questions", questions);
        model.addAttribute("topicId", topicId);
        return "quiz-form";
    }

    // Xử lý nộp bài và tính điểm
    @PostMapping("/submit")
    public String submitQuiz(@RequestParam("topicId") int topicId,
                             @RequestParam("answers") String[] answers,
                             Model model) {
        List<Question> questions = questionRepository.getQuestionsByTopicId(topicId);
        int score = 0;
        for (int i = 0; i < questions.size(); i++) {
            if (i < answers.length && questions.get(i).getCorrectAnswer().equalsIgnoreCase(answers[i])) {
                score++;
            }
        }
        // Lưu kết quả
        QuizResult result = new QuizResult();
        result.setTopic(topicRepository.getOne(topicId));
        result.setScore(score);
        result.setTotalQuestion(questions.size());
        quizResultRepository.add(result);
        model.addAttribute("score", score);
        model.addAttribute("total", questions.size());
        return "result-display";
    }
}
