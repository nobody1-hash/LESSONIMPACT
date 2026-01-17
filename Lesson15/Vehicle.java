package Lesson15;

abstract public class Vehicle {

    abstract public void move();

    public void FuelUp(){
        System.out.println("Fueling up vehicle");
    }
}

class Car extends Vehicle{
    @Override
    public void move(){
        System.out.println("This car drives on the road");
    }
}

class Airplane extends Vehicle{
    @Override
    public void move(){
        System.out.println("This airplane is flying");
    }
}
