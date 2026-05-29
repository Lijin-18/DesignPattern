package AbstractFactoryPattern;

public interface Motor {
    void rotate();
}

class electricMotor implements Motor{

    @Override
    public void rotate() {
        System.out.println("Motor is running");
    }
}

class gasEngine implements Motor{

    @Override
    public void rotate() {
        System.out.println("Engine is running");
    }
}