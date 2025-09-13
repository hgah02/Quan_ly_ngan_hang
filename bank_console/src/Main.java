import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount bankAccount;
        Bank bank = new Bank();
        Boolean isWork = true;
        String ownerName;
        double phoneNumber;
        String passWord;
        double balance;
        double amount;



        while(isWork){
            System.out.println("-----------------");
            System.out.println("Chon: ");
            System.out.println("1. Tao tai khoan");
            System.out.println("2. Nap tien vao tai khoan");
            System.out.println("3. Rut tien");
            System.out.println("4. Xem so du");
            System.out.println("5. Thoat");
            int choise = sc.nextInt();

            switch (choise) {
                case 1:
                    System.out.println("Tao tai khoan");
                    System.out.print("Nhap ten chu tai khoan: ");
                    ownerName = sc.nextLine();
                    sc.nextLine();
                    System.out.print("Nhap phone number: ");
                    phoneNumber = sc.nextDouble();
                    System.out.print("Nhap password: ");
                    passWord = sc.nextLine();
                    sc.nextLine();
                    System.out.print("Nhap balance: ");
                    balance = sc.nextDouble();
                    bankAccount = new BankAccount(ownerName, phoneNumber, passWord, balance);
                    bank.addBankAccount(bankAccount);
                    break;
                case 2:
                    System.out.println("So dien thoai cua tai khoan muon them:");
                    phoneNumber = sc.nextDouble();
                    System.out.println("Nhap so tien muon them vao tai khoan:");
                    amount = sc.nextDouble();
                    bank.deposit(amount , phoneNumber);
                    break;
                case 3:
                    System.out.println("So dien thoai cua tai khoan muon rut tien:");
                    phoneNumber = sc.nextDouble();
                    System.out.println("Nhap so tien muon rut khoi tai khoan:");
                    amount = sc.nextDouble();
                    bank.withdraw(amount, phoneNumber);
                    break;
                case 4:
                    System.out.println("Nhap so dien thoai de xem so du:");
                    phoneNumber = sc.nextDouble();
                    bank.getBalance(phoneNumber);
                    break;
                case 5:
                    System.out.println("Hen gap lai ban");
                    isWork = false;
                    break;
            }
        }

    }
}