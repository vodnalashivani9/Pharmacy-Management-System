package pharmacy;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MedicineDAO dao = new MedicineDAO();

        while(true) {
            System.out.println("\n1. Add Medicine");
            System.out.println("2. Show Medicines");
            System.out.println("3. Check Stock");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch(choice) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();

                    System.out.print("Name: ");
                    String name = sc.next();

                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    dao.addMedicine(new Medicine(id, name, qty, price));
                    break;

                case 2:
                    dao.showMedicines();
                    break;

                case 3:
                    dao.checkStock();
                    break;

                case 4:
                    System.exit(0);
            }
        }
    }
}
