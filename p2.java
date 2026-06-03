public class Employee {
    int basicsalary = 30000;

    public void Calculatesalary() {
        int bonus = 5000;
        System.out.println("Basic salary : " + basicsalary);
        System.out.println("Bonus : " + bonus);
        System.out.println("Total salary : " + (basicsalary + bonus));
    }

    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.Calculatesalary();
    }
}
