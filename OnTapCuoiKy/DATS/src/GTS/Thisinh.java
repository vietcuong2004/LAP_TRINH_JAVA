package GTS;

public class Thisinh {
    private String SoBD;
    private String Hoten;
    private String GT;
    private String NganhH;
    private Double TongD;

    //Constructor:   
    public Thisinh() {
    }

    public Thisinh(String SoBD, String Hoten, String GT, String NganhH, Double TongD) {
        this.SoBD = SoBD;
        this.Hoten = Hoten;
        this.GT = GT;
        this.NganhH = NganhH;
        this.TongD = TongD;
    }
    
    //Getter/setter:
    public String getSoBD() {
        return SoBD;
    }

    public void setSoBD(String SoBD) {
        this.SoBD = SoBD;
    }

    public String getHoten() {
        return Hoten;
    }

    public void setHoten(String Hoten) {
        this.Hoten = Hoten;
    }

    public String getGT() {
        return GT;
    }

    public void setGT(String GT) {
        this.GT = GT;
    }

    public String getNganhH() {
        return NganhH;
    }

    public void setNganhH(String NganhH) {
        this.NganhH = NganhH;
    }

    public Double getTongD() {
        return TongD;
    }

    public void setTongD(Double TongD) {
        this.TongD = TongD;
    }
    
    public String Hocbong(){
        if(TongD>=29) return "HB";
        return "";
    }
}
