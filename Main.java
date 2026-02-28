public class Main {
    public static void main(String[] args) {
        Calculator myCalc = new Calculator();
        
        System.out.println("--- My GitHub Calculator ---");
        System.out.println("Addition (10 + 5): " + myCalc.add(10, 5));
        System.out.println("Subtraction (20 - 8): " + myCalc.subtract(20, 8));
        System.out.println("Multiplication (4 * 7): " + myCalc.multiply(4, 7));
        System.out.println("Division (10 / 3): " + myCalc.divide(10, 3));
    }
}
