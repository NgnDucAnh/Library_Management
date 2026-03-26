package dao;

import model.LoanSlip;
import model.Reader;
import model.ReaderCard;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.Date; // Cần import để xử lý ngày tháng từ SQL

public class ReaderDAO extends DAO {

    public ReaderDAO() {
        super();
    }

    public List<Reader> searchReader(String keyword) {
        List<Reader> list = new ArrayList<>();
        
        String sql = "SELECT r.*, rc.expiridate, "
                + "(SELECT COUNT(lsd.id) FROM tblloanslip ls JOIN tblloanslipdetail lsd ON ls.id = lsd.tblLoanSlipId WHERE ls.tblReaderId = r.id) AS loanCount "
                + "FROM tblreader r "
                + "LEFT JOIN tblreadercard rc ON r.id = rc.tblReaderId "
                + "WHERE r.id LIKE ? OR r.name LIKE ?";

        try (PreparedStatement ps = DAO.con.prepareStatement(sql)) {
            
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Reader reader = new Reader();
                    reader.setId(rs.getString("id"));
                    reader.setName(rs.getString("name"));
                    reader.setGender(rs.getString("gender"));
                    reader.setPhone(rs.getString("phone"));
                    reader.setEmail(rs.getString("email"));
                    Date birthDate = rs.getDate("birthdate");
                    if (birthDate != null) {
                        reader.setBirthDate(birthDate.toLocalDate());
                    }
                    ReaderCard card = new ReaderCard();
                    Date expiriDate = rs.getDate("expiridate");
                    if (expiriDate != null) {
                        card.setExpiryDate(expiriDate.toLocalDate());
                    }
                    reader.setReaderCard(card);
                    int count = rs.getInt("loanCount");
                    for (int i = 0; i < count; i++) {
                        reader.getLoanSlips().add(new LoanSlip());
                    }

                    list.add(reader);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    
    public Reader getReaderById(String id) {
        Reader reader = null;

        String sql = "SELECT r.*, rc.expiridate, "
                + "(SELECT COUNT(lsd.id) FROM tblloanslip ls JOIN tblloanslipdetail lsd ON ls.id = lsd.tblLoanSlipId WHERE ls.tblReaderId = r.id) AS loanCount "
                + "FROM tblreader r "
                + "LEFT JOIN tblreadercard rc ON r.id = rc.tblReaderId "
                + "WHERE r.id = ?";

        try (PreparedStatement ps = DAO.con.prepareStatement(sql)) {
            ps.setString(1, id);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    reader = new Reader();
                    reader.setId(rs.getString("id"));
                    reader.setName(rs.getString("name"));
                    reader.setGender(rs.getString("gender"));
                    reader.setPhone(rs.getString("phone"));
                    reader.setEmail(rs.getString("email"));
                    
                    Date birthDate = rs.getDate("birthdate");
                    if (birthDate != null) {
                        reader.setBirthDate(birthDate.toLocalDate());
                    }

                    ReaderCard card = new ReaderCard();
                    Date expiriDate = rs.getDate("expiridate");
                    if (expiriDate != null) {
                        card.setExpiryDate(expiriDate.toLocalDate());
                    }
                    reader.setReaderCard(card);

                    int count = rs.getInt("loanCount");
                    for (int i = 0; i < count; i++) {
                        reader.getLoanSlips().add(new LoanSlip());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return reader;
    }
}