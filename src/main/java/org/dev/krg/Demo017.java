package org.dev.krg;

public class Demo017 {

    public static void main(String[] args) {
        Animal a1 = new Animal();
        a1.speak();

        Mammal m1 = new Mammal();
        m1.speak();

        Dog d1 = new Dog();
        d1.speak();
    }
}
class Animal{
    void speak(){
        System.out.println("Animal speaking");
    }
}
class Mammal extends Animal{
    @Override
    void speak() {
        System.out.println("Mammal speaking");
    }
}
class Dog extends Mammal{
    @Override
    void speak() {
        System.out.println("Bow bow");
    }
}