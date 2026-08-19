package com.example.districtquizapp.servlet;

import com.example.districtquizapp.dao.QuestionDAO;
import com.example.districtquizapp.model.Question;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/quiz")
public class QuizServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        QuestionDAO questionDAO = new QuestionDAO();

        // Get 10 random Tangail questions
        List<Question> questions =
                questionDAO.getRandomQuestions(10);

        // Save the 10 questions in session
        request.getSession().setAttribute(
                "quizQuestions",
                questions
        );

        // Send questions to quiz.jsp
        request.setAttribute(
                "questions",
                questions
        );

        // Open quiz page
        request.getRequestDispatcher("quiz.jsp")
                .forward(request, response);
    }
}