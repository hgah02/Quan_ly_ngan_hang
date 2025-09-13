import java.util.ArrayList;

public class Bank {
    private ArrayList<BankAccount> bankAccounts;
    private BankAccount bankAccount;

    public Bank() {
        bankAccounts = new ArrayList<>();
    }

    //Them account
    public void addBankAccount(BankAccount bankAccount) {
        bankAccounts.add(bankAccount);
        System.out.println("Tai khoan da duoc them vao");
    }

    //Tim kiem tai khoan theo so dien thoai
    public BankAccount findAccountByPhone(double phoneNumber) {
        for (BankAccount bankAccount : bankAccounts) {
            if (bankAccount.getPhoneNumber() == phoneNumber) {
               return bankAccount;
            }
        }
        return null;
    }

    //Them tien
    public void deposit(double amount, double phoneNumber) {
        bankAccount = findAccountByPhone(phoneNumber);
        if (amount > 0) {
            bankAccount.setBalance(bankAccount.getBalance() + amount);
            System.out.println("Tai khoan cua quy khach da duoc cong them " + amount);
            System.out.print("So du tai khoan: ");
            System.out.println(bankAccount.getBalance());
        }else{
            System.out.println("Vui long nhap so tien lon hon 0");
        }
    }

    //Rut tien
    public void withdraw(double amount, double phoneNumber) {
        bankAccount = findAccountByPhone(phoneNumber);
        if (bankAccount.getBalance() > 0) {
            bankAccount.setBalance(bankAccount.getBalance() - amount);
            bankAccount.setBalance(bankAccount.getBalance() + amount);
            System.out.println("So tien con lai trong tai khoan");
            System.out.println(bankAccount.getBalance());
        }else{
            System.out.println("So du khong du de rut tien");
        }
    }

    //Lay so du
    public void getBalance(double phoneNumber) {
        bankAccount = findAccountByPhone(phoneNumber);
        System.out.println("So tien con lai trong tai khoan: " + bankAccount.getBalance());
    }

    //Ten chu tai khoan
    public void getName(double phoneNumber) {
        bankAccount = findAccountByPhone(phoneNumber);
        System.out.println("Ten cua chu tai khoan la: " + bankAccount.getOwnerName());
    }




}
