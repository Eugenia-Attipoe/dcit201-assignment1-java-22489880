// Attipoe Eugenia Dede, 22489880, Q1

public class MoMoWallet {
  private String ownerName ;
  private final String phoneNumber ;
  private String pin ;
  private double balance ;
  private double withdrawnToday ;
  private int transactionCount ;
  public static final double DAILY_LIMIT =5000.0;
public MoMoWallet(String ownerName, String phoneNumber, String pin){
  if (!phoneNumber.matches("0\\d{9}")) {
    throw new IllegalArgumentException("phone number must be 10 digits and starts with 0");
}
if (!pin.matches("\\d{4}")) {
  throw new IllegalArgumentException("pin must be 4 digits  ");
}
this.ownerName=ownerName;
this.phoneNumber=phoneNumber;
this.pin=pin;
}
public boolean deposit(double amount) {
if (amount <= 0) {
    return false;
}
balance+=amount;
transactionCount++;
return true;
}
}
