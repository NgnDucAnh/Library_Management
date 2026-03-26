package dao;

import model.LibraryStaff;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LibraryStaffDAO extends DAO {

    public LibraryStaffDAO() {
        super();
    }

    public LibraryStaff checkLogin(String staffId, String password) {
        LibraryStaff staff = null;
        String sql = "SELECT s.*, m.name, m.email "
                   + "FROM tblLibraryStaff s "
                   + "JOIN tblLibraryMember m ON s.tblLibraryMemberId = m.id "
                   + "WHERE s.tblLibraryMemberId = ? AND s.password = ?";

        try (PreparedStatement ps = DAO.con.prepareStatement(sql)) {
            
            ps.setString(1, staffId);
            ps.setString(2, password);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    staff = new LibraryStaff();
                    staff.setId(rs.getString("tblLibraryMemberId"));
                    staff.setPosition(rs.getString("position"));
                    staff.setExp(rs.getInt("exp"));
                    staff.setName(rs.getString("name")); 
                    staff.setEmail(rs.getString("email"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return staff;
    }
}