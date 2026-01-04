package main;

import builder.Heroes;
import enums.Gender;
import fluent.Employee;


public class Main {

    public static void main (String[] args) {

        /*************** FLUENT API *********************/
        var person = new Employee()
                .setName("Jacob")
                .setAge("22")
                .setSalary(36.000);

        System.out.println(person);


        /************** BUILDER DESIGN PATTERN ***************/

        new Heroes.BuilderHeroes()
                .setName("Garen")
                .setRegion("Demacia")
                .build()
                .showDetails();



        /************** DECORATOR DESIGN PATTERN ***************/
//        IEmployee staff = new Staff("Jacob");
//
//        staff = new OvertimeDecorator(staff);
//        staff.doWork();
//
//        staff = new PromotionDecorator(staff);
//        staff.doWork();




//        IChampion midLane = new Champion("Yasuo");
//        midLane = new BlueBuffDecorator(midLane);
//        midLane.addBuff();
//
//        midLane = new RedBuffDecorator(midLane);
//        midLane.addBuff();


//    IEmployee staff = new Staff("Marco");
//    staff = new OvertimeDecorator(staff);
//    staff.doWork();
//
//    System.out.println();
//
//    staff = new BonusDecorator(staff);
//    staff.doWork();

    }
}
