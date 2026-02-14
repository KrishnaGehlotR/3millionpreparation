package org.dev.krg;

public class Demo030 {
    public static void main(String[] args) {
        Orange1 o1 = new Orange1(100);
        Orange1 o2 = new Orange1(120);
        Orange1 o3 = new Orange1(100);

        System.out.println(o1);
        System.out.println(o2);
        System.out.println(o3);

        System.out.println(o1==o2);
        System.out.println(o1==o3);
        System.out.println(o1.equals(null));
        System.out.println(o1.equals(o1));
        System.out.println(o1.equals(o3));
        System.out.println(o1.equals(o2));
        System.out.println(o1.equals("Hello"));
    }
}
class Orange1{
    int wt;
    Orange1(int wt){
        this.wt=wt;
    }

    public String toString(){
        return "wt="+wt;
    }

    public boolean equals(Object o){
        if(o==null){
            return false;
        }
        if(this==o){
            return true;
        }
        if(o instanceof Orange1){
          if(this.wt==((Orange1)o).wt){
              return true;
          }
        }
        return false;
    }
}