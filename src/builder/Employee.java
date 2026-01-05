package builder;

import enums.Gender;
import enums.Position;

public class Employee {
    private final String name;
    private final int age;
    private final Gender gender;
    private final Position position;

    public Gender getGender() {
        return gender;
    }

    public Position getPosition() {
        return position;
    }

    private Employee (EmployeeBuilder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.gender = builder.gender;
        this.position = builder.position;
    }

    public int getAge() {
        return age;
    }

    public void show(){
        System.out.format("Name: %s Age: %d Gender: %s Position: %s \n",
                name != null ? name : "<No name>",
                age,
                gender != null ? gender : "<No gender>",
                position != null ? position : "<No position>"
        );
    }

    public static class EmployeeBuilder {
        String name;
        int age;
        Gender gender;
        Position position;

        public String getName() {
            return name;
        }

        public EmployeeBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public int getAge() {
            return age;
        }

        public EmployeeBuilder setAge(int age) {
            this.age = age;
            return this;
        }

        public Gender getGender() {
            return gender;
        }

        public EmployeeBuilder setGender(Gender gender) {
            this.gender = gender;
            return this;
        }

        public Position getPosition() {
            return position;
        }

        public EmployeeBuilder setPosition(Position position) {
            this.position = position;
            return this;
        }

        public Employee build() {
            return new Employee(this);
        }
    }
}
