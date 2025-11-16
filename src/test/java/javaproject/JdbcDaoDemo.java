package javaproject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement; 

public class JdbcDaoDemo {

    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        Student s1 = dao.getStudent(12);
        if (s1 != null) {
            System.out.println("Student Name: " + s1.sname);
        } else {
            System.out.println("Student not found!");
        }
    }
}

class StudentDAO {
    public Student getStudent(int rollno) {
        Student s = null;

        String url = "jdbc:mysql://localhost:3306/navin"; // include port & db name
        String username = "root";
        String password = "root";

        String query = "SELECT sname FROM student WHERE rollno = " + rollno;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection con = DriverManager.getConnection(url, username, password);
                 Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(query)) {

                if (rs.next()) {
                    s = new Student();
                    s.rollno = rollno;
                    s.sname = rs.getString("sname");
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        return s;
    }
}

class Student {
    int rollno;
    String sname;
}
