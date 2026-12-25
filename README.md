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

## AI statement
I used Claude, an AI tool, to help with this assignment. It gave me code, including changePin, toString and WalletTest, helped me fix errors, guided me through Git, and drafted README text.