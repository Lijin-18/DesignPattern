package AbstractFactoryPattern;

public class Main {
    static void main() {
        CarFactory car = new ElectricCarFactory();
        Motor motor = car.createMotor();
        EnergyStore energy = car.createEnergy();
        motor.rotate();
        energy.supplyFuel();
    }
}
