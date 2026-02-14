package org.dev.krg;

public class Demo021 {

    public static void main(String[] args) {
        int i = 100;
        long l = i;// Auto widening
        System.out.println(l);

        byte b;
        b = (byte) l;// Explicit narrowing
        System.out.println(b);

        i=130;
        b = (byte) i;
        System.out.println(b);

        i=260;
        b= (byte) l;
        System.out.println(i);
        System.out.println(b);

        char ch = 25;
        System.out.println(ch);

        int i1=65;
        char ch1 = (char) i1;
        System.out.println(ch1);

        double d1 = 65.43;
        char ch2 = (char) d1;
        System.out.println(d1);

        long l1=100;
        System.out.println(l1);
    }
}
