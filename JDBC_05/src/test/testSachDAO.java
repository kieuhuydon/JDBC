package test;

import dao.SachDAO;
import database.JDBCutil;
import model.Sach;

import java.sql.Connection;

public class testSachDAO{
    public static void main(String[] args){
        Sach sach2 = new Sach("LTC", "Lập trình C new", 100000, 2031);
        SachDAO.getInstance().delete(sach2);


    }

}