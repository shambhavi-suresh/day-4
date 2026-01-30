class Car {
    String color;

    public static void run() {
        System.out.println("car is running");
    }
}

class code8 {
    public static void main(String[] args) {
        Car RR = new Car();
        RR.color = "red";
        Car.run();
    }
}
