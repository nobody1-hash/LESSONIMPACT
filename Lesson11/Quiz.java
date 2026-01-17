package Lesson11;

import java.util.Scanner;

public class Quiz {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int score = 0;
        char answer;
        System.out.println("Quiz Game");

        boolean menu = true;

        while (menu) {
            System.out.println("1.Care este capotala Frantei?");
            System.out.println("a)Londra b) Bucuresti c) Paris d)Madrid");
            answer = input.next().charAt(0);
            if (answer == 'c' || answer == 'C') {
                score++;
            }

            System.out.println("2.Radical din 100?");
            System.out.println("a)345 b) 45 c)10  d)100");
            answer = input.next().charAt(0);
            if (answer == 'c' || answer == 'C') {
                score++;
            }
            System.out.println("3.Care companie a creat Java?");
            System.out.println("a)Microsoft b)Oracle c)Google d)Sun Microsystem");
            answer = input.next().charAt(0);
            if (answer == 'd' || answer == 'D') {
                score++;
            }

            System.out.println("4.Care este numele la presidentul americei?");
            System.out.println("a)George Washington b)Joe Byden c)Donald Trump d)Angela Merkel");
            answer = input.next().charAt(0);
            if (answer == 'c' || answer == 'C') {
                score++;
            }

            System.out.println("5.Care este o parte de un calculator?");
            System.out.println("a)Mouse b) Stick c) Keyboard d)Stone");
            char answer1 = input.next().charAt(0);
            char answer2 = input.next().charAt(0);
            if (answer1 == 'a' || answer1 == 'A') {
                score++;
            } else if (answer2 == 'c' || answer2 == 'C') {
                score++;
            }
            System.out.println("6.Ce programa de programare exista");
            System.out.println("a)C# b) VSCode c) Jam d)Python");
            answer = input.next().charAt(0);
            if (answer == 'b' || answer == 'B') {
                score++;
            }

            System.out.println("Ati otinut" + score + "/6 raspunsuri corecte");

            System.out.println("Doriti sa repetati Jocul y/n?");
            String alegere= input.next();
            if(alegere.charAt(0)!='y'){
                menu =false;
            }
        }
    }
}