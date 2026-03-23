package bt02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Book[] list = new Book[3];
        for (int i = 0; i < list.length; i++) {
            System.out.println("Input Book Info " + (i+1) + ":");
            System.out.print("Title: ");
            String t = sc.nextLine();
            System.out.print("Author: ");
            String a = sc.nextLine();
            System.out.print("Price: ");
            double p = Double.parseDouble(sc.nextLine());
            list[i] = new Book(t, a, p);
        }
        for (int i = 0; i < list.length; i++) {
            System.out.println("Book Info " + (i+1) + ":");
            list[i].printInfo();
        }
    }
}
