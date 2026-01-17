package Lectia5;

import java.util.Scanner;

public class Lesson5 {
    public static void main(String[]args){


        Scanner input= new Scanner(System.in);
        System.out.println("x=");
        int x= input.nextInt();
        int originalNum = x;
        int y = 0;
        while (x!=0){
            y += x % 10;
            System.out.println(y+"");
            x = x /10;
        }
        System.out.println();

        if(y == originalNum){
            System.out.println("The number is a polindrom");
        }else{
            System.out.println("The number is not a polindrom");

            System.out.println((doubleNumber(y)));
            forFunction(0,100);
            forFunction(100, 200);
        }
    }
    static int doubleNumber(int number){
        return number*2;
    }
    static void forFunction(int start,int stop){
        if(start<stop) {
            for(int i = start; i <= stop; i++) ;
            System.out.println( );
        }else{
            for(int i = start; i<=stop; i--){
                System.out.println(i + "");
            }
        }
    }


    }


