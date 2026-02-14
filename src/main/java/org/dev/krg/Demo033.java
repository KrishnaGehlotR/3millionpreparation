package org.dev.krg;

public class Demo033 {
    public static void main(String[] args) {
        int i=100;
        Integer intObj = new Integer(i);
        System.out.println(intObj);

        int j = intObj.intValue();
        System.out.println(j);
    }
}
