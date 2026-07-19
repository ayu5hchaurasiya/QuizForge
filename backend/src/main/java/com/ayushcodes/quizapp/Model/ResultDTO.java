package com.ayushcodes.quizapp.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;

@Data
@AllArgsConstructor
public class ResultDTO
{
    private int totalQuestions;
    private int correctAnswers;
    private int score;
}
