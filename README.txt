BANK ACCOUNT MANAGEMENT SYSTEM

Project features:
- User login
- Create new account
- Admin login
- Account number starts at ACC1001
- Deposit money
- Withdraw money
- Transfer money by account number
- Balance shown when user logs in
- Data stays saved after logout or program close
- Admin can see all accounts, usernames, passwords, balances, and move money between accounts

Admin login:
Username: admin
Password: wedabest

PROJECT STRUCTURE
src/
  Main.java
  model/
    UserAccount.java
  service/
    AccountNumberGenerator.java
    FileService.java
    BankService.java
    BankSystem.java

HOW TO RUN IN VS CODE OR TERMINAL

1. Open the project folder.
2. Go inside the src folder in terminal.
3. Compile:
   javac Main.java model/*.java service/*.java
4. Run:
   java Main

IMPORTANT
- The program saves account data into a file named bank_data.dat
- That file is created after you make accounts or save data
- Keep bank_data.dat in the same working folder when you run the project again
