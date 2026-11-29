public class Tester extends Employee {

    public Tester(int employeeId, String name,
                  double salary, Department department) {

        super(employeeId, name, salary, department);
    }

    @Override
    public double calculateBonus() {

        return getSalary() * 0.10;
    }
}