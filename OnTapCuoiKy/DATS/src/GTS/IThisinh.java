package GTS;
import java.sql.*;

public interface IThisinh {
    public void getCon();
    public ResultSet getTS();
    public boolean insertTS(String soBD, String hoTen, String gioiTinh, String nganhH, Double tongDiem);
}
