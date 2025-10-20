/*=================================================
 FILE: JuiceMachine.java
 AUTHOR: Axel Troy A. Carabio
 DESCRIPTION: The machine  dispenses apple juice, orange
 juice, mango lassi, and fruit punch in recyclable containers.
 this program shows the costumer the choices, let the costumer 
 make the selection, shows cost of the item, accept
 money from the customer, and release the item 
 COPYRIGHT:10/12/2025
 DATE: BY: DESCRIPTION
 ==================================================*/

package LE4_1;

import java.util.Scanner;

public class JuiceMachine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        CashRegister register = new CashRegister();

        // Create different juice dispensers
        DispenserType apple = new DispenserType(10, 50);
        DispenserType orange = new DispenserType(8, 60);
        DispenserType mango = new DispenserType(5, 75);
        DispenserType fruitPunch = new DispenserType(6, 100);

        boolean running = true;

        while (running) {
            System.out.println("\n--- FRUIT JUICE MACHINE ---");
            System.out.println("1. Apple Juice (₱" + apple.getCost() + ")");
            System.out.println("2. Orange Juice (₱" + orange.getCost() + ")");
            System.out.println("3. Mango Lassi (₱" + mango.getCost() + ")");
            System.out.println("4. Fruit Punch (₱" + fruitPunch.getCost() + ")");
            System.out.println("5. Exit");
            System.out.print("Select a drink: ");
            int choice = input.nextInt();

            DispenserType selected = null;
            switch (choice) {
       
            case 1: selected = apple; break;
                case 2: selected = orange; break;
                case 3: selected = mango; break;
                case 4: selected = fruitPunch; break;
                case 5: running = false; continue;
                default:
                    System.out.println("Invalid selection.");
                    continue;
            }

            if (selected.getNoOfItems() == 0) {
                System.out.println("Sorry, out of stock!");
                continue;
            }

            System.out.println("Cost: ₱" + selected.getCost());
            System.out.print("Insert money: ");
            int money = input.nextInt();

            if (money >= selected.getCost()) {
                register.acceptAmount(selected.getCost());
                selected.makeSale();
                System.out.println("Dispensing your drink...");
                int change = money - selected.getCost();
                if (change > 0) {
                    System.out.println("Your change: ₱" + change);
                }
            } else {
                System.out.println("Insufficient amount. Transaction cancelled.");
            }

            System.out.println("Cash in register: ₱" + register.getCurrentBalance());
        }

        System.out.println("Thank you for using the Fruit Juice Machine!");
    }
}
