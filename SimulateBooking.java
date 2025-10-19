import java.util.Scanner;

public class SimulateBooking {
  private String guestName;
  //private Property property;
  private int checkInDate;
  private int checkOutDate;
  private double totalPrice;
  private double priceBreakdown[];

  public SimulateBooking (String guestName, Property property, int checkInDate, int checkOutDate) {
    this.guestName = guestName;
    //Property property = new Property();
    this.checkInDate = checkInDate;
    this.checkOutDate = checkOutDate;
  }

  public String getGuestName() {
      return guestName;
  }

  //public Property property() {
    //return property
  //}

  public int getCheckInDate() {
      return checkInDate;
  }

  public int getCheckOutDate() {
      return checkOutDate;
  }

  public double getTotalPrice() {
      return totalPrice;
  }

  public double[] getPriceBreakdown() {
    return priceBreakdown;
  }
  
  public void calculateTotalPrice() {
    totalPrice = (checkInDate - checkOutDate) //* pricePerNight?;
  }

  public boolean validateDates() {
    if (checkOutDate - checkInDate > 0) {
        return true;
    }
    else {
        return false;
    }
  }

  public int getDuration() {
    return checkOutDate - checkInDate;
  }
}