// Name: Adebase Kelvin Awinsongya | Student ID: 22485042 | Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Circle"),
            new Taxi("GW-5678-23", 10.00, true),
            new IntercityBus("AS-9012-22", 45, 50.00, "STC"),
            new VipBus("GN-3456-24", 32, 70.00, "VIP Jeoun", true)
        };

        double tripKm = 20.0;
        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for %.0f km: GHS %.2f%n%n", tripKm, v.calculateFare(tripKm));
        }
    }
}