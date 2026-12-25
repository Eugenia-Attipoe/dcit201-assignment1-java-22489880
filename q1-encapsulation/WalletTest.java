public class WalletTest {
  public static void main(String[] args) {
    MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
    MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");

    System.out.println("Valid deposit: " + ama.deposit(8000));
    System.out.println("Invalid deposit: " + ama.deposit(-50));
    System.out.println("Wrong PIN: " + ama.withdraw(100, "0000"));
    System.out.println("Withdraw 1000: " + ama.withdraw(1000, "1234"));
    System.out.println("Transfer 500: " + ama.transfer(kofi, 500, "1234"));
    System.out.println("Over balance: " + ama.withdraw(10000, "1234"));
    System.out.println("Over daily limit: " + ama.withdraw(4000, "1234"));
    System.out.println("Change PIN: " + ama.changePin("1234", "5678"));

    try {
      new MoMoWallet("Yaw Owusu", "12345", "1111");
    } catch (IllegalArgumentException e) {
      System.out.println("Caught: " + e.getMessage());
    }

    System.out.println(ama);
    System.out.println(kofi);
  }
}
