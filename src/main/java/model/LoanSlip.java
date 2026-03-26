package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class LoanSlip {
    private String id; 
    private LocalDateTime borrowDate;
    private LocalDate dueDate;
    private String tblReaderId;


    public LoanSlip() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public LocalDateTime getBorrowDate() { return borrowDate; } 
    public void setBorrowDate(LocalDateTime borrowDate) { this.borrowDate = borrowDate; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    
    public String getTblReaderId() { return tblReaderId; }
    public void setTblReaderId(String tblReaderId) { this.tblReaderId = tblReaderId; }
}