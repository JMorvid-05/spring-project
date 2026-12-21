package jv.spia.spring_project.responses;

import java.util.List;

import jv.spia.spring_project.entity.ResAnswer;

public record AnswerGeneric(
    List<ResAnswer> answers
) {
    
}
