public class SalaryWorker extends Worker {
    double annualSalary = 0.0;
    public SalaryWorker(String firstName, String lastName, String ID, String title, int YOB, double hourlyPayRate,double annualSalary) {
        // Call the Person constructor once with all required parameters
        super(firstName, lastName, ID, title, YOB,hourlyPayRate);
        this.annualSalary =annualSalary;
    }

    @Override
    double calculateWeeklyPay(double hoursWorked){

        double weeklyPay = 0.0;
        weeklyPay =   annualSalary / 52;

        return weeklyPay;


    }

    @Override
    public void displayWeeklyPay(double hoursWorked) {

        double weeklyPay = calculateWeeklyPay(hoursWorked);

        System.out.println("==== Weekly Pay Stub ====");
        System.out.println("Salary Worker: " + title + " " + firstName + " " + lastName + "\n");

        System.out.printf("%-20s%-20s%n", "DESCRIPTION", "AMOUNT");
        System.out.println("----------------------------------------");
        System.out.printf("%-20s$%-19.2f%n", "Annual Salary", annualSalary);
        System.out.printf("%-20s$%-19.2f%n", "Weekly Pay", weeklyPay);
        System.out.println("----------------------------------------");
        System.out.printf("%-20s$%-19.2f%n", "TOTAL PAY THIS WEEK", weeklyPay);
        System.out.println("========================================");
    }

    // CSV representation including annualSalary and weeklyPay
    @Override
    public String toCSV() {
        double weeklyPay = calculateWeeklyPay(0); // hoursWorked ignored
        return firstName + "," + lastName + "," + ID + "," + title + "," + YOB + "," + annualSalary + "," + weeklyPay;
    }

    // JSON representation including annualSalary and weeklyPay
    @Override
    public String toJSON() {
        double weeklyPay = calculateWeeklyPay(0);
        return "{"
                + "\"firstName\":\"" + firstName + "\","
                + "\"lastName\":\"" + lastName + "\","
                + "\"ID\":\"" + ID + "\","
                + "\"title\":\"" + title + "\","
                + "\"YOB\":" + YOB + ","
                + "\"annualSalary\":" + annualSalary + ","
                + "\"weeklyPay\":" + weeklyPay
                + "}";
    }

    // XML representation including annualSalary and weeklyPay
    @Override
    public String toXML() {
        double weeklyPay = calculateWeeklyPay(0);
        return "<SalaryWorker>"
                + "<firstName>" + firstName + "</firstName>"
                + "<lastName>" + lastName + "</lastName>"
                + "<ID>" + ID + "</ID>"
                + "<title>" + title + "</title>"
                + "<YOB>" + YOB + "</YOB>"
                + "<annualSalary>" + annualSalary + "</annualSalary>"
                + "<weeklyPay>" + weeklyPay + "</weeklyPay>"
                + "</SalaryWorker>";
    }

}
