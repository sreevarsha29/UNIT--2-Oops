import java.io.*;
import java.util.*;
public class Solution {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the account number");
    String a = sc.nextLine();
    System.out.println("Enter the account holder's name");
    String b = sc.nextLine();
    System.out.println("Enter the initial balance");
    double c = sc.nextDouble();
    sc.nextLine();
    System.out.println("Enter the account type");
    String d = sc.nextLine();
    System.out.println("Enter the bank name");
    String e = sc.nextLine();
    System.out.println("Enter the branch name");
    String f = sc.nextLine();
    System.out.println("Enter the IFSC code");
    String g = sc.nextLine();
    BankAccount p = new BankAccount();
    p.setAccountNumber(a);
    p.setHoldername(b);
    p.setbalance(c);
    p.setAccountType(d);
    p.setBankName(e);
    p.setBranchName(f);
    p.setIFSC(g);
    p.display();
    System.out.println("Enter deposit amount");
    double amount = sc.nextDouble();
    p.deposit(amount);
    System.out.println("Enter withdrawal amount");
    double amount1 = sc.nextDouble();
    p.withdraw(amount1);
    p.display();
    }
}
