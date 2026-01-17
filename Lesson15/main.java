package Lesson15;

import Lesson14.Animal.Payments.CardPayments;
import Lesson14.Animal.Payments.Payments;

import java.util.*;

public class main {
     static void main(String[] args) {
         Vehicle v1= new Car();
         Vehicle v2= new Airplane();


         v1.FuelUp();
         v1.move();

         v2.move();
         v2.FuelUp();


  ;
         Payment p2 = new CashPayment();


         p2.processPayment(99.9);

         List<String> cars = new ArrayList<>();

         cars.add("Toyota");
         cars.add("BMW");
         cars.add("Audi");
         cars.add("Mercedes");
         System.out.println(cars);

         cars.removeFirst();

         System.out.println("The first element " +cars.get(0) );
         System.out.println("The first element " +cars.getFirst());

         cars.add(2,"Mazda");

         System.out.println(cars);


         Set<String> cities = new HashSet<>();

         cities.add("London");
         cities.add("Paris");
         cities.add("Rom");
         cities.add("Berlin");

         System.out.println(cities);

         cities.remove("London");
         System.out.println(cities);

         Map<String, String> students = new HashMap<>();

         students.put("name","Andrei");
         students.put("surname","Creanga");
         students.put("media","9,7");

         System.out.println(students);

         System.out.println("Media studentului= " +  students.get("media"));

        int varsta;
        Scanner input = new Scanner(System.in);

        try {
            System.out.println("Introduceti varsta: ");
           varsta= input.nextInt();
        }
        catch(InputMismatchException e){
            System.out.println("Must be entered an int value");
        } catch (Exception e){
            System.out.println("Unknown error");
        }
    }

}
