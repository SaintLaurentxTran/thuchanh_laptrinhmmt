package thuchanh1;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBAccess {

    private Connection con;
    private Statement stmt;

    // Hàm khởi tạo kết nối
    public DBAccess() {
        try {
            MyConnection mycon = new MyConnection();
            con = mycon.getConnection();

            if (con != null) {
                stmt = con.createStatement();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Hàm thực hiện câu lệnh INSERT, UPDATE, DELETE
    public int Update(String str) {
        try {
            int i = stmt.executeUpdate(str);
            return i;

        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    // Hàm thực hiện câu lệnh SELECT
    public ResultSet Query(String str) {
        try {
            ResultSet rs = stmt.executeQuery(str);
            return rs;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

