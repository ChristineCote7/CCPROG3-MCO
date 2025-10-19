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
        //add (if dateNumber is in availableDates[]?)
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    public void setEnvironmentalModifier(double modifier) {
        this.environmentalModifier = modifier;
    }

    public double calculateActualPrice() {
        //add (dateNumber + pricePerNight? i think we should use checkindate and checkoutdate but its in reservations pa though...)

    }
}