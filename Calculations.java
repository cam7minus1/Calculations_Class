
public class Calculations {

    public Calculations() {
        // Default constructor
        System.out.println("Inside Calculations Constructor");
    }

    public int add(int a, int b){
        return a + b;
    }

    public int subtract(int a, int b){
        return a - b;
    }

    public int multiply(int a, int b){
        return a * b;
    }

    public int divide(int a, int b){
        if(b == 0){
            throw new IllegalArgumentException("Division by zero is not allowed.");
        }
        return a / b;
    }

    public int exponential(int base, int exponent){
        int result = 1;
        for(int i = 0; i < exponent; i++){
            result *= base;
        }
        return result;
    }

}