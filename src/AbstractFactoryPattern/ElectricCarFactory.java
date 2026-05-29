package AbstractFactoryPattern;

public class ElectricCarFactory implements CarFactory{

    @Override
    public Motor createMotor() {
        return new electricMotor();
    }

    @Override
    public EnergyStore createEnergy() {
        return new BatteryPack();
    }
}
