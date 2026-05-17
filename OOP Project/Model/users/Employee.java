package users;
import management.UniversityDatabase;


public abstract class Employee extends User {
    private static final long serialVersionUID = 1L;
    private double salary;

    public Employee() { super(); }

    public Employee(String id, String password, String firstName, String lastName, String email) {
        super(id, password, firstName, lastName, email);
    }

    public void sendMessage(Employee to, String msg) {
        if (to == null) return;
        String fullMsg = "From " + getUsername() + ": " + msg;
        to.update(fullMsg);
        UniversityDatabase.getInstance().addLog("Message sent from " + getId() + " to " + to.getId());
    }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}
