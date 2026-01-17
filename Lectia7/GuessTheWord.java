package Lectia7;

import java.util.Scanner;

public class GuessTheWord {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String secretWord = "JAVA";
        int tries=0;
        boolean found = false;
        String inputWord = "_".repeat(secretWord.length());

        System.out.println("____Guess the WORD____");
        System.out.println("The secret word has" + secretWord.length()+"letters");


        while(!found){
            System.out.println("Enter a letter");
            char guess = Character.toUpperCase(input.next().charAt(0));

            StringBuilder newInput = new StringBuilder(inputWord);
            boolean correct = false;

            for (int i = 0; i<secretWord.length(); i++){
                if (secretWord.charAt(i)==guess){//JAVA J==A? false A==A? true V==A? false A==A
                    newInput.setCharAt(1,guess);//_A_A
                    correct =true;


                }
            }

            if (correct){
                inputWord= newInput.toString();
                System.out.println("Goood guess" + inputWord);
            }else{
                System.out.println("Wrong guess!");
            }
            tries++;

            if (newInput.equals(secretWord)){
                found= true;
                System.out.println("Congrats! The Word was" + secretWord+",you guessed it in" + tries+"tries");
            }


        }
    }
}
