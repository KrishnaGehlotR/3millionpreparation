package org.dev.krg;

public class Demo023 {

    public static void main(String[] args) {
        Dog1 d1 = new Dog1();
        d1.sleep();
        d1.eat();
        d1.bark();
        d1.wagTail();

        Animal1 a1 = new Animal1();
        a1.sleep();
        a1.eat();

        Animal1 a2 = new Dog1();
        a2.eat();
        a2.sleep();

        //Dog1 d2 = new Animal1(); Direct downcasting is not possible and comiler will throw CTE
        //Dog1 d3 = (Dog1) new Animal1();// Explicit down casting... compiler will compile but JVM will throw class-cast exception

        System.out.println("------------------------------");
        Dog1 d4 = (Dog1)a2;// Upcast object being downcasted
        d4.eat();
        d4.sleep();
        d4.bark();
        d4.wagTail();
    }
}
class Animal1{
    void eat(){
        System.out.println("Animal eating");
    }

    void sleep(){
        System.out.println("Animal sleeping");
    }
}
class Dog1 extends Animal1{
    void bark(){
        System.out.println("Dog barking");
    }

    void wagTail(){
        System.out.println("Dog waiging tail");
    }
}