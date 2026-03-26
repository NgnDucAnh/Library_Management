package dao;

import model.Document;
import model.DocumentCopy; // <-- Sử dụng model 'DocumentCopy'
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

public class DocumentCopyDAO extends DAO {
    
    public DocumentCopyDAO() {
        super();
    }

    public List<DocumentCopy> getDocumentCopy(String idDocument) {
        List<DocumentCopy> list = new ArrayList<>();
        String sql = "SELECT * FROM tblDocumentCopy WHERE tblDocumentid = ?";

        try (PreparedStatement ps = DAO.con.prepareStatement(sql)) {
            
            ps.setString(1, idDocument);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DocumentCopy copy = new DocumentCopy(); 
                    copy.setId(rs.getString("id"));
                    copy.setBarcode(rs.getInt("barcode"));
                    copy.setLocation(rs.getString("location"));
                    copy.setStatus(rs.getInt("status"));
                    copy.setTblDocumentid(rs.getString("tblDocumentid"));
                    list.add(copy);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public DocumentCopy getDocumentCopyById(String copyId) {
        DocumentCopy copy = null;
        String sql = "SELECT cp.*, d.name AS docName, d.author AS docAuthor "
                   + "FROM tblDocumentCopy cp "
                   + "JOIN tblDocument d ON cp.tblDocumentid = d.id "
                   + "WHERE cp.id = ? AND cp.status = 1";

        try (PreparedStatement ps = DAO.con.prepareStatement(sql)) {
            
            ps.setString(1, copyId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    copy = new DocumentCopy(); 
                    copy.setId(rs.getString("id"));
                    copy.setLocation(rs.getString("location"));
                    copy.setStatus(rs.getInt("status"));
                    copy.setTblDocumentid(rs.getString("tblDocumentid"));
                    
                    Document doc = new Document();
                    doc.setId(rs.getString("tblDocumentid"));
                    doc.setName(rs.getString("docName"));
    
                    copy.setDocument(doc);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return copy;
    }
    
    public int getAvailableCopyCount(String documentId) {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM tblDocumentCopy WHERE tblDocumentid = ? AND status = 1";

        try (PreparedStatement ps = DAO.con.prepareStatement(sql)) {
            ps.setString(1, documentId);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    count = rs.getInt(1);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }
}