package MVC.Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentModel {
    public Connection universalConnect() throws Exception {
        String url = "jdbc:postgresql://localhost:5432/sms";
        String name = "postgres";
        String pass = "root";

        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(url, name, pass);
    }


    public void insertStudent(Student std) {
        try {
            String query = "INSERT INTO students(id,name,email,gender,department,courses,address)VALUES(?,?,?,?,?,?,?)";
            Connection conn = universalConnect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, std.getId());
            ps.setString(2, std.getName());
            ps.setString(3, std.getEmail());
            ps.setString(4, std.getGender());
            ps.setString(5, std.getDepartment());
            ps.setString(6, std.getCourses());
            ps.setString(7, std.getAddress());

            ps.execute();
            System.out.println("DATA INSERTED SUCCESSFULLY");
            System.out.println("✅ Connected to PostgreSQL successfully!");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}