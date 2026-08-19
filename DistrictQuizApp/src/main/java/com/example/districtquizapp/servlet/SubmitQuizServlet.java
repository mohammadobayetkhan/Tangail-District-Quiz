package com.example.districtquizapp.servlet;

import com.example.districtquizapp.model.Question;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/submitQuiz")
public class SubmitQuizServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        List<Question> questions =
                (List<Question>) request.getSession()
                        .getAttribute("quizQuestions");

        int score = 0;

        if (questions != null) {

            for (Question question : questions) {

                String userAnswer = request.getParameter(
                        "question_" + question.getId()
                );

                if (userAnswer != null &&
                        userAnswer.equalsIgnoreCase(
                                question.getCorrectOption())) {

                    score++;
                }
            }
        }

        int total = questions != null ? questions.size() : 0;

        request.setAttribute("score", score);
        request.setAttribute("total", total);

        request.getRequestDispatcher("result.jsp")
                .forward(request, response);
    }
}