package org.dev.krg;

public class Demo19 {
    public static void main(String[] args) {
        Apple7 a71 = new Apple7();System.out.println(a71);
        Apple7 a72 = new Apple7().getApple();System.out.println(a72);
        OotyApple oa1 = new OotyApple();
        System.out.println(oa1.getApple());
        oa1.print();
    }
}
class Apple7{
    Apple7 getApple(){
        return this;
    }
}
class OotyApple extends Apple7{
    @Override
    OotyApple getApple() {
        return this;
    }

    void print(){
        System.out.println("Covariant return type demo");
    }
}