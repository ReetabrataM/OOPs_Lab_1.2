public class Ass26 {
    public static void main(String[] args) {
        // Create an array of 10 integers. 
        // Valid indices will be 0 through 9.
        int[] numbers = new int[10];

        try {
            // Attempt to assign a value to index 15
            System.out.println("Attempting to assign a value to index 15...");
            numbers[15] = 50; 
            
            // This line will not execute if an exception is thrown above
            System.out.println("Assignment successful!"); 
        } catch (ArrayIndexOutOfBoundsException e) {
            // Catch the specific exception thrown by invalid array access
            System.out.println("Error: Cannot assign value. The index is outside the array's bounds.");
            System.out.println("Exception message: " + e.getMessage());
        }
    }
}