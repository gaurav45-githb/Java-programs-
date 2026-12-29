class Vehicle {
    String color;
    String DOM;

    Vehicle(String clr, String date){
        color = clr;
        DOM = date;
    }

    void dispV(){
        System.out.println("Color is : "+color);
        System.out.println("DOM is : "+DOM);
    }
}

public class Bike extends Vehicle{
    int power;
    String model;

    Bike(String clr, String date, int p, String m){
        super(clr, date);
        
    }
}