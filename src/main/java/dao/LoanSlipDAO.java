package dao;

import model.LoanSlip;
import model.DocumentCopy;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.sql.Date;
import java.util.List;

public class LoanSlipDAO extends DAO {

    public LoanSlipDAO() {
        super(); 
    }

    public boolean saveLoanSlip(LoanSlip slip, List<DocumentCopy> cart) {
        String sqlSlip = "INSERT INTO tblLoanSlip(id, borrowdate, duedate, tblReaderId) VALUES(?,?,?,?)";
        String sqlDetail = "INSERT INTO tblLoanSlipDetail(id, tblLoanSlipId, tblDocumentCopyid) VALUES(?,?,?)";
        String sqlUpdateCopy = "UPDATE tblDocumentCopy SET status = 0 WHERE id = ?";
        
        boolean success = false;
        Connection conn = DAO.con; 

        try {
            conn.setAutoCommit(false); 
            
            try (PreparedStatement psSlip = conn.prepareStatement(sqlSlip)) {
                psSlip.setString(1, slip.getId());
                psSlip.setTimestamp(2, Timestamp.valueOf(slip.getBorrowDate())); 
                psSlip.setDate(3, Date.valueOf(slip.getDueDate()));
                psSlip.setString(4, slip.getTblReaderId()); 
                psSlip.executeUpdate();
            }
            
            try (PreparedStatement psDetail = conn.prepareStatement(sqlDetail);
                 PreparedStatement psUpdate = conn.prepareStatement(sqlUpdateCopy)) {
                
                int i = 0;
                for (DocumentCopy copy : cart) {
                    String detailId = slip.getId() + "_D" + (++i); 
   
                    psDetail.setString(1, detailId);
                    psDetail.setString(2, slip.getId()); 
                    psDetail.setString(3, copy.getId()); 
                    psDetail.addBatch(); 

                    psUpdate.setString(1, copy.getId());
                    psUpdate.addBatch(); 
                }
                
                psDetail.executeBatch();
                psUpdate.executeBatch();
            }
            
            conn.commit(); 
            success = true;
            System.out.println("Transaction commited successfully!");

        } catch (Exception e) {
            e.printStackTrace();
            try {
                System.err.println("Transaction is being rolled back!");
                conn.rollback(); 
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        
        return success;
    }
}