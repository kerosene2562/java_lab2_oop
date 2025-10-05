package model;

public class Operation {

    public static float addition(int... arr)
    {
        if (arr.length == 0) return 0;
        float sum = 0;
        for (int number : arr) {
            sum += number;
        }
        return sum;
    } 

    public static float subtraction(int... arr)
    {
        if (arr.length == 0) return 0;
        float sum = arr[0];
        for(int i = 1; i < arr.length; i++) {
            sum -= arr[i];
        }
        return sum;
    } 

    public static float multiplication(int... arr)
    {
        if (arr.length == 0) return 0;
        float multiply = 1;
        for (int number : arr) {
            multiply *= number;
        }
        return multiply;
    } 

    public static float division(int... arr)
    {
        if (arr.length == 0) return 0;
        float sum = arr[0];
        for(int i = 1; i < arr.length; i++) {
            if( arr[i] == 0 ) {
                System.out.println("Error: Division by zero");
                return 0;
            }
            sum /= arr[i];
        }
        return sum;
    } 
    
    public static float average(int... arr)
    {
        if (arr.length == 0) return 0;
        float sum = 0;
        for (int number : arr) {
            sum += number;
        }
        return (sum / arr.length);
    } 

    public static int maximum(int... arr)
    {
        if (arr.length == 0) throw new IllegalArgumentException("Array is empty");
        int max = arr[0];
        for (int number : arr) {
            if( max < number ) 
                max = number;
        }
        return max;
    } 
    
    public static int minimum(int... arr)
    {
        if (arr.length == 0) throw new IllegalArgumentException("Array is empty");
        int min = arr[0];
        for (int number : arr) {
            if( min > number ) 
                min = number;
        }
        return min;
    }
}
