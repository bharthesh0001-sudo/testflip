package org.example;

public class call_by_value {
    int p;
    int q;



    public static void main(String[] args) {

        call_by_value yes=new call_by_value();
        int x=20;
        int y=10;
        int g=x+y;
       // before swap
        yes.p=50;
        yes.q=60;
// after swap
        yes.swap(yes
        );
        System.out.println(yes.p);
        System.out.println(yes.q);
        int r =yes.testSum(x,y);
        System.out.println(g);
        System.out.println(r);



    }
       public  int testSum( int a,int b){
        a=30;
        b=20;
        int c=a+b;
        return c;


    }
    public void  swap(call_by_value  t){
      int temp;
      temp =t.p;
      t.p=t.q;
      t.q=temp;

    }
}
