public class Intern extends Employee{
    public Intern(String name, double salary) {
        super(name, salary);
    }

    @Override 
    public double pay() {
        return super.pay() * 0.6;
    }
}
