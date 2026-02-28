public class Main {
    public static void main(String[] args) {
        // Create an 'instance' of your Calculator class
        Calculator myCalc = new Calculator();
        
        // Use the 'add' method from the other file
        int sum = myCalc.add(10, 25);
        
        System.out.println("Hello! Main is now talking to Calculator.");
        System.out.println("The result of the calculation is: " + sum);
    }
}
