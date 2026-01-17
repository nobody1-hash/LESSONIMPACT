package Lectia3;

import java.lang.foreign.SymbolLookup;
import java.util.Scanner;


public class Lectia3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // System.out.println("Age:");
        //int age = input.nextInt();

        //if (age >= 18) {
        //System.out.println("The person is 18");

        //} else {
        //System.out.println("The person is not 18");
        //}

        //boolean student = true;

        //if (age > 7) {
        //if (student) {
        //System.out.println("The person goes to school");
        //} else {
        //System.out.println("The person finished school");
        //}

        //} else {
        //System.out.println("The person is in the kindergarden");
        //}
        //System.out.println("Number1 :");
        //int num1 = input.nextInt();
        //System.out.println("Number2:");
        //int num2 = input.nextInt();

        //if (num1 > num2) {
        //System.out.println("num1>num2");
        //}
        //else (num1 < num2) {
        //          System.out.println("num1<num2");



System.out.println("Write a number from 1 to 7:");
    int weekday = input.nextInt();

    switch (weekday){
        case 1:
            System.out.println("Monday");
            break;
        case 2:
            System.out.println("Tuesday");
            break;
        case 3:
            System.out.println("Wednesday");
            break;
        case 4:
            System.out.println("Thursday");
            break;
        case 5:
            System.out.println("Friday");
            break;
        case 6:
            System.out.println("Saturday");
            break;
        case 7:
            System.out.println("Sunday");
            break;

    }
        System.out.println("x=");
        int x = input.nextInt();

        String Rezultat = (x%2==0) ? "Numar par" : "Numar inpar";
        System.out.println(Rezultat);



        System.out.println("y=");
        int y = input.nextInt();
        String rezultat = (y>0) ? "Numar pozitiv"
                        :(y == 0) ?"Numar este 0"
                        :"Numar este negativ";

        String day = (x==1) ? "Monday"
                  :  (x==2) ? "Tuesday"
                  :  (x==3) ? "Wednesday"
                  :  (x==4) ? "Thursday"
                  :  (x==5) ? "Friday"
                  :  (x==6) ? "Saturday"
                  :  (x==7) ? "Sunday"
                  :"Its not a week day";

        

        System.out.println(rezultat);
        }
}


