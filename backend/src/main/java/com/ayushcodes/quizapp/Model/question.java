package com.ayushcodes.quizapp.Model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class question
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name ="question_text")
    private String questionText;
    @Column(name="option_a")
    private String optionA;
    @Column(name="option_b")
    private String optionB;
    @Column(name="option_c")
    private String optionC;
    @Column(name="option_d")
    private String optionD;
    @Column(name="correct_answer")
    private String correctAnswer;
    private String category;
    @Column(name = "difficulty_level")
    private String difficultyLevel;

}
