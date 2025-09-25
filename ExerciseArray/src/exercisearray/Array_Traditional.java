package exercisearray;
import java.util.Scanner;
class Data {
    String name;
    String pass;
    String phone;

    Data(String name, String pass, String phone) {
        this.name = name;
        this.pass = pass;
        this.phone = phone;
    }
}

public class Array_Traditional {
    static Data[] dataList = new Data[100];
    static int size = 0; 
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n1. Input Data");
            System.out.println("2. Show Data");
            System.out.println("3. Delete Data");
            System.out.println("4. Exit");
            System.out.print("Your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: inputData(); break;
                case 2: showData(); break;
                case 3: deleteData(); break;
                case 4: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 4);
    }

    static void inputData() {
        System.out.print("Name  : ");
        String name = sc.nextLine();
        System.out.print("Pass  : ");
        String pass = sc.nextLine();
        System.out.print("Phone : ");
        String phone = sc.nextLine();

        dataList[size] = new Data(name, pass, phone);
        size++;
        System.out.println("New data is added");
    }

    static void showData() {
        if (size == 0) {
            System.out.println("\n|No|\tName\tPass\tPhone");
            System.out.println("|No data exists!|");
            return;
        }
        System.out.println("\n|No|\tName\tPass\tPhone");
        for (int i = 0; i < size; i++) {
            System.out.println((i+1) + "\t" + dataList[i].name + "\t" + dataList[i].pass + "\t" + dataList[i].phone);
        }
    }

    static void deleteData() {
        if (size == 0) {
            System.out.println("No data to delete!");
            return;
        }
        showData();
        System.out.print("Input data number to be deleted: ");
        int del = sc.nextInt();
        sc.nextLine();
        if (del < 1 || del > size) {
            System.out.println("Invalid number!");
            return;
        }
        // geser data ke kiri
        for (int i = del - 1; i < size - 1; i++) {
            dataList[i] = dataList[i + 1];
        }
        size--;
        System.out.println("Data is removed");
    }
}
