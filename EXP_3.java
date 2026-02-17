//Bank account system
import java.util.Scanner;
public class EXP_3{
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("----Enter Bank Account Details----");

    System.out.println("Enter Name: ");
    String name1 = sc.nextLine();

    System.out.println("Enter Age: ");
    int age1 = sc.nextInt();

    sc.nextLine();

    System.out.println("Enter Address: ");
    String add1 = sc.nextLine();

    System.out.println("Enter Account Number: ");
    int acc1 = sc.nextInt();

    System.out.println("Enter initial balance: ");
    float iniBal = sc.nextFloat();

    bank_account myAccount = new bank_account(name1, age1, add1, acc1, iniBal);

    System.out.println("Do you wanna deposit ? (y/n)");
    String choice = sc.next();
    if(choice.equals("y")){
        myAccount.deposit();
    }

    System.out.println("Do you wanna withdraw ? (y/n)");
    String choice1 = sc.next();
    if(choice1.equals("y")){
        myAccount.withdraw();
    }

    myAccount.display();
    sc.close();
}
}

class bank_account{
    Scanner sc = new Scanner(System.in);
    String customerName;
    int accNo;
    float balanceAmt;
    String address;
    int age;

    bank_account(String name1, int age1, String add1, int acc1, float iniBal){
        customerName = name1;
        age = age1;
        address = add1;
        accNo = acc1;
        balanceAmt = iniBal;
    }

    void deposit(){
        System.out.println("Enter deposit amount: ");
        float depAmt = sc.nextFloat();
        if (depAmt>0){
            balanceAmt = balanceAmt + depAmt;
            System.out.println("Succsess!");
        }
        else{System.out.println("Error!");}   
    }

    void withdraw(){
        System.out.println("Enter withdraw amount: ");
        float wthAmt = sc.nextFloat();
        if (wthAmt<=balanceAmt && wthAmt>0){
            balanceAmt = balanceAmt - wthAmt;
            System.out.println("Succsess!");
        }
        else{System.out.println("Error!");}
    }

    void display() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Name: " + customerName);
        System.out.println("Account No: " + accNo);
        System.out.println("Address: " + address);
        System.out.println("Age: " + age);
        System.out.println("Current Balance: $" + balanceAmt);
        System.out.println("-----------------------");
    }
}