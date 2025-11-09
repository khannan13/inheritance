public class vehicle {

    String brand;

    void start() {
        System.out.println("Vehicle starts");
    }

    public static void main(String[] args) {

        vehicle[] data = {
            new Car(),
            new Motorcycle(),
            new Car()
        };

        for (vehicle v : data) {
            v.start();
        }
    }
}