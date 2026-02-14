package org.dev.krg;

public class Demo032 {

    public static void main(String[] args) {
        Orange2 o1 = new Orange2(100);
        Orange2 o2 = new Orange2(120);
        Orange2 o3 = new Orange2(100);
        System.out.println(o1);
        System.out.println(o2);
        System.out.println(o3);
        System.out.println(o1==o3);
        System.out.println(o1.equals(o3));
        System.out.println(o1.hasCode());
        System.out.println(o2.hasCode());
        System.out.println(o3.hasCode());
    }
}
class Orange2{
    int wt;

    Orange2(int wt){
        this.wt=wt;
    }

    public String toString(){
        return "wt="+wt;
    }

    public boolean equals(Object o){
        if(o==null)
            return false;
        if(this==o)
            return true;
        if(this.wt==((Orange2)o).wt)
            return true;
        return false;
    }

    public int hasCode(){
        return wt*72*12*23;
    }
}