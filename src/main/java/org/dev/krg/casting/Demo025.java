package org.dev.krg.casting;

public class Demo025 {
    public static void main(String[] args) {
        D d1 = new E();
        d1.test1();
        System.out.println("-----------------");

        E e1 = (E) d1;
        e1.test1();
        e1.test2();
    }
}
class D{
    void test1(){
        System.out.println("test1() of class D");
    }
}
class E extends D{
    void test2(){
        System.out.println("test2() of class E");
    }
}
class F extends E{
    void test3(){
        System.out.println("test3() of class F");
    }
}