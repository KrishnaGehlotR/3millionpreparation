package org.dev.krg.casting;

public class Demo027 {

    public static void main(String[] args) {
        AbDemo a1 = new ConDemo();
        a1.test1();
        a1.test2();

    }
}
abstract class AbDemo{
    void test1(){
        System.out.println("test1 of class AbDemo");
    }

    abstract void test2();
}
class ConDemo extends AbDemo{

    @Override
    void test2() {
        System.out.println("test2 of class ConDemo");
    }

    void test3(){
        System.out.println("test3 of class ConDemo");
    }
}