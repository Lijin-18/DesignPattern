package AbstractFactoryPattern;

public class GasCarFactory implements CarFactory{

    @Override
    public Motor createMotor() {
        return new gasEngine();
    }

    @Override
    public EnergyStore createEnergy() {
        return new FuelTank();
    }
}
