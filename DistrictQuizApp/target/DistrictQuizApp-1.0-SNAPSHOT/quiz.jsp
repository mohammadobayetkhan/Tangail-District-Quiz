<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.example.districtquizapp.model.Question" %>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <title>District Quiz</title>

    <link rel="stylesheet" href="style.css">

</head>

<body>

<div class="quiz-container">

    <h1>Tangail District Quiz</h1>

    <p class="quiz-subtitle">
        Test Your Knowledge
    </p>

    <form action="submitQuiz" method="post">

        <%
            List<Question> questions =
                    (List<Question>) request.getAttribute("questions");

            int questionNumber = 1;

            for (Question question : questions) {
        %>

        <div class="question-card">

            <h2>
                <%= questionNumber %>.
                <%= question.getQuestionText() %>
            </h2>

            <p class="district-name">
                District: <%= question.getDistrict() %>
            </p>

            <label>
                <input type="radio"
                       name="question_<%= question.getId() %>"
                       value="A"
                       required>

                <%= question.getOptionA() %>
            </label>

            <label>
                <input type="radio"
                       name="question_<%= question.getId() %>"
                       value="B">

                <%= question.getOptionB() %>
            </label>

            <label>
                <input type="radio"
                       name="question_<%= question.getId() %>"
                       value="C">

                <%= question.getOptionC() %>
            </label>

            <label>
                <input type="radio"
                       name="question_<%= question.getId() %>"
                       value="D">

                <%= question.getOptionD() %>
            </label>

        </div>

        <%
                questionNumber++;
            }
        %>

        <button type="submit" class="submit-button">
            SUBMIT QUIZ
        </button>

    </form>

</div>

</body>
</html>