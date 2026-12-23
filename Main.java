package ss14_btvn1;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

public class Main {
    // Phuong thuc them nhieu sinh vien
    public static void addStudents(List<Student> students) {
        Connection conn = null;
        try {
            // Mo ket noi Database
            conn = Database.openConnection();

            // Tat che do tu dong Commit
            conn.setAutoCommit(false);

            // Goi Stored Procedure
            String sql = "{CALL add_students(?, ?)}";

            try (CallableStatement cs = conn.prepareCall(sql)) {
                // Duyet danh sach sinh vien
                for (Student student : students) {

                    // Truyen tham so vao Stored Procedure
                    cs.setString(1, student.getName());
                    cs.setInt(2, student.getAge());

                    // Thuc thi Stored Procedure
                    cs.execute();
                }
            }

            // Xac nhan Transaction
            conn.commit();
            System.out.println("Them sinh vien thanh cong!");
        } catch (SQLException e) {

            // Neu co loi thi hoan tac Transaction
            if (conn != null) {
                try {
                    conn.rollback();
                    System.out.println("Da rollback Transaction!");
                } catch (SQLException rollbackError) {
                    System.err.println("Loi rollback: "
                            + rollbackError.getMessage());
                }
            }
            System.err.println("Them sinh vien that bai: "
                    + e.getMessage());
        } finally {

            // Dong ket noi
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Loi dong ket noi: "
                            + e.getMessage());
                }
            }
        }
    }

    // Main
    public static void main(String[] args) {

        // Tao danh sach sinh vien
        List<Student> students = Arrays.asList(
                new Student("Nguyen Van A", 20),
                new Student("Tran Thi B", 22),
                new Student("Le Van C", 19)
        );

        // Goi phuong thuc them sinh vien
        addStudents(students);
    }
}