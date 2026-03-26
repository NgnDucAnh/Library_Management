package model;

public class DocumentCopy {
    private String id;
    private int barcode;
    private String location; 
    private int status; 
    private String tblDocumentid; 
    private Document document;

    
    public DocumentCopy() {}
    
   
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public int getBarcode() { return barcode; }
    public void setBarcode(int barcode) { this.barcode = barcode; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
    public String getTblDocumentid() { return tblDocumentid; }
    public void setTblDocumentid(String tblDocumentid) { this.tblDocumentid = tblDocumentid; }
    public Document getDocument() {
        return document;
    }
    public void setDocument(Document document) {
        this.document = document;
    }
}