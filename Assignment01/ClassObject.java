// Q1 - Class and Object Demo
class Car {
    String model;  // field
    int speed;

    // method inside class
    void show() {
        System.out.println("Model : " + model);
        System.out.println("Speed : " + speed + " km/h");
    }
}

public class ClassObject {
    public static void main(String[] args) {

        // Creating object 1
        Car c1 = new Car();
        c1.model = "Tesla";
        c1.speed = 120;
        c1.show();

        System.out.println("---");

        // Creating object 2
        Car c2 = new Car();
        c2.model = "BMW";
        c2.speed = 200;
        c2.show();
    }
}
