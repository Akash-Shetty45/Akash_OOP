
interface ParkingCharge {
    void calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    protected String vehicleNumber;
    protected String vehicleType;
    protected double parkingHours;
    protected double totalCharge;
    public VehicleParking(String vehicleNumber, String vehicleType, double parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
        this.totalCharge = 0.0;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {

    public TwoWheeler(String vehicleNumber, double parkingHours) {
        super(vehicleNumber, "Two Wheeler", parkingHours);
    }

    @Override
    public void calculateCharge() {
        if (parkingHours <= 2) {
            totalCharge = parkingHours * 20;
        } else {
        
            totalCharge = (2 * 20) + ((parkingHours - 2) * 10);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number  : " + vehicleNumber);
        System.out.println("Vehicle Type    : " + vehicleType);
        System.out.println("Parking Hours   : " + parkingHours + " hours");
        System.out.println("Total Charge    : Rs. " + totalCharge);
        System.out.println("----------------------------------------");
    }
}
class FourWheeler extends VehicleParking implements ParkingCharge {

    public FourWheeler(String vehicleNumber, double parkingHours) {
        super(vehicleNumber, "Four Wheeler", parkingHours);
    }

    @Override
    public void calculateCharge() {
        if (parkingHours <= 2) {
            totalCharge = parkingHours * 50;
        } else {
        
            totalCharge = (2 * 50) + ((parkingHours - 2) * 30);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number  : " + vehicleNumber);
        System.out.println("Vehicle Type    : " + vehicleType);
        System.out.println("Parking Hours   : " + parkingHours + " hours");
        System.out.println("Total Charge    : Rs. " + totalCharge);
        System.out.println("----------------------------------------");
    }
}

public class LAB3b {
    public static void main(String[] args) {
    
        ParkingCharge regularRef;

        System.out.println("--- System Parking Records (Runtime Polymorphism) ---\n");

        regularRef = new TwoWheeler("KA-05-EX-4321", 4.5);
        regularRef.calculateCharge();       
        regularRef.displayParkingDetails();          
        regularRef = new FourWheeler("KA-03-MG-9876", 1.5);
        regularRef.calculateCharge();       
        regularRef.displayParkingDetails();
    }
}
