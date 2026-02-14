package org.dev.krg;

public class Demo013 {

    static{
        System.out.println("SIB of class Demo013");
    }

    {
        System.out.println("IIB of class Demo013");
    }

    Demo013(){
        System.out.println("Constructor of Demo013");
    }


    public static void main(String[] args) {
        System.out.println("Main starts");
        A a1 = new A();
        A a2 = new A();
        System.out.println("Main ends");
        new Demo013();
    }
}
class A{

    A(){
        System.out.println("Constructor of class A");
    }

    static {
        System.out.println("SIB of class A");
    }

    {
        System.out.println("IIB of class A");
    }
}