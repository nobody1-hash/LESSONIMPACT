package Lesson13;

public class Car {
    String brand;
    String model;
    int year;
    String TipCombustibil ="Benzina";
    String color;
    float priseperday;
    private boolean available=true;
    private String renterName;

    public Car(){

    }
    public Car(String brand,String model,int year,String tipCombustibil,String color, float priseperday){
        this.brand=brand;
        this.model=model;
        this.year=year;
        this.color=color;
        this.priseperday=priseperday;
        this.TipCombustibil = tipCombustibil;

    }
    public Car(String brand,String model,int year,String color, float priseperday){
        this.brand=brand;
        this.model=model;
        this.year=year;
        this.color=color;
        this.priseperday=priseperday;


    }

   public void rent(){

       available=false;
   }
   public void setRenterName(String name){
        this.renterName=name;
   }


   public void showCarInfo() {
   if (available) {  System.out.println("Acesta este un" + brand + "  " + model + " din anul " + year +
               " de culoarea " + color + " la pretul de " + priseperday + "$ pe zi");
   }
   else{
           System.out.println("Din pacate masina nu este disponibila pe moment");
       }
   }
}


