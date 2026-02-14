package org.dev.krg;

public class Demo020 {

    public static void main(String[] args) {
        //A1 a1 = new A1();
        System.out.println(A1.i);
        A1.print(100);
    }

}
abstract class A1{

    abstract void print();

    void disp(){
        System.out.println("Message from non abstract non static method within abstract class containing main method");
    }

    static int i=10;

    static void print(int i){
        System.out.println("Abstract class containing main method = output's only static members");
    }
}