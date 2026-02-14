package org.dev.krg;

public class Demo016 {

    void print(){
        System.out.println("print() no args");
    }

    String print(int i){
        System.out.println("print() one args");
        return "success1";
    }

    String print(int i, int j){
        System.out.println("print() two args");
        return "sucess2";
    }

    String print(long l, long m){
        System.out.println("print() two args");
        return "success3";
    }

    String print(int i, String s){
        System.out.println("print() two args");
        return "success4";
    }

    String print(String s, int i){
        System.out.println("print() two args");
        return "success5";
    }

    public static void main(String[] args) {
        String res;
        Demo016 d1 = new Demo016();
        d1.print();
        res = d1.print(555);
        System.out.println(res);

        res = d1.print(123,456);
        System.out.println(res);

        res = d1.print(100l,200l);
        System.out.println(res);

        res = d1.print(10,"hello");
        System.out.println(res);

        res = d1.print("hello",10);
        System.out.println(res);
    }
}
