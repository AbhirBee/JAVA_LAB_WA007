interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

abstract class VehicleParking implements ParkingCharge {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle No: " + vehicleNumber +
                           " | Type: " + vehicleType +
                           " | Hours: " + parkingHours +
                           " | Charge: Rs." + calculateCharge());
    }
}

class TwoWheeler extends VehicleParking {
    TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 20.0;
        }
        return (2 * 20.0) + ((parkingHours - 2) * 10.0);
    }
}

class FourWheeler extends VehicleParking {
    FourWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Four Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 50.0;
        }
        return (2 * 50.0) + ((parkingHours - 2) * 30.0);
    }
}

public class Parking_lab3b {
    public static void main(String[] args) {
        ParkingCharge pc; 
        System.out.println("ABHIRAAM BHAT - WA007");

        pc = new TwoWheeler("KA-01-AB-1234", 4);
        pc.displayParkingDetails();

        pc = new FourWheeler("KA-05-CD-5678", 5);
        pc.displayParkingDetails();
    }
}