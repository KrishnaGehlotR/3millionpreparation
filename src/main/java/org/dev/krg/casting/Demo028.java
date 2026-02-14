package org.dev.krg.casting;

public class Demo028 {
    public static void main(String[] args) {
        AbDemo1 a1 = new ConDemo1();
        a1.paint();
    }
}
class AbDemo1{
    static void paint(){
        System.out.println("Paint() of AbDemo1");
    }
}
class ConDemo1 extends AbDemo1{
    static void paint(){
        System.out.println("Paint of ConDemo1");
    }
}