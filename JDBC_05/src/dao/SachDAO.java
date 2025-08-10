package dao;
import com.mysql.cj.xdevapi.Result;
import database.JDBCutil;
import model.Sach;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;




public class SachDAO implements DAOInterface <Sach>{
    public static SachDAO getInstance(){
        return new SachDAO(); 
    }
    @Override
    public int  insert(Sach sach) {
        int ketqua = 0;
        try {
            // Bước 1: tạo connection
            Connection con = JDBCutil.getConnection();
            // Bước 2: tạo ra đói tượng statement
            Statement st = con.createStatement();
            //Bước 3: thực thi câu lệnh


            String sql = " Insert into sach (id, tenSach, giaBan, namXuatBan)" +
                    " Values ('" +sach.getId()+ "', '"+sach.getTenSach()+"', "+sach.getGiaBan()+", "+sach.getNamXuatBan()+")";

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
    public int update(Sach sach) {
        int ketqua = 0;
        try {
            // Bước 1: tạo connection
            Connection con = JDBCutil.getConnection();
            // Bước 2: tạo ra đói tượng statement
            Statement st = con.createStatement();
            //Bước 3: thực thi câu lệnh


            String sql1 = "update sach"+
                           " Set" +
                    " tenSach='"+sach.getTenSach()+"' " +
                    ", giaBan= "+sach.getGiaBan() +
                    ", namXuatBan = "+ sach.getNamXuatBan()+
                    " Where id = '"+sach.getId()+"'";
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
    public int delete(Sach sach){
        int ketqua = 0;
        try {
        // Bước 1: tạo connection
        Connection con = JDBCutil.getConnection();
        // Bước 2: tạo ra đói tượng statement
        Statement st = con.createStatement();
        //Bước 3: thực thi câu lệnh


        String sql1 = "Delete from sach "+
                    " Where id = '"+ sach.getId()+"'";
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
    public ArrayList<Sach> selectAll() {
        ArrayList<Sach> list = new ArrayList<Sach>();
        try {
            // Bước 1: tạo connection
            Connection con = JDBCutil.getConnection();
            // Bước 2: tạo ra đói tượng statement
            Statement st = con.createStatement();
            //Bước 3: thực thi câu lệnh


            String sql1 = "Select * from sach";
            System.out.println("Bạn đã thực thi: " + sql1);

            ResultSet rs = st.executeQuery(sql1);
            // Bước 4:
            System.out.println("Bạn đã thực thi: " + sql1);
            while(rs.next()){
                String id = rs.getString("id");
                String tenSach = rs.getString("tenSach");
                float  giaBan = rs.getFloat("giaBan");
                int namXuatBan = rs.getInt("namXuatBan");

                Sach sach = new Sach(id, tenSach, giaBan, namXuatBan);

                list.add(sach);

            }


            // Bước 5
            JDBCutil.closeConnection(con);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;


    }

    @Override
    public Sach selectById(Sach sach) {
        Sach ketqua = null;

        try {
            // Bước 1: tạo connection
            Connection con = JDBCutil.getConnection();
            // Bước 2: tạo ra đói tượng statement
            Statement st = con.createStatement();
            //Bước 3: thực thi câu lệnh


            String sql1 = "Select * from sach where id='"+ sach.getId()+ "'";
            System.out.println("Bạn đã thực thi: " + sql1);

            ResultSet rs = st.executeQuery(sql1);
            // Bước 4:
            System.out.println("Bạn đã thực thi: " + sql1);
            while(rs.next()){
                String id = rs.getString("id");
                String tenSach = rs.getString("tenSach");
                float  giaBan = rs.getFloat("giaBan");
                int namXuatBan = rs.getInt("namXuatBan");

               ketqua = new Sach(id, tenSach, giaBan, namXuatBan);



            }


            // Bước 5
            JDBCutil.closeConnection(con);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return ketqua;
    }

    @Override
    public ArrayList<Sach> selectByCondition(String condition) {
        ArrayList<Sach> list = new ArrayList<Sach>();
        try {
            // Bước 1: tạo connection
            Connection con = JDBCutil.getConnection();
            // Bước 2: tạo ra đói tượng statement
            Statement st = con.createStatement();
            //Bước 3: thực thi câu lệnh


            String sql1 = "Select * from sach where " + condition ;
            System.out.println("Bạn đã thực thi: " + sql1);

            ResultSet rs = st.executeQuery(sql1);
            // Bước 4:
            System.out.println("Bạn đã thực thi: " + sql1);
            while(rs.next()){
                String id = rs.getString("id");
                String tenSach = rs.getString("tenSach");
                float  giaBan = rs.getFloat("giaBan");
                int namXuatBan = rs.getInt("namXuatBan");

                Sach sach = new Sach(id, tenSach, giaBan, namXuatBan);

                list.add(sach);

            }


            // Bước 5
            JDBCutil.closeConnection(con);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;

    }
}
