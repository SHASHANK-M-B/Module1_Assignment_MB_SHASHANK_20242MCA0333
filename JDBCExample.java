import java.sql.*;

public class JDBCExample {
  public static void main(String[] args) {
    try (Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/testdb", "root", "root")) {

      // INSERT
      PreparedStatement ps = con.prepareStatement("insert into student values(?,?,?)");
      ps.setInt(1, 1);
      ps.setString(2, "Alice");
      ps.setInt(3, 85);
      ps.executeUpdate();
      System.out.println("Inserted!");

      // UPDATE
      ps = con.prepareStatement("update student set marks=? where name=?");
      ps.setInt(1, 95);
      ps.setString(2, "Alice");
      ps.executeUpdate();
      System.out.println("Updated!");

      // DELETE
      ps = con.prepareStatement("delete from student where name=?");
      ps.setString(1, "Alice");
      ps.executeUpdate();
      System.out.println("Deleted!");

    } catch (SQLException e) {
      e.printStackTrace();
    }
  }
}
