package main;

import builder.Employee;
import builder.Heroes;
import enums.Gender;
import enums.Position;
import enums.Role;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;


public class Main {

    static void main (String[] args) {

        /****************  Partitioning  **********************/

        var heroes = Arrays.asList(
                (new Heroes.BuilderHeroes()
                        .setRegion("NOXUS")
                        .setRole(Role.TOP)
                        .setGender(Gender.MALE)
                        .build()),
                (new Heroes.BuilderHeroes()
                        .setName("Katarina")
                        .setRegion("NOXUS")
                        .setRole(Role.MID)
                        .setGender(Gender.FEMALE)
                        .build()),
                (new Heroes.BuilderHeroes()
                        .setName("Lee Sin")
                        .setRole(Role.JUNGLE)
                        .setGender(Gender.MALE)
                        .build()),
                (new Heroes.BuilderHeroes()
                        .setName("Sona")
                        .setRegion("IONIA")
                        .setRole(Role.SUPPORT)
                        .setGender(Gender.FEMALE)
                        .build()),
                (new Heroes.BuilderHeroes()
                        .setName("Ezreal")
                        .setRole(Role.BOT)
                        .setGender(Gender.MALE)
                        .build()),
                (new Heroes.BuilderHeroes()
                        .setName("Garen")
                        .setRegion("Demacia")
                        .setRole(Role.TOP)
                        .setGender(Gender.MALE)
                        .build())

        );

        int pageNumber = 4;
        int pageSize = 2;

        heroes.stream()
                .skip((pageNumber - 1) * pageSize)
                .limit(pageSize)
                .collect(Collectors.groupingBy(Heroes::getRole))
                .forEach((key, value) -> {
                    System.out.println(key);
                    value.forEach(Heroes::showDetails);
                });

//        var employees = Arrays.asList(
//                (new Employee.EmployeeBuilder()
//                        .setName("Marco")
//                        .setAge(25)
//                        .setGender(Gender.MALE)
//                        .setPosition(Position.MANAGER)
//                        .build()),
//                (new Employee.EmployeeBuilder()
//                        .setName("Jacob")
//                        .setAge(22)
//                        .setGender(Gender.MALE)
//                        .setPosition(Position.BOSS)
//                        .build()),
//                (new Employee.EmployeeBuilder()
//                        .setName("Johna")
//                        .setAge(23)
//                        .setGender(Gender.FEMALE)
//                        .setPosition(Position.STAFF)
//                        .build())
//        );


//
//        employees.stream()
//                .sorted(((o1, o2) -> o1.getAge() > o2.getAge() ? 1 :-1 ))
//                .collect(Collectors.partitioningBy(employee -> employee.getGender().equals(Gender.MALE)))
//                .forEach((key, value) -> {
//                    System.out.println(key ? Gender.MALE : Gender.FEMALE);
//                    value.forEach(Employee::show);
//                });

//        partitioned.get(true).forEach(value -> {
//            System.out.println("Male");
//            value.show();
//        });
//
//        System.out.println();
//
//        partitioned.get(false).forEach(value -> {
//            System.out.println("Female");
//            value.show();
//        });


//        var heroes = Arrays.asList(
//                (new Heroes.BuilderHeroes()
//                        .setRegion("NOXUS")
//                        .setRole(Role.TOP)
//                        .setGender(Gender.MALE)
//                        .build()),
//                (new Heroes.BuilderHeroes()
//                        .setName("Katarina")
//                        .setRegion("NOXUS")
//                        .setRole(Role.MID)
//                        .setGender(Gender.FEMALE)
//                        .build())
//
//        );
//
//        heroes.stream()
//                .collect(Collectors.partitioningBy(h -> h.getGender() == Gender.MALE))
//                .forEach((key, value) -> {
//                    System.out.println(key ? Gender.MALE : Gender.FEMALE);
//                    value.forEach(Heroes::showDetails);
//                });


        /*************** FLUENT API *********************/
//        var person = new Employee()
//                .setName("Jacob")
//                .setAge("22")
//                .setSalary(36.000);
//
//        System.out.println(person);


        /************** BUILDER DESIGN PATTERN ***************/

//        new Heroes.BuilderHeroes()
//                .setName("Garen")
//                .setRegion("Demacia")
//                .build()
//                .showDetails();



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
