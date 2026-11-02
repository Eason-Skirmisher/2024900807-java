public class Main {
    public static void main(String[] args) {
        Employee[] team = {
            new Employee("Li Wei", 8000),
            new Manager("Zhang Min", 10000, 2000),
            new Intern("Wang Fang", 5000)
        };
        for (Employee e : team) {
            System.out.println(e);
        }
        System.out.println("Payroll: " + payroll(team));
    }

    static double payroll(Employee[] team) {
        double sum = 0;
        for (Employee e : team) {
            sum = sum + e.pay();
        }
        return sum;
    }
}