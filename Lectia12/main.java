package Lectia12;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        String cautare="";
        String rezultat="";

        System.out.println("Ce numar cauti in fisier:");

    }

    public static void cautareNumar(String caleaFisierIntrare,String caleaFisierRezultat, int numar) {

       try {
           Scanner fin = new Scanner(new File(caleaFisierIntrare));
           FileWriter fout = new FileWriter(caleaFisierRezultat);

           int x;
           for (int i=0;i<5;i++){
               x=fin.nextInt();
               if (x==numar){
                    fout.write("Numarul a fost gasit pe pozitia"+i);
               }
           }
       }

       catch (IOException e){
           System.out.println("A aparut o eroare la scriere sau la citire");
       }



    }
}
