
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Connection con = DBConnection.getConnection()) {
            System.out.println("MySQL connected successfully!");
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
            System.out.println("Check your MySQL service, password and JAR.");
            return;
        }

        try (Scanner sc = new Scanner(System.in)) {
            EmployeeService service = new EmployeeService(sc);
            boolean running = true;

            while (running) {
                System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
                System.out.println("1. Add Employee");
                System.out.println("2. View All Employees");
                System.out.println("3. Search Employee");
                System.out.println("4. Update Employee Details");
                System.out.println("5. Update Employee Salary");
                System.out.println("6. Delete Employee");
                System.out.println("7. Display Employees by Department");
                System.out.println("8. Display Highest Paid Employee");
                System.out.println("9. Display Average Salary");
                System.out.println("10. Exit");

                try {
                    int choice = service.readMenuChoice();

                    switch (choice) {
                        case 1:
                            service.addEmployee();
                            break;
                        case 2:
                            service.viewAllEmployees();
                            break;
                        case 3:
                            service.searchEmployee();
                            break;
                        case 4:
                            service.updateEmployee();
                            break;
                        case 5:
                            service.updateSalary();
                            break;
                        case 6:
                            service.deleteEmployee();
                            break;
                        case 7:
                            service.displayByDepartment();
                            break;
                        case 8:
                            service.displayHighestPaidEmployee();
                            break;
                        case 9:
                            service.displayAverageSalary();
                            break;
                        case 10:
                            running = false;
                            System.out.println("Thank you! Application closed.");
                            break;
                        default:
                            System.out.println("Invalid choice. Enter 1 to 10.");
                    }
                } catch (Exception e) {
                    System.out.println("Unexpected error: " + e.getMessage());
                }
            }
        }
    }
}
