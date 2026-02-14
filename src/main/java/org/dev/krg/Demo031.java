package org.dev.krg;

public class Demo031 {
    public static void main(String[] args) {
        Biscuit b1 = new Biscuit();
        System.out.println(b1);
        System.out.println(b1.hashCode());
        Class c1 = b1.getClass();
        System.out.println(c1.getName());
        System.out.println(c1.getName()+"@"+b1.hashCode());
        System.out.println(c1.getName()+"@"+Integer.toHexString(b1.hashCode()));
    }
}
class Biscuit{}