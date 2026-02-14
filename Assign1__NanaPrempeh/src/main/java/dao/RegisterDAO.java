package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Registration;

public class RegisterDAO {

	private static final String URL = "jdbc:mysql://localhost:3306/app_security";
    private static final String USER = "nanaprempeh_cpan368";
    private static final String PASS = "class123";  

    private Connection getConnection() throws SQLException {
    	try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Driver not found. Check WEB-INF/lib.", e);
        }
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public boolean insertRegistration(Registration r) {
    	String sql = "INSERT INTO registration (username, password, mobile, email) VALUES (?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

        	ps.setString(1, r.getUserName());
        	ps.setString(2, r.getPassword());
        	ps.setString(3, r.getMobileNumber());
        	ps.setString(4, r.getEmailId());


            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<String> getAllUsers() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT fullname FROM student2";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(rs.getString("fullname"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
