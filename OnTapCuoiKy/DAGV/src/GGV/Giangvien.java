package GGV;

public class Giangvien extends Person {
    private String Donvi;
    private int SoCT;

    public String getDonvi() {
        return Donvi;
    }

    public void setDonvi(String Donvi) {
        this.Donvi = Donvi;
    }

    public int getSoCT() {
        return SoCT;
    }

    public void setSoCT(int SoCT) {
        this.SoCT = SoCT;
    }
    
    //Contructor ngầm định:
    public Giangvien() {
    }

   //Constructor tường minh:
    public Giangvien(String MaDD, String Hoten, String GT, String Donvi, int SoCT) {
        super(MaDD, Hoten, GT);
        this.Donvi = Donvi;
        this.SoCT = SoCT;
    }
    
    //Định nghĩa hàm ảo ở lớp cha:
    @Override
    public String Xetthuong(){
        return (SoCT > 10) ? "Khen thuong" : "";
    }
    
}
