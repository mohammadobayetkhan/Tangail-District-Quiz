<%@ page contentType="text/html;charset=UTF-8" %>

<%
    Integer score = (Integer) request.getAttribute("score");
    Integer total = (Integer) request.getAttribute("total");

    if (score == null) {
        score = 0;
    }

    if (total == null) {
        total = 0;
    }

    double percentage = 0;

    if (total > 0) {
        percentage = ((double) score / total) * 100;
    }
%>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <title>Quiz Result</title>

    <link rel="stylesheet" href="style.css">

</head>

<body>

<div class="result-container">

    <h1>🎉 Quiz Completed!</h1>

    <p class="result-message">
        Here is your quiz result.
    </p>

    <div class="score-box">

        <h2>Your Score</h2>

        <p class="score">
            <%= score %> / <%= total %>
        </p>

        <p class="percentage">
            Percentage: <%= String.format("%.2f", percentage) %>%
        </p>

    </div>

    <a href="quiz" class="start-button">
        TRY AGAIN
    </a>

    <a href="index.jsp" class="home-button">
        HOME
    </a>

</div>

</body>

</html>