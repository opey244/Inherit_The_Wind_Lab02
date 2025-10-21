public class Worker extends Person {
    double hourlyPayRate = 10 ;
    double totalHoursWorked = 0.0;


    public Worker(String firstName, String lastName, String ID, String title, int YOB, double hourlyPayRate ) {
        // Call the Person constructor once with all required parameters
        super(firstName, lastName, ID, title, YOB);
        this.hourlyPayRate = hourlyPayRate;
    }

    double calculateWeeklyPay(double hoursWorked){
        totalHoursWorked = hoursWorked;
        double weeklyPay = 0.0;
        double overTimeHours = 0.0;
        double overTimePay = 0.0;
        double OVERTIME_RATE = 1.5;
        double regularPay = 0.0;


        if (hoursWorked > 40) {

            overTimeHours = hoursWorked - 40;

            overTimePay = hourlyPayRate * overTimeHours * OVERTIME_RATE;

            regularPay = (40 * hourlyPayRate);

            weeklyPay = regularPay + overTimePay;

            return weeklyPay;

        }else {
            weeklyPay = hoursWorked * hourlyPayRate;

            return weeklyPay;
        }


    }


    void displayWeeklyPay(double hoursWorked){
        totalHoursWorked = hoursWorked;

        double weeklyPay = calculateWeeklyPay(hoursWorked);
        double overTimeHours = 0.0;
        double overTimePay = 0.0;
        double OVERTIME_RATE = 1.5;
        double regularPay = 0.0;
        double regularHours = 40;



        if (hoursWorked > 40) {

            overTimeHours = hoursWorked - 40;

            overTimePay = hourlyPayRate * overTimeHours * OVERTIME_RATE;

            regularPay = (40 * hourlyPayRate);





            // Print table
            System.out.println("==== Weekly Pay Stub ====");
            System.out.println("Worker: " + title + " " + firstName + " " + lastName + "\n");

            System.out.printf("%-15s%-15s%-15s%n", "TYPE", "HOURS", "TOTAL PAY");
            System.out.println("-------------------------------------------");

            System.out.printf("%-15s%-15.2f$%-14.2f%n", "Regular", regularHours, regularPay);
            System.out.printf("%-15s%-15.2f$%-14.2f%n", "Overtime", overTimeHours, overTimePay);
            System.out.println("-------------------------------------------");
            System.out.printf("%-15s%-15.2f$%-14.2f%n", "TOTAL", regularHours + overTimeHours, weeklyPay);
            System.out.println("===========================================");
        }else {


            regularPay = (40 * hourlyPayRate);





            System.out.println("==== Weekly Pay Stub ====");
            System.out.println("Worker: " + title + " " + firstName + " " + lastName + "\n");

            System.out.printf("%-15s%-15s%-15s%n", "TYPE", "HOURS", "TOTAL PAY");
            System.out.println("-------------------------------------------");

            System.out.printf("%-15s%-15.2f$%-14.2f%n", "Regular", hoursWorked, weeklyPay);
            System.out.printf("%-15s%-15.2f$%-14.2f%n", "Overtime", overTimeHours, overTimePay);
            System.out.println("-------------------------------------------");
            System.out.printf("%-15s%-15.2f$%-14.2f%n", "TOTAL", hoursWorked , weeklyPay);
            System.out.println("===========================================");


        }


    }
    public String toCSV() {
        double weeklyPay = calculateWeeklyPay(totalHoursWorked);
        double overTimeHours = 0.0;
        double overTimePay = 0.0;
        double regularPay = 0.0;
        double regularHours = 40;
        double OVERTIME_RATE = 1.5;

        if (totalHoursWorked > 40) {
            overTimeHours = totalHoursWorked - 40;
            overTimePay = hourlyPayRate * overTimeHours * OVERTIME_RATE;
            regularPay = 40 * hourlyPayRate;
        } else {
            regularPay = totalHoursWorked * hourlyPayRate;
        }

        return firstName + "," + lastName + "," + ID + "," + title + "," + YOB + ","
                + hourlyPayRate + "," + regularHours + "," + regularPay + ","
                + overTimeHours + "," + overTimePay + "," + weeklyPay;
    }

    public String toJSON() {
        double weeklyPay = calculateWeeklyPay(totalHoursWorked);
        double overTimeHours = 0.0;
        double overTimePay = 0.0;
        double regularPay = 0.0;
        double regularHours = 40;
        double OVERTIME_RATE = 1.5;

        if (totalHoursWorked > 40) {
            overTimeHours = totalHoursWorked - 40;
            overTimePay = hourlyPayRate * overTimeHours * OVERTIME_RATE;
            regularPay = 40 * hourlyPayRate;
        } else {
            regularPay = totalHoursWorked * hourlyPayRate;
        }

        return "{"
                + "\"firstName\":\"" + firstName + "\","
                + "\"lastName\":\"" + lastName + "\","
                + "\"ID\":\"" + ID + "\","
                + "\"title\":\"" + title + "\","
                + "\"YOB\":" + YOB + ","
                + "\"hourlyPayRate\":" + hourlyPayRate + ","
                + "\"regularHours\":" + regularHours + ","
                + "\"regularPay\":" + regularPay + ","
                + "\"overTimeHours\":" + overTimeHours + ","
                + "\"overTimePay\":" + overTimePay + ","
                + "\"weeklyPay\":" + weeklyPay
                + "}";
    }

    public String toXML() {
        double weeklyPay = calculateWeeklyPay(totalHoursWorked);
        double overTimeHours = 0.0;
        double overTimePay = 0.0;
        double regularPay = 0.0;
        double regularHours = 40;
        double OVERTIME_RATE = 1.5;

        if (totalHoursWorked > 40) {
            overTimeHours = totalHoursWorked - 40;
            overTimePay = hourlyPayRate * overTimeHours * OVERTIME_RATE;
            regularPay = 40 * hourlyPayRate;
        } else {
            regularPay = totalHoursWorked * hourlyPayRate;
        }

        return "<Worker>"
                + "<firstName>" + firstName + "</firstName>"
                + "<lastName>" + lastName + "</lastName>"
                + "<ID>" + ID + "</ID>"
                + "<title>" + title + "</title>"
                + "<YOB>" + YOB + "</YOB>"
                + "<hourlyPayRate>" + hourlyPayRate + "</hourlyPayRate>"
                + "<regularHours>" + regularHours + "</regularHours>"
                + "<regularPay>" + regularPay + "</regularPay>"
                + "<overTimeHours>" + overTimeHours + "</overTimeHours>"
                + "<overTimePay>" + overTimePay + "</overTimePay>"
                + "<weeklyPay>" + weeklyPay + "</weeklyPay>"
                + "</Worker>";
    }




}