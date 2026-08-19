package com.example.districtquizapp.dao;

import com.example.districtquizapp.model.Question;
import com.example.districtquizapp.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class QuestionDAO {

    private Connection connection;

    public QuestionDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Question> getRandomQuestions(int limit) {

        List<Question> questions = new ArrayList<>();

        String sql =
                "SELECT * FROM questions " +
                        "WHERE district = 'Tangail' " +
                        "ORDER BY RAND() " +
                        "LIMIT ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, limit);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {

                Question question = new Question();

                question.setId(resultSet.getInt("id"));
                question.setQuestionText(
                        resultSet.getString("question_text")
                );

                question.setOptionA(
                        resultSet.getString("option_a")
                );

                question.setOptionB(
                        resultSet.getString("option_b")
                );

                question.setOptionC(
                        resultSet.getString("option_c")
                );

                question.setOptionD(
                        resultSet.getString("option_d")
                );

                question.setCorrectOption(
                        resultSet.getString("correct_option")
                );

                question.setDistrict(
                        resultSet.getString("district")
                );

                questions.add(question);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return questions;
    }
}