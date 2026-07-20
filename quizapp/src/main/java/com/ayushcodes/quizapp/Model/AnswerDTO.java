package com.ayushcodes.quizapp.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AnswerDTO
{
    private Integer questionId;
    private String selectedOption;
}
