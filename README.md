# dcit201-assignment1-java-22489880

Name: Eugenia Attipoe
Student ID: 22489880
Repository: https://github.com/Eugenia-Attipoe/dcit201-assignment1-java-22489880

## Question 1: Encapsulation

### How to run
```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
```
Valid deposit: true
Invalid deposit: false
Wrong PIN: false
Withdraw 1000: true
Transfer 500: true
Over balance: false
Over daily limit: false
Change PIN: true
Caught: phone number must be 10 digits and starts with 0
Ama Mensah (024****567): GHS 6500.00
Kofi Boateng (020****543): GHS 500.00
```

### Answers
There is no setBalance() because the balance should only change through deposit, withdraw and transfer, which check the rules. There is no getPin() because nothing outside the class needs to read the PIN. If balance were public, any code could change it without a PIN or daily limit check.

## Question 2: Inheritance

### How to run
```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: AS-9012-22 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GT-3456-24 | Capacity: 30 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
```

### Class hierarchy
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Compiler error
```
q2-inheritance\Taxi.java:23: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  public String getRegistrationNumber() {
                ^
  overridden method is final
1 error
```

The method is declared final in Vehicle, so Taxi can use it but cannot override it.

## Question 3: Polymorphism

### How to run
```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output
```
S001 | Akua Sarpong | Salaried | GHS 4500.00
S002 | Kwame Asante | Hourly | GHS 4375.00
S003 | Efua Quaye | Commission | GHS 3500.00
S004 | Yaw Darko | Intern | GHS 1200.00
Total payroll: GHS 13575.00
Default bonus: GHS 450.00
15% bonus: GHS 675.00
Akua Sarpong is on a fixed amount
Kwame Asante worked 170.0 hours
Efua Quaye sold GHS 30000.00
Yaw Darko is on a fixed amount
```

### Answers
Compile-time polymorphism: the two calculateBonus methods are overloaded, and the compiler chooses one based on the arguments.

Run-time polymorphism: the subclasses override getRole() and calculatePay(), and toString() and totalPayroll() call them.

Each employee prints the correct role even though the array type is Employee[] because Java chooses the method from the actual object while the program runs, not from the array type.

## Question 4: Abstraction

### How to run
```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output
```
SMS to 0241234567: Lectures start on Monday. (GHS 0.05)
Email to ama@st.ug.edu.gh: Your timetable is now availabl... (GHS 0.00)
Push to tok_abc12345: Quiz tomorrow at 9am. (GHS 0.00)
FAILED: invalid Email recipient kofi.example.com
SMS to 0209876543: Please register your courses. ... (GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
```

### Compiler error
```
q4-abstraction\NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
    Notification n = new Notification("a", "b");
                     ^
1 error
```

### Answers
Notification is abstract, so it cannot be instantiated: some of its methods have no body.

Notification is an abstract class because all notification types share fields, a constructor and the send() method. Schedulable is an interface because it only describes an ability that SMS and email have and push does not.

## AI statement
I used Claude, an AI tool, for this assignment. It wrote much of the code in Question 1 and the code for Questions 2 to 4, including the tests. It also drafted the README answers, helped me fix errors and guided me through Git.