/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package task1;

import java.util.Scanner;

/**
 *
 * @author ZBOOK
 */
public class Task1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        PhoneBook pb1 = new PhoneBook();
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the size of the Phone Book: ");
        int size = input.nextInt();
        pb1.setSize(size);
        input.nextLine();
        for(int i = 0; i < size; i++) {
            System.out.print("Enter Name "+ (i+1) + " : ");
            String name = input.nextLine();
            System.out.print("Enter Number "+ (i+1) + " : ");
            String phone = input.nextLine();
            if(!pb1.addEntry(name, phone)) {
                System.out.println("Invalid phone! Try again.");
                i--;
            }
        }
        boolean f = true;
        while(f) {
            System.out.println("Enter your choice: ");
            System.out.println("1- Display All");
            System.out.println("2- search by name");
            System.out.println("3- search by phone");
            System.out.println("4- find entry by index");
            System.out.println("5- Update name by index");
            System.out.println("6- Update phone by index");
            System.out.println("7- Copy phone book");
            System.out.println("8- Exit");
            System.out.print("Choice: ");
            int choice = input.nextInt();
            switch(choice) {
                case 1: pb1.displayAll(); break;
                
                case 2: 
                    System.out.print("Enter Name: ");
                    input.nextLine(); 
                    String nameSearch = input.nextLine();
                    int[] arr = pb1.findByName(nameSearch);
                    pb1.displayEntryAtIndices(arr);
                    break;

                    
                case 3: System.out.print("Enter phone: ");
                    input.nextLine();
                    String phone = input.nextLine();
                    String str = pb1.findByPhone(phone);
                    System.out.println("Name: " + str);
                    break;
                    
                case 4: System.out.print("Enter index: ");
                    int idx = input.nextInt();
                    pb1.displayEntryAtIndex(idx);
                    break;
                case 5: System.out.print("Enter index: ");
                    int i1 = input.nextInt(); input.nextLine();
                    System.out.print("Enter new name: ");
                    String newName = input.nextLine();
                    System.out.println(pb1.updateNameAt(newName, i1) ? "Updated." : "Failed.");
                    break;
                    
                case 6: System.out.print("Enter index: ");
                    int i2 = input.nextInt(); input.nextLine();
                    System.out.print("Enter new phone: ");
                    String newPh = input.nextLine();
                    System.out.println(pb1.updatePhoneAt(newPh, i2)? "Updated." : "Failed.");
                    break;
                    
                case 7:
                        PhoneBook pb2 = new PhoneBook();
                        pb1.copyPB(pb2);
                        System.out.println("Copied PhoneBook:");
                        pb2.displayAll(); 
                        break;
                case 8: f = false; break;
            }
        }
        
    }
    
}
