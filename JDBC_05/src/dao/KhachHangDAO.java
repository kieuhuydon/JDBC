package dao;

import database.JDBCutil;
import model.KhachHang;
import model.Sach;

import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class KhachHangDAO implements DAOInterface<KhachHang> {
     public static KhachHangDAO getInstance(){
        return new KhachHangDAO();
    }
    @Override
    public int insert(KhachHang khachHang) {
        int ketqua = 0;
        try {
            // Bước 1: tạo connection
            Connection con = JDBCutil.getConnection();
            // Bước 2: tạo ra đói tượng statement
            Statement st = con.createStatement();
            //Bước 3: thực thi câu lệnh


            String sql = " Insert into khachhang (id, hoVaTen, ngaySinh, diaChi)" +
                    " Values ('" +khachHang.getId()+ "', '"+khachHang.getHoVaTen()+"', "+khachHang.getNgaySinh()+", "+khachHang.getDiaChi()+")";

            ketqua = st.executeUpdate(sql);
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
    public int update(KhachHang khachHang) {
        return 0;
    }

    @Override
    public int delete(KhachHang khachHang) {
        return 0;
    }

    @Override
    public ArrayList<KhachHang> selectAll() {
        ArrayList<KhachHang> list = new ArrayList<KhachHang>();
        try {
            // Bước 1: tạo connection
            Connection con = JDBCutil.getConnection();
            // Bước 2: tạo ra đói tượng statement
            Statement st = con.createStatement();
            //Bước 3: thực thi câu lệnh


            String sql1 = "Select * from khachhang";
            System.out.println("Bạn đã thực thi: " + sql1);

            ResultSet rs = st.executeQuery(sql1);
            // Bước 4:
            System.out.println("Bạn đã thực thi: " + sql1);
            while(rs.next()){
                int  id = rs.getInt("id");
                String hoVaTen = rs.getString("hoVaTen");
                Date ngaySinh = rs.getDate("ngaySinh");
                String diaChi = rs.getString("diaChi");

                KhachHang khachHang  = new KhachHang(id, hoVaTen, ngaySinh , diaChi);

                list.add(khachHang);

            }


            // Bước 5
            JDBCutil.closeConnection(con);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public KhachHang selectById(KhachHang khachHang) {
        return null;
    }

    @Override
    public ArrayList<KhachHang> selectByCondition(String condition) {
        return null;
    }
}
