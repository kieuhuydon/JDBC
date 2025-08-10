import dao.KhachHangDAO;
import dao.SachDAO;
import dao.UserDAO;
import model.KhachHang;
import model.Sach;
import model.User;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        User u_find = new User ("KHD", "don194", "Kiều Huy Đôn ");
        User u_result = UserDAO.getInstance().selectById(u_find);
        System.out.println(u_result);


    }
}