import java.util.ArrayList;

public class InheritanceDemo {
    public static void main(String[] args) {

        Worker opey = new Worker("opey","obute","000001",
                "Mr",2005,35);
        Worker Dan = new Worker("Dan","boot","000002",
                "Dr",1965,50);
        Worker mateo = new Worker("mateo","garcia",
                "000003","Mr",2000,20);

        SalaryWorker justin = new SalaryWorker("justin","smith", "000004","Dr",1980
                ,25,50000);
        SalaryWorker mary = new SalaryWorker("mary","manning","000005",
                "Ms",1970,20,45000);
        SalaryWorker shaniqua = new SalaryWorker("shaniqua","richardson","000006",
                "Dr",1986,50,100000);

        ArrayList<Worker> workers = new ArrayList<>();

        workers.add(opey);
        workers.add(Dan);
        workers.add(mateo);
        workers.add(justin);
        workers.add(mary);
        workers.add(shaniqua);


        for (int i = 0; i < 3; i++ ){

            if (i==0) {
                for (Worker w : workers) {
                    w.calculateWeeklyPay(40);
                    w.displayWeeklyPay(40);
                }
            }

            if (i==1) {
                for (Worker w : workers) {
                    w.calculateWeeklyPay(50);
                    w.displayWeeklyPay(50);
                }
            }

            if (i==2) {
                for (Worker w : workers) {
                    w.calculateWeeklyPay(40);
                    w.displayWeeklyPay(40);
                }
            }






        }



    }





}