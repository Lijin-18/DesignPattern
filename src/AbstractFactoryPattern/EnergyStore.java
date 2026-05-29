package AbstractFactoryPattern;

public interface EnergyStore {
    void supplyFuel();
}

class FuelTank implements  EnergyStore{

    @Override
    public void supplyFuel() {
        System.out.println("Petrol is full");
    }
}

class BatteryPack implements  EnergyStore{

    @Override
    public void supplyFuel() {
        System.out.println("Battery is full");
    }
}