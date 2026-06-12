public class Ass27 {

    // Note: We must add 'throws Exception' to main because we are re-throwing a 
    // general Exception in the second catch block.
    public static void main(String[] args) throws Exception {
        
        int[] numbers = new int[10];

        try {
            System.out.println("Attempting to assign a value to index 15...");
            numbers[15] = 42; 
            
        } catch (ArrayIndexOutOfBoundsException e) {
            // First catch block: Specific Exception
            System.out.println("\n--- Caught ArrayIndexOutOfBoundsException ---");
            System.out.println("Finding the origin recursively:");
            printOriginRecursively(e);  
        } catch (Exception e) {
            // Second catch block: General Exception
            System.out.println("\n--- Caught general Exception ---");
            System.out.println("Re-throwing the exception...");
            throw e; // This re-throws the exact exception that was caught
        }
    }

    // the recursive method keeps calling until the root cause is reached and then as getClasuse is null
    // the if block is executed and the origin of the exception is printed. If there is a cause, it continues to call itself with the cause until it reaches the root cause.
    public static void printOriginRecursively(Throwable throwable) {
        // Base case: If there is no underlying cause, this IS the origin.
        if (throwable.getCause() == null) {
            System.out.println("Root Origin Exception: " + throwable.getClass().getSimpleName());
            
            // Print the exact file and line number where it happened
            if (throwable.getStackTrace().length > 0) {
                System.out.println("Originating at: " + throwable.getStackTrace()[0].toString());
            }
            return;
        }
        
        // Recursive step: If there is a cause, pass that cause back into this method
        printOriginRecursively(throwable.getCause());
    }
}