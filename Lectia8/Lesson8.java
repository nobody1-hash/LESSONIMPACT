package Lectia8;

import java.util.Random;
import java.util.Scanner;

public class Lesson8 {
    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);

        int[] noteMath = {1, 3, 2, 4, 2};
        float[] notes = {9, 10, 3, 4};
        String[] things = {"Water", "Milk", "Bread", "Cheese"};
        System.out.println("The number of my math notes are" + noteMath.length);
        System.out.println("The last Math note is" + noteMath[4]);
    }
}