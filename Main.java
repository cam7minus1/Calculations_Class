// welp I have to RUN THIS to make these 
// strange .classes to appear which allows me to
// run classes from other files like importing idk 
// prob cuz its vs code!

// javac *.java

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        Calculations calc = new Calculations();

        System.out.println("2+2 = " + calc.add(2,2));
    }
}