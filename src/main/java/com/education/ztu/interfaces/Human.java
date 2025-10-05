package interfaces;

public interface Human {
    public abstract void sayAge();
    public abstract void sayName();
    public abstract void sayGender();
    public abstract void sayLocation();
    default void whoIAm()
    {
        System.out.println("I am human");
    }
    public String fullInfo = "";
}
