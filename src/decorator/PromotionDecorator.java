package decorator;

public class PromotionDecorator extends EmployeeDecorator {
    public PromotionDecorator(IEmployee employee) {
        super(employee);
    }

    @Override
    public void doWork() {
        super.doWork();
        System.out.println(super.getName() + " gets promotion!");
    }
}
