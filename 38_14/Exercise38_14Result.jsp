<!DOCTYPE html>
<html>
<head>
    <title>Addition Quiz Answer</title>
</head>
<body>

<%
    // keeping track of the number of correct answers
    int correctCount = 0;

    // checking all 10 answers
    for (int i = 0; i < 10; i++) {

        // receiving the original numbers
        int number1 = Integer.parseInt(
            request.getParameter("number1_" + i));

        int number2 = Integer.parseInt(
            request.getParameter("number2_" + i));

        // receiving the user's answer
        String answer = request.getParameter("answer" + i);

        // calculating the correct answer
        int correctAnswer = number1 + number2;

        // displaying the question and the user's answer
        out.print(number1 + " + " + number2 + " = " + answer);

        // checking if the answer is correct
        if (String.valueOf(correctAnswer).equals(answer.trim())) {
            out.println(" Correct<br>");
            correctCount++;
        } else {
            out.println(" Wrong<br>");
        }
    }

    // displaying the total number of correct answers
    out.println("The total correct count is " + correctCount);
%>

</body>
</html>