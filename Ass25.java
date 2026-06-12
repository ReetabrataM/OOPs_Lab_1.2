public class Ass25 {
    public static void main(String[] args) {
        System.out.println("Program started...\n");
        
        try {

            int x = 0;
            System.out.println("Attempting division by zero...");
            
            int y = 3 / x; 
            
            // not executed if an exception is thrown
            System.out.println("Result is: " + y); 
            
        } catch (ArithmeticException e) {
            // The catch block handles the specific exception thrown by the try block
            System.out.println("--- Exception Caught ---");
            
            // Printing the exact origin of the exception
            System.out.println("\n--- Origin of the Exception ---");
            StackTraceElement[] stackTrace = e.getStackTrace();
            if (stackTrace.length > 0) {
                System.out.println("File: " + stackTrace[0].getFileName());
                System.out.println("Class: " + stackTrace[0].getClassName());
                System.out.println("Method: " + stackTrace[0].getMethodName());
                System.out.println("Line Number: " + stackTrace[0].getLineNumber());
            }
        }
        
        System.out.println("\nProgram continues executing normally after the catch block.");
    }
} 
