public // 1. The Superclass
class MathException extends Exception {
    public MathException(String message) {
        super(message);
    }
}

// 2. The Subclasses
class OverFlowException extends MathException {
    public OverFlowException(String message) {
        super(message);
    }
}

class UnderFlowException extends MathException {
    public UnderFlowException(String message) {
        super(message);
    }
}

// 3. The Main Execution Class
public class Ass29{
    public static void main(String[] args) {
        
        // Instantiate and initialize the integer variable
        int value = 150; 
        
        try {
            System.out.println("Evaluating the number: " + value);
            
            // Logic to determine which exception is thrown
            if (value > 100) {
                throw new OverFlowException("The value " + value + " is too high!");
            } else {
                throw new UnderFlowException("The value " + value + " is too low!");
            }
            
        } catch (OverFlowException e) {
            // Catches values > 100
            System.out.println("Caught OverFlowException: " + e.getMessage());
            
        } catch (UnderFlowException e) {
            // Catches values <= 100
            System.out.println("Caught UnderFlowException: " + e.getMessage());
            
        } catch (MathException e) {
            // Fallback for any other MathExceptions
            System.out.println("Caught general MathException: " + e.getMessage());
        }
        
        System.out.println("Program execution completed safely.");
    }
} {
    
}
