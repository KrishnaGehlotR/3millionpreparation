package org.dev.krg;

public class Demo018 {

    public static void main(String[] args) {
        Apple1 a1 = new Apple1();System.out.println(a1);
        Apple2 a2 = Apple2.getApple();System.out.println(a2);
        Apple3 a3 = Apple3.getApple();System.out.println(a3);
        Apple4 a4 = Apple4.getApple();System.out.println(a4);
        Apple5 a5 = new Apple5().getApple();System.out.println(a5);
        Apple6 a61 = new Apple6();System.out.println(a61);
        Apple6 a62 = new Apple6().getApple();System.out.println(a62);
        System.out.println(a61==a62);
    }
}
class Apple1{
    Apple1(){}
}
class Apple2{
    private Apple2(){}

    static Apple2 getApple(){
        return new Apple2();
    }
}
class Apple3{
    Apple3(){}

    static Apple3 getApple(){
        Apple3 a3 = new Apple3();
        return a3;
    }
}
class Apple4{
    private static Apple4 a4;

    Apple4(){}

    static Apple4 getApple(){
        if(a4==null){
            a4 = new Apple4();
        }
        return a4;
    }
}
class Apple5{
    Apple5 getApple(){
        return new Apple5();// not meaningful because constructor is not private
    }
}
class Apple6{
    Apple6 getApple(){
        return this;
    }
}