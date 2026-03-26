package model;

public class LibraryStaff extends LibraryMember {
    private String position;
    private int exp;
    private String password;

    public LibraryStaff() {
        super(); 
    }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public int getExp() { return exp; }
    public void setExp(int exp) { this.exp = exp; }
    
    public String getPassWord() { return password; }
    public void setPassWord(String password) { this.password = password; }
    
}