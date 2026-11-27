package thuchanh1;

import java.sql.*;
import javax.swing.*;

public class MyConnection {

    public Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String URL = "jdbc:mysql://localhost:3006/quanlytaikhoan";
            String username = "root";
            String password = "";
            Connection con = DriverManager.getConnection(
                URL, username, password
            );
            return con;
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                null,
                ex.toString(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE
            );
            return null;
        }
    }
}

