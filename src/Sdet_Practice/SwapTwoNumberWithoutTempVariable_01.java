package Sdet_Practice;

public class SwapTwoNumberWithoutTempVariable_01 {
    public static void main(String[] args) {
       //case1 with temp variable
//        int a=10,b=20,c;
//        System.out.println("Before Swapping Value Of a is : " +a + " Value of b is :" +b );
//        c=a;
//        a=b;
//        b=c;
//        System.out.println("After Swapping Value Of a is : " +a + " Value of b is :" +b );

        //case2 without taking temp variable

//        int a=40,b=60;
//        System.out.println("Before Swapping Value of a is :" +a + " Value of b is :" +b);
//        a=a+b; //40+60=100
//        b=a-b; //100-60=40
//        a=a-b; // 100-40=60
//
//        System.out.println("After Swapping Value of a is :" +a + " Value of b is :" +b);

        //case3 without using division and multiplication operator
//        int a=40,b=60;
//        System.out.println("Before Swapping Value of a is :" +a + " Value of b is :" +b);
//
//        a=a*b; //40*60=2400;
//        b=a/b; //240/60=40;
//        a=a/b; //2400/40=60;
//
//        System.out.println("After Swapping Value of a is :" +a + " Value of b is :" +b);

        //case4 without using division and multiplication operator
        int a=30,b=40;
        System.out.println("Before Swapping Value of a is :" +a + " Value of b is :" +b);
            b=a+b-(a=b);

        System.out.println("After Swapping Value of a is :" +a + " Value of b is :" +b);
    }
}
