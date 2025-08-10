import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class test {
    public static void main (String[] args){
        try {
            // Bước 1: tạo kết nối
            Connection connection = JDBCUtil.getConnection();

            // Bước 2: tạo đối tượng statement
            Statement st = connection.createStatement();

            String sql = " insert into persons (person_id, last_name, first_name, gender, dob, income )"
                    + "values (3, 'Tran', 'Thi' , 'M', '2000-09-10', 10000000)";
            // Bước 3: thực thi câu lệnh sql
            int check = st.executeUpdate(sql );

            // Bước 4: xử lý kết quả
            System.out.println("Số dòng thay đổi: " + check);
            if( check > 0) {
                System.out.println("In dữ liệu thành công!");
            }else{
                System.out.println("In dữ liệu không thành công!");
            }

            // Bước 5: ngắt kết nối
            JDBCUtil.closeConnection(connection );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}