package Lectia2;


import java.util.Scanner;

public class Lectia2 {
     public static void main(String[] args){

         Scanner in = new Scanner(System.in);



         int x = 50;
         int y = 100;

         double z = 50;
         double h = 100;

         System.out.println(x+y);
         System.out.println(x-y);
         System.out.println(x*y);
         System.out.println(x/y);
         System.out.println(y/x);
         System.out.println();

         System.out.println(z+h);
         System.out.println(z-h);
         System.out.println(z*h);
         System.out.println(z/h);
         System.out.println(h/z);
         System.out.println(x/h);
         System.out.println(h/x);
         System.out.println();

         System.out.println(88%8);
         System.out.println(89%8);
         System.out.println(95%8);
         System.out.println(5%2);
         System.out.println();

         double num1 = 100;
         double num2 = 30;
         System.out.println((num1 + num2 > 60) && (num1>num2));
         System.out.println();

         int a = 20;
         int b = 7;

         System.out.println("a + b =" + (a + b));
         System.out.println("a - b =" + (a - b));
         System.out.println("a * b =" + (a * b));
         System.out.println("a / b =" + (a / b));
         System.out.println("a * b =" + (a % b));
         System.out.println();

         System.out.println(("Write your Age: "));
         //in -este obiectul care permite citirea
         //nextInt -permite introducerea numerelor intregi
         int age = in.nextInt();

         System.out.println("The age is" +  age);

         in.nextLine();
         System.out.println("Write your Name:");
         String name = in.next();
         System.out.println("Your Name is:" + name);


         int e,f,g;
         System.out.println("Write the three numbers:");
         e = in.nextInt();
         f = in.nextInt();
         g = in.nextInt();
         System.out.println("e=" +e + "g="+ g + "f"+ f);

         int v,w;
         System.out.println("Write v :");
         v = in.nextInt();
         System.out.println("Write w:");
         w = in.nextInt();

     }
}
