package com.telusko.question_service.Controller;

import com.telusko.question_service.Dto.QuestionDTO.QuestionRequestDTO;
import com.telusko.question_service.Dto.QuestionDTO.QuestionResponseDTO;
import com.telusko.question_service.Dto.QuestionDTO.QuizRequestDTO;
import com.telusko.question_service.Model.Question;
import com.telusko.question_service.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @GetMapping("allquestions")
    public ResponseEntity<List<Question>> getAllQuestions() {
        return questionService.getAllQuestions();
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getAllQuestionsByCategory(@PathVariable String category) {
        return questionService.getQuestionsByCategory(category);
    }

    @PostMapping("addquestion")
    public ResponseEntity<QuestionResponseDTO> addQuestion(@RequestBody QuestionRequestDTO question) {
        return questionService.addQuestion(question);
    }

    @PutMapping("updatequestion/{id}")
    public ResponseEntity<QuestionResponseDTO> updateQuestion(@PathVariable Integer id, @RequestBody QuestionRequestDTO question) {
        return questionService.updateQuestion(id, question);
    }

    @DeleteMapping("deletequestion/{id}")
    public ResponseEntity<String> deleteQuestion(@PathVariable Integer id) {
        return questionService.deleteQuestion(id);
    }

    @GetMapping("generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String categoryName, @RequestParam int numQuestions) {
        return questionService.getQuestionsForQuiz(categoryName,numQuestions);
    }

    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionResponseDTO>> getQuestionsFromId(@RequestBody List<Integer> ids) {
        return questionService.getQuestionsFromId(ids);
    }

    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<QuizRequestDTO> responses) {
        return questionService.getScore(responses);
    }

}
