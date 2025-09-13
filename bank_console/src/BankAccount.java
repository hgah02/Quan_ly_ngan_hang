public class BankAccount {
    private static int nextID = 1;
    private int accountId;
    private String ownerName;
    private double phoneNumber;
    private String passWord;
    private double balance;

    public BankAccount(String ownerName, double phoneNumber, String passWord, double balance) {
        this.accountId = nextID++;
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.passWord = passWord;
        this.balance = balance;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public double getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(double phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPassWord() {
        return passWord;
    }

    public void setPassWord(String passWord) {
        this.passWord = passWord;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
