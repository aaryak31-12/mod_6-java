public class Loan {

    //this is variables to store loan information
    private double annualInterestRate;
    private int numberOfYears;
    private double loanAmount;

    // default constructor with loan values
    public Loan() {
        this(2.5, 1, 1000);
    }

    // constructor
    public Loan(double annualInterestRate, int numberOfYears,
                double loanAmount) {
        this.annualInterestRate = annualInterestRate;
        this.numberOfYears = numberOfYears;
        this.loanAmount = loanAmount;
    }

    // calculating the monthly loan payment
    public double getMonthlyPayment() {

        // converting the annual interest rate to a monthly rate
        double monthlyInterestRate = annualInterestRate / 1200;

        // calculating the monthly payment using the loan formula
        double monthlyPayment = loanAmount * monthlyInterestRate /
            (1 - 1 / Math.pow(1 + monthlyInterestRate,
                              numberOfYears * 12));

        return monthlyPayment;
    }

    // calculating the total payment over the entire loan period
    public double getTotalPayment() {
        return getMonthlyPayment() * numberOfYears * 12;
    }
}