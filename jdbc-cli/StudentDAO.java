import java.sql.*;

public class StudentDAO {

    // 🔍 Check if student exists
    public boolean studentExists(int id) {
        try (Connection conn = DBConnection.getConnection()) {

            String sql = "SELECT * FROM students WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            System.out.println("Error checking student: " + e.getMessage());
        }
        return false;
    }

    // ➕ Add Student
    public void addStudent(Student s) {

        if (studentExists(s.id)) {
            System.out.println(" Student with this ID already exists!");
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {

            String sql = "INSERT INTO students VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, s.id);
            ps.setString(2, s.name);
            ps.setString(3, s.rollno);
            ps.setLong(4, s.phone);
            ps.setString(5, s.email);
            ps.setString(6, s.branch);

            ps.executeUpdate();
            System.out.println(" Student Added");

        } catch (Exception e) {
            System.out.println(" Error adding student: " + e.getMessage());
        }
    }

    // 📋 View Students
    public void viewStudents() {
        try (Connection conn = DBConnection.getConnection()) {

            String sql = "SELECT * FROM students";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n------------------------------------------------------------");
            System.out.printf("%-5s %-20s %-15s %-12s %-20s %-10s\n",
                    "ID", "Name", "RollNo", "Phone", "Email", "Branch");
            System.out.println("------------------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-5d %-20s %-15s %-12d %-20s %-10s\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("rollno"),
                        rs.getLong("phone"),
                        rs.getString("email"),
                        rs.getString("branch"));
            }

            System.out.println("------------------------------------------------------------");

        } catch (Exception e) {
            System.out.println(" Error fetching students: " + e.getMessage());
        }
    }

    // ✏️ Update Student
    public void updateStudent(int id, String newName) {

        if (!studentExists(id)) {
            System.out.println(" Student not found!");
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {

            String sql = "UPDATE students SET name=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, newName);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println(" Updated");

        } catch (Exception e) {
            System.out.println(" Error updating: " + e.getMessage());
        }
    }

    // ❌ Delete Student
    public void deleteStudent(int id) {

        if (!studentExists(id)) {
            System.out.println(" Student not found!");
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {

            String sql = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Deleted");

        } catch (Exception e) {
            System.out.println(" Error deleting: " + e.getMessage());
        }
    }

    // 🔍 Search Student
    public void searchStudent(int id) {
        try (Connection conn = DBConnection.getConnection()) {

            String sql = "SELECT * FROM students WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\n--- Student Found ---");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Roll No: " + rs.getString("rollno"));
                System.out.println("Phone: " + rs.getLong("phone"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Branch: " + rs.getString("branch"));
            } else {
                System.out.println(" Student not found");
            }

        } catch (Exception e) {
            System.out.println("Error searching: " + e.getMessage());
        }
    }
}