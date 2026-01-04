package decorator;

public class EmployeeDecorator implements IEmployee {
    IEmployee employee;
    public EmployeeDecorator(IEmployee employee) {
        this.employee = employee;
    }

    @Override
    public String getName() {
        return this.employee.getName();
    }

    @Override
    public void doWork() {
        this.employee.doWork();
    }
}
