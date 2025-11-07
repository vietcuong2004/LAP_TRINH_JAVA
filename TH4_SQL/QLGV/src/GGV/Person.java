package GGV;

public abstract class Person {
    private String MaDD;
    private String hoTen;
    private String GioiTinh;

    public String getMaDD() {
        return MaDD;
    }

    public void setMaDD(String MaDD) {
        this.MaDD = MaDD;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getGioiTinh() {
        return GioiTinh;
    }

    public void setGioiTinh(String GioiTinh) {
        this.GioiTinh = GioiTinh;
    }
    
    //Constructor:
    public Person() {
    }

    public Person(String MaDD, String hoTen, String GioiTinh) {
        this.MaDD = MaDD;
        this.hoTen = hoTen;
        this.GioiTinh = GioiTinh;
    }
    
    //Phương thức ảo: Không được định nghĩa ở lớp cha, phải sang lớp con Giangvien để định nghĩa
    public abstract String Xetthuong();
}
