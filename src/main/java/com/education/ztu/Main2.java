import model.Location;

import model.Operation;

public class Main2 {
    public static void main(String[] args) {
        System.out.println("addition: "+Operation.addition(1, 2, 3));
        System.out.println("subtraction: "+Operation.subtraction(5, 3, 1));
        System.out.println("multiplication: "+Operation.multiplication(2, 4, 3));
        System.out.println("division: "+Operation.division(10, 2, 5));
        System.out.println("average: "+Operation.average(1, 2, 3, 4, 5));
        System.out.println("maximum: "+Operation.maximum(1, 5, 3, 9, 2));
        System.out.println("minimum: "+Operation.minimum(1, 5, 3, 9, 2));

        System.out.println("Locations:");
        for (Location loc : Location.values()) {
            System.out.println(loc);
        }
    }
}
