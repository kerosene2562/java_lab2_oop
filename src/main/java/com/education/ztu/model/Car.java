package model;

public class Car {

    private String brand;
    private Engine engine;
    private float speed = 0;

    public Car(String brand)
    {
        this.brand = brand;
    }

    public boolean engineIsRunning()
    {
        return engine.isEngineWorks();
    }

    public String getBrand()
    {
        return this.brand;
    }

    public void setBrand(String brand)
    {
        this.brand = brand;
    }

    public void excelerate()
    {
        if(this.speed >= 130)
        {
            System.out.print("you have maximum speed!");
            return;
        }
        this.speed += 10;
    }

    public void reduceSpeed()
    {
        if(this.speed <= 20)
        {
            this.speed = 0;
            System.out.print("the car is stopped!");
            return;
        }
        this.speed -= 20;
    }

    public float getCurrentSpeed()
    {
        return this.speed;
    }

    public class Engine {
    
    private boolean engineWorks;

    public Engine()
    {
        this.engineWorks = false;
    }
    
    public void startEngine()
    {
        if(isEngineWorks())
        {
            System.out.println("You can`t start the engine again");
            return;
        }
        this.engineWorks = true;
    }

    public void stopEngine()
    {
        if(!isEngineWorks())
        {
            System.out.println("You can`t stop an engine that isn't running");
            return;
        }
        this.engineWorks = false;
    }

    public boolean isEngineWorks()
    {
        return this.engineWorks;
    }
}

}
