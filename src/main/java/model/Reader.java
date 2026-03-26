package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import model.LoanSlip;

public class Reader {

    private String id;
    private String name;
    private LocalDate birthDate;
    private String gender;
    private String phone;  
    private String email;  
    private ReaderCard readerCard;

    private List<LoanSlip> loanSlips;

    public Reader() {
        super();
        this.loanSlips = new ArrayList<>();

    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public ReaderCard getReaderCard() { return readerCard; }
    public void setReaderCard(ReaderCard readerCard) { this.readerCard = readerCard; }

    public List<LoanSlip> getLoanSlips() {
        return loanSlips;

    }
    public void setLoanSlips(List<LoanSlip> loanSlips) {
        this.loanSlips = loanSlips;
    }

}