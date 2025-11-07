package GBook;
import java.sql.*;

public interface IBook {
    public void getCon();
    public ResultSet getbyID(String BookID);
    public boolean updateBook(String BookID, String Title, String Author, String Genre, double Price);
}
