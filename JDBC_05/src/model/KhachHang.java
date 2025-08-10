package model;

import java.util.Date;

public class KhachHang {
    public int getId() {
        return id;
    }

    public String getHoVaTen() {
        return hoVaTen;
    }

    public Date getNgaySinh() {
        return ngaySinh;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public void setNgaySinh(Date ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public void setHoVaTen(String hoVaTen) {
        this.hoVaTen = hoVaTen;
    }

    public void setId(int id) {
        this.id = id;
    }

    private int id;
    private String hoVaTen;
    private Date ngaySinh;
    private String diaChi;

    public KhachHang(){

    }
    public KhachHang(int id, String hoVaTen, Date ngaySinh, String diaChi){
        this.id = id;
        this.hoVaTen = hoVaTen;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
}

    @Override
    public String toString() {
        return "KhachHang{" +
                "id=" + id +", hoVaTen='" + hoVaTen + ", ngaySinh=" + ngaySinh + ", diaChi='" + diaChi + '}';
    }
}
