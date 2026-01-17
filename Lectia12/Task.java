package Lectia12;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Task {
    public static void main(String[] args) {

            try {
                Scanner file = new Scanner(new File("data.txt"));
                FileWriter fout= new FileWriter("data.txt");
                int n= 5;
                int x;

                System.out.println("Working directory"+new File("").getAbsolutePath());

                for (int i=0;i<n;i++);
                x= file.nextInt();
                if (x % 2== 0){
                    fout.write(x+" ");
                }
                file.close();
                fout.close();

            }catch(FileNotFoundException e){

                System.out.println("File not found");

            }catch (IOException e) {
                System.out.println("Eroare la scrierea de text");
        }
    }
}