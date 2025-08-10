package dao;

import database.JDBCutil;
import model.Sach;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;


public class UserDAO implements DAOInterface <User>{
    public static UserDAO getInstance(){
        return new UserDAO();
    }
    @Override
    public int  insert(User user) {
        int ketqua = 0;
        try {
            // Bước 1: tạo connection
            Connection con = JDBCutil.getConnection();
            // Bước 2: tạo ra đói tượng statement

            String sql = " Insert into user (username, password, hovaten )" +
                    " Values ( ?, ?,?)";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, user.getUsername());
            pst.setString(2, user.getPassword());
            pst.setString(3, user.getHoVaTen());
            //Bước 3: thực thi câu lệnh



            ketqua = pst.executeUpdate(sql);
            // Bước 4:
            System.out.println("Bạn đã thực thi: " + sql);
            System.out.println("có " + ketqua + " dòng bị they đối");

            // Bước 5
            JDBCutil.closeConnection(con);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return ketqua;
    }

    @Override
    public int update(User user) {
        int ketqua = 0;
        try {
            // Bước 1: tạo connection
            Connection con = JDBCutil.getConnection();
            // Bước 2: tạo ra đói tượng statement
            Statement st = con.createStatement();
            //Bước 3: thực thi câu lệnh


            String sql1 = "update user"+
                           " Set" +
                    " username='"+user.getUsername()+"' " +
                    ", password = "+user.getPassword() +
                    ", hovaten= "+ user.getHoVaTen()+
                    " Where username = '"+ user.getUsername()+"'";
            System.out.println("Bạn đã thực thi: " + sql1);

            ketqua = st.executeUpdate(sql1);
            // Bước 4:
            System.out.println("Bạn đã thực thi: " + sql1);
            System.out.println("có " + ketqua + " dòng bị they đối");

            // Bước 5
            JDBCutil.closeConnection(con);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return ketqua;
    }

    @Override
    public int delete(User user){
        int ketqua = 0;
        try {
        // Bước 1: tạo connection
        Connection con = JDBCutil.getConnection();
        // Bước 2: tạo ra đói tượng statement
        Statement st = con.createStatement();
        //Bước 3: thực thi câu lệnh


        String sql1 = "Delete from user "+
                    " Where username  = '"+ user.getUsername()+"'";
        System.out.println("Bạn đã thực thi: " + sql1);

        ketqua = st.executeUpdate(sql1);
        // Bước 4:
        System.out.println("Bạn đã thực thi: " + sql1);
        System.out.println("có " + ketqua + " dòng bị they đối");

        // Bước 5
        JDBCutil.closeConnection(con);

    } catch (Exception e) {
        throw new RuntimeException(e);
    }
        return ketqua;
    }

    @Override
    public ArrayList<User> selectAll() {return null ;

    }

    @Override
    public User selectById(User user) {
        User ketqua = null;

        try {
            // Bước 1: tạo connection
            Connection con = JDBCutil.getConnection();
            // Bước 2: tạo ra đói tượng statement
            String sql1 = "Select * from user where username =?";

            PreparedStatement pst = con.prepareStatement(sql1);
            pst.setString(1, user.getUsername());

            //Bước 3: thực thi câu lệnh

            System.out.println("Bạn đã thực thi: " + sql1);
            ResultSet rs = pst.executeQuery();
            // Bước 4:
            System.out.println("Bạn đã thực thi: " + sql1);
            while(rs.next()){
                String username = rs.getString("username");
                String password  = rs.getString("password");
                String hoVaTen  = rs.getString("hovaten");


            ketqua = new User (username,  password, hoVaTen);



            }


            // Bước 5
            JDBCutil.closeConnection(con);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return ketqua;
    }

    @Override
    public ArrayList<User> selectByCondition(String condition) {
        return null;
    }

}
