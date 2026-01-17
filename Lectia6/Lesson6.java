package Lectia6;

import java.util.Scanner;

public class Lesson6 {
    public static void main(String[] args) {
        Divizori(100);

        System.out.println("x=");
        Scanner input = new Scanner(System.in);
        int x = input.nextInt();
        int counter = 0;
        int suma = 0;
        int produs = 0;

        for (int num = 1000; num<= x; num++){

        for (int num2=2;num<=x;num++){

            if (estePrim(num)){
                counter ++;
                suma += num;
                produs += num;
                    System.out.println(num + "este Prim") ;
            {
                }
                System.out.println("Suma acesterol numere este"+ suma);
                System.out.println("Produsul acestor numere este"+ produs);
            }

            }

        }
    }

    public static void Divizori(int num) {
        for (int d = 1; d < num; d++) {
            if (num % d == 0) {
                System.out.println(d + "este divizorul" + num);
            }
        }

    }

    public static boolean estePrim(int num) {
        if (num < 2)
        {
            return false;
        }
        for (int d = 2; d * d <= num; d++) {
            if (num % d == 0) {
                return false;
            }
        }
        return true;


    }

}
