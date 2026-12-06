//CREATE VEHICLE PARENT CLASS WITH BRAND AND SPEED. EXTEND IT WITH CAR AND BIKE CLASSES, EACH WITH ITS OWN METHOD. DEMONSTRATE INHERITED AND CHILD-SPECIFIC METHODS.

public class Exercise2 {
    public static void main(String[] args) {
        car obj = new car();
        obj.display();

        bike obj2 = new bike();
        obj2.display();
    }
}

class vehicle {
    String car = "Skoda";
    double speed = 200;
    String bike = "Royal Enfield";

    void display() {
        System.out.println("The car is: " + car + "The speed is: " + speed + "km/hr");
    }
}

class car extends vehicle {
    void display() {
        System.out.println("Car name: " + car);
        System.out.println("Car speed: " + speed);
    }
}

class bike extends vehicle {
    String brand = "Royal Enfield";
    double speed = 300;

    void display() {
        System.out.println("Bike name: " + brand);
        System.out.println("Speed speed: " + speed + "km/hr");
    }
}