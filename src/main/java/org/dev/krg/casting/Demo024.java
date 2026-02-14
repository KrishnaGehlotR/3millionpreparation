package org.dev.krg.casting;

public class Demo024 {

    public static void main(String[] args) {
        Animal a1 = new Mammal();
        Mammal m1 = new Monkey();
        Animal a2 = new Monkey();

        Mammal m2 = (Mammal) a1;
        Monkey m3 = (Monkey) m1;
        Monkey m4 = (Monkey) a2;
        Mammal m5 = (Mammal) a2;
    }

}
class Animal{

}
class Mammal extends Animal{

}
class Monkey extends Mammal{

}