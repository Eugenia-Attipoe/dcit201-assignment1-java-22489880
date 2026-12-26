public class PayrollTest {
  public static void main(String[] args) {
    Employee[] staff = {
      new Employee("Akua Sarpong", "S001", 4500),
      new HourlyEmployee("Kwame Asante", "S002", 25, 170),
      new CommissionEmployee("Efua Quaye", "S003", 2000, 30000, 0.05),
      new Intern("Yaw Darko", "S004")
    };

    for (Employee e : staff) {
      System.out.println(e);
    }

    System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
    System.out.printf("Default bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
    System.out.printf("15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

    for (Employee e : staff) {
      System.out.println(Payroll.describe(e));
    }
  }
}