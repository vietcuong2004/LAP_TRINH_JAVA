
package QLCB;


public class Canbo {
    private String SoTK;
    private String Hoten;
    private String GT;
    private String Diachi;
    private double Luong;

    public String getSoTK() {
        return SoTK;
    }

    public String getHoten() {
        return Hoten;
    }

    public String getGT() {
        return GT;
    }

    public String getDiachi() {
        return Diachi;
    }

    public double getLuong() {
        return Luong;
    }

    public void setSoTK(String SoTK) {
        this.SoTK = SoTK;
    }

    public void setHoten(String Hoten) {
        this.Hoten = Hoten;
    }

    public void setGT(String GT) {
        this.GT = GT;
    }

    public void setDiachi(String Diachi) {
        this.Diachi = Diachi;
    }

    public void setLuong(double Luong) {
        this.Luong = Luong;
    }

    public Canbo(String SoTK, String Hoten, String GT, String Diachi, double Luong) {
        this.SoTK = SoTK;
        this.Hoten = Hoten;
        this.GT = GT;
        this.Diachi = Diachi;
        this.Luong = Luong;
    }

    public Canbo() {
    }
    
}

