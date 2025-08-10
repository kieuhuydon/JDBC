package model;

public class Sach {
    private String id;
    private String tenSach;
    private float giaBan;

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        this.namXuatBan = namXuatBan;
    }

    private int namXuatBan;

    public Sach(){

    }

    public Sach(String  id, String tenSach, float giaBan, int namXuatBan){
        this.id = id;
        this.tenSach = tenSach;
        this.giaBan = giaBan;
        this.namXuatBan = namXuatBan;
    }

    public String getId(){
        return id;
    }

    public void setId(String id){
        this.id = id;
    }

    public float getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(float giaBan) {
        this.giaBan = giaBan;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public String toString(){
        return "Sach [id=" + id +", tenSach=" + tenSach +", giaBan="+ ", namXuatBan="+namXuatBan;
    }
}
