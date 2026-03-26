package model;

public class LoanSlipDetail {
    private String id; 
    private String tblLoanSlipId;
    private String tblDocumentCopyid;
    private LoanSlip loanSlip;
    private DocumentCopy dc;
    

    public LoanSlipDetail() {
    }


    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public LoanSlip getLoanSlip() { return loanSlip; }
    public void setLoanSlip(LoanSlip loanSlip) { this.loanSlip = loanSlip; }

    public DocumentCopy getDc() { return dc; }
    public void setDc(DocumentCopy dc) { this.dc = dc; }
    
    public String getTblLoanSlipId() { return tblLoanSlipId; }
    public void setTblLoanSlipId(String tblLoanSlipId) { this.tblLoanSlipId = tblLoanSlipId; }
    public String getTblDocumentCopyid() { return tblDocumentCopyid; }
    public void setTblDocumentCopyid(String tblDocumentCopyid) { this.tblDocumentCopyid = tblDocumentCopyid; }
}
