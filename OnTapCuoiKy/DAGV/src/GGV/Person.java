package GGV;

public abstract class Person {
   private String MaDD;
   private String Hoten;
   private String GT;

    public String getMaDD() {
        return MaDD;
    }

    public void setMaDD(String MaDD) {
        this.MaDD = MaDD;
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

    //Constructor ngầm định
    public Person() {
    }

    //Constructor tường minh
    public Person(String MaDD, String Hoten, String GT) {
        this.MaDD = MaDD;
        this.Hoten = Hoten;
        this.GT = GT;
    }
   
    //Phương thức ảo
    public abstract String Xetthuong();
}
