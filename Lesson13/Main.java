package Lesson13;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
            Car car1= new Car();
            car1.brand ="Mercedes";
            car1.model="G-class";
            car1.year = 2025;
            car1.color ="black";
            car1.TipCombustibil="Benzina";
            car1.priseperday =100;
            car1.showCarInfo();
            car1.rent();

            car1.rent();
            car1.setRenterName("Ion");


            Car car2=new Car("Audi","A4",2020,"Benzina","Navy Blue",70);
            car2.showCarInfo();




    }
}
