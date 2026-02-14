package org.dev.krg.casting;

public class Demo026 {
    public static void main(String[] args) {
        Fruit f1 = new Fruit();
        System.out.println("-----------------");
        f1.test();
        Execution.start(f1);
        Execution.start(new Fruit());
        Execution.start(null);

        Apple a1 = new Apple();
        System.out.println("-----------------");
        a1.test();
        Execution.start(a1);
        Execution.start(new Apple());
        Execution.start(null);

        OotyApple oa1 = new OotyApple();
        System.out.println("-----------------");
        oa1.test();
        Execution.start(oa1);
        Execution.start(new OotyApple());
        Execution.start(null);

        Fruit f2 = new Apple();
        System.out.println("--f2---------------");
        f2.test();

        Fruit f3 = new OotyApple();
        System.out.println("--f3---------------");
        f3.test();

        Apple a2 = new OotyApple();
        System.out.println("--a3---------------");
        a2.test();
    }
}
class Fruit{
    void test(){
        System.out.println("test() of class Fruit");
    }
}
class Apple extends Fruit{
    void test(){
        System.out.println("test() of class Apple");
    }
}
class OotyApple extends Apple{
    void test(){
        System.out.println("test() 0f class OotyApple");
    }
}
class Execution{
    static void start(Fruit f){
        if(f != null){
            f.test();
        }else{
            System.out.println("Null value is passed");
        }
    }
}