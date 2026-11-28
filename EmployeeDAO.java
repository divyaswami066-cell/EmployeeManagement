
import java.sql.*;

public class EmployeeDAO {

    public boolean addEmployee(Employee e) {
        String sql = "INSERT INTO employee(name,email,department,salary) VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getName());
            ps.setString(2, e.getEmail());
            ps.setString(3, e.getDepartment());
            ps.setDouble(4, e.getSalary());

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Add failed: " + ex.getMessage());
            return false;
        }
    }

    public void viewAllEmployees() {
        String sql = "SELECT * FROM employee";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                display(rs);
            }

        } catch (SQLException ex) {
            System.out.println("View failed: " + ex.getMessage());
        }
    }

    public void searchEmployee(int id) {
        String sql = "SELECT * FROM employee WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    display(rs);
                } else {
                    System.out.println("Employee not found.");
                }
            }

        } catch (SQLException ex) {
            System.out.println("Search failed: " + ex.getMessage());
        }
    }

    public boolean updateEmployee(int id, String name,
                                  String email, String department) {
        String sql = "UPDATE employee SET name=?, email=?, department=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, department);
            ps.setInt(4, id);

            if (ps.executeUpdate() > 0) {
                return true;
            }

            System.out.println("Employee not found.");
            return false;

        } catch (SQLException ex) {
            System.out.println("Update failed: " + ex.getMessage());
            return false;
        }
    }

    public boolean updateSalary(int id, double salary) {
        String sql = "UPDATE employee SET salary=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            if (ps.executeUpdate() > 0) {
                return true;
            }

            System.out.println("Employee not found.");
            return false;

        } catch (SQLException ex) {
            System.out.println("Salary update failed: " + ex.getMessage());
            return false;
        }
    }

    public boolean deleteEmployee(int id) {
        String sql = "DELETE FROM employee WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            if (ps.executeUpdate() > 0) {
                return true;
            }

            System.out.println("Employee not found.");
            return false;

        } catch (SQLException ex) {
            System.out.println("Delete failed: " + ex.getMessage());
            return false;
        }
    }

    public void displayByDepartment(String department) {
        String sql = "SELECT * FROM employee WHERE department=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, department);

            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;

                while (rs.next()) {
                    display(rs);
                    found = true;
                }

                if (!found) {
                    System.out.println("No employees found in this department.");
                }
            }

        } catch (SQLException ex) {
            System.out.println("Department search failed: " + ex.getMessage());
        }
    }

    public void displayHighestPaidEmployee() {
        String sql = "SELECT * FROM employee ORDER BY salary DESC LIMIT 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                display(rs);
            } else {
                System.out.println("No employees available.");
            }

        } catch (SQLException ex) {
            System.out.println("Operation failed: " + ex.getMessage());
        }
    }

    public void displayAverageSalary() {
        String sql = "SELECT AVG(salary) AS average_salary FROM employee";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            rs.next();
            System.out.printf("Average salary: %.2f%n",
                              rs.getDouble("average_salary"));

        } catch (SQLException ex) {
            System.out.println("Operation failed: " + ex.getMessage());
        }
    }

    private void display(ResultSet rs) throws SQLException {
        System.out.printf(
            "ID: %d | Name: %s | Email: %s | Department: %s | Salary: %.2f%n",
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("department"),
            rs.getDouble("salary")
        );
    }
}
