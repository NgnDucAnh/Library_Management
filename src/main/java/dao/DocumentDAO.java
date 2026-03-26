package dao;

import model.Document;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DocumentDAO extends DAO {

    public DocumentDAO() {
        super();
    }

  
    public List<Document> searchDocumentByName(String keyword) {
        List<Document> list = new ArrayList<>();
        String sql = "SELECT * FROM tblDocument WHERE name LIKE ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Document doc = new Document();
                doc.setId(rs.getString("id"));
                doc.setAuthor(rs.getString("author"));
                doc.setName(rs.getString("name"));
                doc.setType(rs.getString("type"));
                doc.setPublisher(rs.getString("publisher"));
                doc.setPublishdate(rs.getDate("publishdate").toLocalDate());
                list.add(doc);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Document getDocument(String idDocument) {
        Document doc = null;
        String sql = "SELECT * FROM tblDocument WHERE id = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, idDocument);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                doc = new Document();
                doc.setId(rs.getString("id"));
                doc.setAuthor(rs.getString("author"));
                doc.setName(rs.getString("name"));
                doc.setType(rs.getString("type"));
                doc.setPublisher(rs.getString("publisher"));
                doc.setPublishdate(rs.getDate("publishdate").toLocalDate());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return doc;
    }
}