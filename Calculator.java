public class Calculator {
    // A simple method to add two numbers
    public int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        Calculator myCalc = new Calculator();
        int result = myCalc.add(5, 10);
        System.out.println("The sum of 5 and 10 is: " + result);
    }
}
