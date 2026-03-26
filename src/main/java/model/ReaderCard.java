package model;
import java.time.LocalDate;

public class ReaderCard {

	private LocalDate startDate;
	private LocalDate expiryDate;



	public ReaderCard() {
	}
	
	public LocalDate getStartDate() { return startDate; }
	public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
	
	public LocalDate getExpiryDate() { return expiryDate; }
	public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }

}