
import java.util.Scanner;

public class EmployeeService {

    private final EmployeeDAO dao = new EmployeeDAO();
    private final Scanner sc;

    public EmployeeService(Scanner sc) {
        this.sc = sc;
    }

    private int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private double readSalary(String message) {
        while (true) {
            System.out.print(message);
            try {
                double salary = Double.parseDouble(sc.nextLine().trim());
                if (Double.isFinite(salary) && salary >= 0
                        && salary < 100000000) {
                    return salary;
                }
            } catch (NumberFormatException e) {
                // Show the validation message below.
            }
            System.out.println("Enter a valid non-negative salary.");
        }
    }

    public void addEmployee() {
        System.out.print("Enter name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter email: ");
        String email = sc.nextLine().trim();

        System.out.print("Enter department: ");
        String department = sc.nextLine().trim();

        if (name.isEmpty() || email.isEmpty() || department.isEmpty()) {
            System.out.println("Fields cannot be empty.");
            return;
        }

        double salary = readSalary("Enter salary: ");

        Employee e = new Employee(name, email, department, salary);

        if (dao.addEmployee(e)) {
            System.out.println("Employee added successfully!");
        }
    }

    public void viewAllEmployees() {
        dao.viewAllEmployees();
    }

    public void searchEmployee() {
        int id = readInt("Enter employee ID: ");
        if (id <= 0) {
            System.out.println("ID must be positive.");
            return;
        }
        dao.searchEmployee(id);
    }

    public void updateEmployee() {
        int id = readInt("Enter employee ID: ");
        if (id <= 0) {
            System.out.println("ID must be positive.");
            return;
        }

        System.out.print("Enter new name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter new email: ");
        String email = sc.nextLine().trim();

        System.out.print("Enter new department: ");
        String department = sc.nextLine().trim();

        if (name.isEmpty() || email.isEmpty() || department.isEmpty()) {
            System.out.println("Fields cannot be empty.");
            return;
        }

        if (dao.updateEmployee(id, name, email, department)) {
            System.out.println("Employee details updated successfully!");
        }
    }

    public void updateSalary() {
        int id = readInt("Enter employee ID: ");
        if (id <= 0) {
            System.out.println("ID must be positive.");
            return;
        }

        double salary = readSalary("Enter new salary: ");

        if (dao.updateSalary(id, salary)) {
            System.out.println("Salary updated successfully!");
        }
    }

    public void deleteEmployee() {
        int id = readInt("Enter employee ID: ");
        if (id <= 0) {
            System.out.println("ID must be positive.");
            return;
        }

        if (dao.deleteEmployee(id)) {
            System.out.println("Employee deleted successfully!");
        }
    }

    public void displayByDepartment() {
        System.out.print("Enter department: ");
        String department = sc.nextLine().trim();

        if (department.isEmpty()) {
            System.out.println("Department cannot be empty.");
            return;
        }

        dao.displayByDepartment(department);
    }

    public void displayHighestPaidEmployee() {
        dao.displayHighestPaidEmployee();
    }

    public void displayAverageSalary() {
        dao.displayAverageSalary();
    }

    public int readMenuChoice() {
        return readInt("Enter Your Choice: ");
    }
}
