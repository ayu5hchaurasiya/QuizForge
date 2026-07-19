package com.ayushcodes.quizapp.Controller;
import com.ayushcodes.quizapp.Model.AnswerDTO;
import com.ayushcodes.quizapp.Model.QuizDTO;
import com.ayushcodes.quizapp.Model.ResultDTO;
import com.ayushcodes.quizapp.Service.QuestionService;
import com.ayushcodes.quizapp.Model.question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("question")
public class QuestionController
{
    @Autowired
    QuestionService questionService;

    @GetMapping("allquestion")
    public ResponseEntity<List<question>> getallquestion()
    {
        return questionService.getallquestion();
    }
    @GetMapping("category/{category}")
    public ResponseEntity<List<question>> getquestionsbycategory(@PathVariable String category)
    {
        return questionService.getquestionbycategory(category);
    }
    @PostMapping("add")
    public ResponseEntity<String> addquestions(@RequestBody question Question)
    {
        return questionService.addquestion(Question);
    }
    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deletequestions(@PathVariable Integer id )
    {
        return questionService.deletequestion(id);
    }
    @PutMapping("Update/{id}")
    public ResponseEntity<String> updatequestions(@PathVariable Integer id, @RequestBody question Question)
    {
        return questionService.updatequestion(id,Question);
    }
    @GetMapping("generate-quiz")
    public ResponseEntity<List<QuizDTO>> GenerateQuiz()
    {
        return questionService.generateQuiz();
    }
    @PostMapping("submit-quiz")
    public ResponseEntity<ResultDTO> submitQuiz(@RequestBody List<AnswerDTO> submittedAnswers)
    {
        return questionService.evaluateQuiz(submittedAnswers);
    }

}
