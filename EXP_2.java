//Book management system
import java.util.Scanner;
class book{
    String name;
    String author;
    int price;
    int copies;
}

public class EXP_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        book[] lib = new book[3];

        for(int i=0; i<3; i++){
        lib[i] = new book();
        System.out.print("Enter Book " + (i+1) + " Name: ");
        lib[i].name = sc.nextLine();

        System.out.print("Enter Author Name: ");
        lib[i].author = sc.nextLine();

        System.out.print("Enter Price: ");
        lib[i].price = sc.nextInt();

        System.out.print("Enter Number of Copies: ");
        lib[i].copies = sc.nextInt();
        sc.nextLine(); 
        }

        System.out.println("Enter book name to search: ");
        String keyName = sc.nextLine();

        boolean found = false;
        int posi = -1;

        for(int i=0; i<3; i++){
            if (lib[i].name.equals(keyName)) {
                found = true;
                posi = i;
                break;
            }
            }
        if(found){
            System.out.println("BOOK FOUND!!!");
            System.out.println("\n-------BOOK DETAILS-------");
            System.out.println("Book Name: " + lib[posi].name);
            System.out.println("Author Name: " + lib[posi].author);
            System.out.println("Price: " + lib[posi].price);
            System.out.println("Number of Copies: " + lib[posi].copies);
            System.out.println("--------------------------");
        }
        sc.close();
        }
    }