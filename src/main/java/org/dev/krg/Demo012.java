package org.dev.krg;

import java.util.Scanner;

public class Demo012 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = sc.nextLine();
        System.out.println("Enter your marks:");
        int marks = sc.nextInt();
        System.out.println("Enter your subject:");
        sc.nextLine();
        String subject = sc.nextLine();
        String res = marks>=50?"Pass":"Fail";
        System.out.println("Hello "+name+" your result is "+res+" in subject "+subject);

    }
}
