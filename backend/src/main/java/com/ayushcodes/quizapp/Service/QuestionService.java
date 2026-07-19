package com.ayushcodes.quizapp.Service;

import com.ayushcodes.quizapp.Model.AnswerDTO;
import com.ayushcodes.quizapp.Model.QuizDTO;
import com.ayushcodes.quizapp.Model.ResultDTO;
import com.ayushcodes.quizapp.dao.QuestionDao;
import com.ayushcodes.quizapp.Model.question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class QuestionService
{
    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<List<question>> getquestionbycategory(String category)
    {
        try {
            return new ResponseEntity<>(questionDao.findByCategory(category), HttpStatus.OK);
        }
        catch(Exception e)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<List<question>> getallquestion()
    {
        try {
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        }
        catch (Exception e)
        {
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<String> addquestion(question question)
    {
        try {
            questionDao.save(question);
            return new ResponseEntity<>("Question added successfully", HttpStatus.CREATED);
        }
        catch (Exception e)
        {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<String> deletequestion(Integer id)
    {
        try {
            if (questionDao.findById(id).isPresent()) {
                questionDao.deleteById(id);
                return new ResponseEntity<>("Question deleted successfully", HttpStatus.OK);
            }
            else {
                return new ResponseEntity<>("Question with id: " + id + " not found", HttpStatus.NOT_FOUND);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Error deleting question", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<String> updatequestion(Integer id, question question)
    {
        try {
            if (questionDao.findById(id).isPresent()) {
                question.setId(id);
                questionDao.save(question);
                return new ResponseEntity<>("Question updated successfully", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Question with id: " + id + " not found", HttpStatus.NOT_FOUND);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Error updating question", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<List<QuizDTO>> generateQuiz()
    {
        List<question> Allquestions=questionDao.findAll();
        Collections.shuffle(Allquestions);
        int quizsize= Math.min(Allquestions.size(),5);
        List<question> Selectedquestions=Allquestions.subList(0,quizsize);
        List<QuizDTO> quizDTOs = new ArrayList<>();
        for(int i=0;i<Selectedquestions.size();i++)
        {
            question q=Selectedquestions.get(i);
            QuizDTO Dto= new  QuizDTO(q.getId(),q.getQuestionText(),q.getOptionA(),q.getOptionB(),q.getOptionC(),q.getOptionD(),q.getDifficultyLevel());
            quizDTOs.add(Dto);
        }
        return new ResponseEntity<>(quizDTOs, HttpStatus.CREATED);
    }

    public ResponseEntity<ResultDTO> evaluateQuiz(List<AnswerDTO> submittedAnswers)
    {
        int correctCount = 0;

        for (int i = 0; i < submittedAnswers.size(); i++)
        {
            AnswerDTO answer = submittedAnswers.get(i);

            Optional<question> questionOpt = questionDao.findById(answer.getQuestionId());

            if (questionOpt.isPresent())
            {
                question q = questionOpt.get();
                if (q.getCorrectAnswer().equalsIgnoreCase(answer.getSelectedOption()))
                {
                    correctCount++;
                }
            }
        }

        int total = submittedAnswers.size();
        int score = (int) (((double) correctCount / total) * 100);
        ResultDTO result = new ResultDTO(total, correctCount, score);
        return new ResponseEntity<>(result, HttpStatus.OK);

    }
}
