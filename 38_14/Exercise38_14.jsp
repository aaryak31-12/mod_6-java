<%@ page import="java.util.Random" %>

<!DOCTYPE html>
<html>
<head>
    <title>Addition Quiz</title>
</head>
<body>

<form action="Exercise38_14Result.jsp" method="post">

    <%
        // creating a Random object to generate numbers
        Random random = new Random();

        // generating 10 addition questions
        for (int i = 0; i < 10; i++) {

            // generating random numbers for each question
            int number1 = 20 + random.nextInt(10);
            int number2 = 1 + random.nextInt(10);
    %>

        <!-- displaying the addition question -->
        <%= number1 %> + <%= number2 %> =

        <!-- getting the user's answer -->
        <input type="text" name="answer<%= i %>" size="4">

        <!-- sending the original numbers to the result page -->
        <input type="hidden" name="number1_<%= i %>"
               value="<%= number1 %>">

        <input type="hidden" name="number2_<%= i %>"
               value="<%= number2 %>">

        <br>

    <%
        }
    %>

    <br>

    <!-- submitting the quiz -->
    <input type="submit" value="Submit">

    Click the browser's Refresh button to get a new quiz.

</form>

</body>
</html>