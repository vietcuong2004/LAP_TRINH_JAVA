package GGV;

public class Giangvien extends Person{
    //Thuộc tính:
    private String DonVi;
    private int SoCT;
    
    //Setter và Getter:

    public String getDonVi() {
        return DonVi;
    }

    public void setDonVi(String DonVi) {
        this.DonVi = DonVi;
    }

    public int getSoCT() {
        return SoCT;
    }

    public void setSoCT(int SoCT) {
        this.SoCT = SoCT;
    }
    
    //Constructor:
    public Giangvien() {
    }

    public Giangvien(String dv, int soCT, String maDD, String hoTen, String GT) {
        super(maDD, hoTen, GT);
        this.DonVi = dv;
        this.SoCT = soCT;
    }
    
    
    //Định nghĩa hàm ảo trong lớp con:
    @Override
    public String Xetthuong(){
        if (SoCT>10) return "Khen thuong";
        return "Khong khen thuong";
    }
}
