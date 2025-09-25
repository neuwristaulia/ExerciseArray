package exercisearray;
import java.util.ArrayList;
import java.util.Scanner;

class DataList {
    String name;
    String pass;
    String phone;

    DataList(String name, String pass, String phone) {
        this.name = name;
        this.pass = pass;
        this.phone = phone;
    }
}

public class Exercise_ArrayList {
    static ArrayList<DataList> dataList = new ArrayList<>();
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

        dataList.add(new DataList(name, pass, phone));
        System.out.println("New data is added");
    }

    static void showData() {
        if (dataList.isEmpty()) {
            System.out.println("\n|No|\tName\tPass\tPhone");
            System.out.println("|No data exists!|");
            return;
        }
        System.out.println("\n|No|\tName\tPass\tPhone");
        for (int i = 0; i < dataList.size(); i++) {
            DataList d = dataList.get(i);
            System.out.println((i+1) + "\t" + d.name + "\t" + d.pass + "\t" + d.phone);
        }
    }

    static void deleteData() {
        if (dataList.isEmpty()) {
            System.out.println("No data to delete!");
            return;
        }
        showData();
        System.out.print("Input data number to be deleted: ");
        int del = sc.nextInt();
        sc.nextLine();
        if (del < 1 || del > dataList.size()) {
            System.out.println("Invalid number!");
            return;
        }
        dataList.remove(del - 1);
        System.out.println("Data is removed");
    }
}
