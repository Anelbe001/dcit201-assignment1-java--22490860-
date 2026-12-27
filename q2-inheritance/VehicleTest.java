// Name: Benjamin Adjei-Duah Nelson | Student ID: <22490860> | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
                new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle"),
                new Taxi("GW-5678-23", 10.0, true),
                new IntercityBus("GT-2468-22", 45, 20.0, "STC"),
                new VipBus("GE-1357-25", 32, 30.0, "VIP Jeoun", true)
        };

        double distance = 20.0;
        for (Vehicle v : fleet) {
            System.out.printf("%s | %.0f km Fare: GHS %.2f%n", v.getDetails(), distance, v.calculateFare(distance));
        }
    }
}
