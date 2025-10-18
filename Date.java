public class Date {
  private int dateNumber;
  private double pricePerNight;
  private boolean isAvailable;
  private double environmentalModifier;

  public Date (int dateNumber, double basePrice) {
    this.dateNumber = dateNumber;
    this.pricePerNight = basePrice;
    //pricepernight = basePrice? ask christiney
  }

  public int getDateNumber() {
    return dateNumber;
  }

  public double getPricePerNight() {
    return pricePerNight;
  }

  public boolean isAvailable() {
    //add
  }

  public void setAvailable(boolean available) {
    //add
  }

  public void setEnvironmentalModifier(double modifier) {
    //add
  }

  public double calculateActualPrice() {
    //add
  }
}