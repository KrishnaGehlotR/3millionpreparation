package org.dev.krg;

public class Demo014 {

    public static void main(String[] args) {
        D d1 = new D(100,200);
        System.out.println(d1.i);
        System.out.println(d1.j);

        D d2 = new D(300,400);
        System.out.println(d2.i);
        System.out.println(d2.j);
    }
}
class D{
    int i,j;

    D(int a, int b){
        System.out.println("Constructor inside class D");
        i=a;
        j=b;
    }
}