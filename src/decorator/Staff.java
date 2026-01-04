package decorator;

public class Staff implements IEmployee {
    String name;

    public Staff (String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void doWork() {
        System.out.println(this.name + " is working...");
    }
}
