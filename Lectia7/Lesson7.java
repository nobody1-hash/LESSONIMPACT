package Lectia7;

import java.util.Random;
import java.util.Scanner;

public class Lesson7 {
    public static void main(String[] args) {
        String name = "Eugen";
        String name2 ="Gaiduc cel bun";
        Scanner input= new Scanner(System.in);


        Random rand= new Random();
        int index = rand.nextInt(0,name.length());

        System.out.println("Length" +name.length());
        System.out.println("First char" + name.charAt(0) );
        System.out.println("Last char" + name.charAt(4));
        System.out.println("Last char" + name2.charAt(name2.length()-1));
        System.out.println("Random char" + name.charAt(index));


        System.out.println("Name2 Substring (0,9)" + name2.substring(0,9));
        System.out.println("Name2 substring(10,13)"+ name2.substring(10,13));


        System.out.println("UpperCase" + name2.toUpperCase());
        name2 = name2.toUpperCase();
        System.out.println(name2);
        System.out.println(name2.toLowerCase());
        System.out.println(name2);


        System.out.println("Eugen".equals(name));
        System.out.println(name.equalsIgnoreCase("EuGen"));


        System.out.println("Index of 'e '"+ name.indexOf("e"));

        System.out.println("Replace"+ name2.replace("BUN","Mare"));


    }

}


