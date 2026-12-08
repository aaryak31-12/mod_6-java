
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

// setting the url path for the servlet
@WebServlet("/Exercise37_05")
public class Exercise37_05 extends HttpServlet {

    // handling the GET request from the HTML form
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // setting the response type to HTML
        response.setContentType("text/html");

        //creating a writer to display the results in the browser
        PrintWriter out = response.getWriter();

        // receiving and convert the loan amount from the form
        double loanAmount = Double.parseDouble(
            request.getParameter("loanAmount"));

        // receiving and convert the annual interest rate
        double annualInterestRate = Double.parseDouble(
            request.getParameter("annualInterestRate"));

        // receiving and convert the number of years
        int numberOfYears = Integer.parseInt(
            request.getParameter("numberOfYears"));

        // creating a Loan object using the user's input
        Loan loan = new Loan(annualInterestRate,
                             numberOfYears, loanAmount);

        // displaying the loan information
        out.println("Loan Amount: " + loanAmount + "<br>");
        out.println("Annual Interest Rate: " +
                    annualInterestRate + "<br>");
        out.println("Number of Years: " + numberOfYears + "<br>");

        // calculating and display the monthly payment
        out.println("Monthly Payment: " +
                    loan.getMonthlyPayment() + "<br>");

        // calculating and display the total payment
        out.println("Total Payment: " +
                    loan.getTotalPayment());
    }
}