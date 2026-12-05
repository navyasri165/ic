public class Developer extends Employee {

    public Developer(int employeeId, String name,
                     double salary, Department department) {

        super(employeeId, name, salary, department);
    }

    @Override
    public double calculateBonus() {

        return getSalary() * 0.20;
    }
}