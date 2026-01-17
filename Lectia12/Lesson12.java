package Lectia12;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Lesson12 {
    public static void main(String[] args) {
    try{
        Scanner file= new Scanner(new File ("a.txt"));

        int n,x, sum=0;

        n=file.nextInt();
        for(int i=0;i<n;i++);{
            x = file.nextInt();
            sum+=x;
        }
        System.out.println("Suma din fisier este ="+sum);
        file.close();


    }catch(FileNotFoundException e){

        System.out.println("File not found");

    }catch (IOException e) {
        System.out.println("Eroare la scrierea de text");
    }


    }
}
