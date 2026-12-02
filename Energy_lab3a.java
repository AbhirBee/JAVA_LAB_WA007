abstract class EnergySource {
    int sourceId;
    String sourceName;
    double energyGenerated; // in kWh

    EnergySource(int sourceId, String sourceName, double energyGenerated) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    abstract double calculateEfficiency();

    void displayDetails() {
        System.out.println("ID: " + sourceId + " | Name: " + sourceName +
                           " | Generated: " + energyGenerated + " kWh" +
                           " | Efficiency: " + String.format("%.2f", calculateEfficiency()) + "%");
    }
}

class SolarEnergy extends EnergySource {
    SolarEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    @Override
    double calculateEfficiency() {
        return (energyGenerated / 5000.0) * 100.0;
    }
}

class WindEnergy extends EnergySource {
    WindEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    @Override
    double calculateEfficiency() {
        return (energyGenerated / 8000.0) * 100.0;
    }
}

public class Energy_lab3a {
    public static void main(String[] args) {
        EnergySource source; 
        System.out.println("ABHIRAAM BHAT - WA007");

        source = new SolarEnergy(1, "Rooftop Solar Grid", 3750.0);
        source.displayDetails(); 
        source = new WindEnergy(2, "Coastal Wind Farm", 6000.0);
        source.displayDetails();
    }
}