package Lectia4;

import java.util.Scanner;

public class Lectia4 {
    public static void main(String[] args ) {

        for (int i = 1; i <= 7; i++) {
            System.out.println("Its the day" + i);
        }

        int x = 1;
        while(x <=7){
            System.out.println("Its day nr" + x);
            x++;
        }


        int d = 1;
        do{
        System.out.println("Its day nr= " + d);
        d++;
    }while(d <=7);



    Scanner sc = new Scanner(System.in);
    System.out.println("n= ");
    int n = sc.nextInt();

    int i= 1;
    while (i<n){
        System.out.println("i =" +i);
        i++;
    }

    int y, nr =0;
        System.out.println("Write the number:");
        y = sc.nextInt();

        while(y!=0){
            nr++;
            y = y/10;

        }

        System.out.println(y + "have" + nr +"numbers");


        String name = "Eugen";
        System.out.println(name.equals("Eugen"));
        int nr1 = sc.nextInt();
        int nr2 = ++nr1;

        int nr3 = sc.nextInt();
        nr3++;
        int nr4 = nr3;

        System.out.println("Nr1 =" + nr1);
        System.out.println("Nr2 ="+ nr2);



    }
}


