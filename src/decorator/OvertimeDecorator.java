package decorator;

public class OvertimeDecorator extends EmployeeDecorator{
    public OvertimeDecorator(IEmployee employee) {
        super(employee);
    }

    @Override
    public void doWork() {
        super.doWork();
        System.out.println(super.getName() + " is working overtime...");
    }
}
