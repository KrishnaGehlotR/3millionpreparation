package org.dev.krg;

public class Demo029 {
    public static void main(String[] args) {
        A2 a1 = new A2();
        System.out.println(a1);
        System.out.println(new A2());
        System.out.println(a1.toString());
        System.out.println(new A2().toString());
    }
}
class A2{
    int i=100;

    @Override
    public String toString() {
        return "i="+i;
    }
}