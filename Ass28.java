// 1. Create the superclass  MathException IS A CHECKED EXCEPTION because it extends Exception. 
// This means that any method that could throw a MathException (or its subclasses) must declare that 
// fact with 'throws' in its method signature, and any code that calls such a method must handle or declare the exception as well.
class MathException extends Exception {
    public MathException(String message) {
        super(message);
    }
}

// 2. Create the subclasses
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

public class Ass28 {
    
    // HELPER METHOD: This satisfies the strict Java compiler.
    // By declaring that this method COULD throw any of these exceptions,
    // the compiler will allow us to write catch blocks for all of them.
    public static void triggerMathError() throws MathException, OverFlowException, UnderFlowException {
        // As per the assignment, we only actually throw OverFlowException
        throw new OverFlowException("Result exceeds maximum limit!");
    }

    // main must declare 'throws OverFlowException' because we are re-throwing it 
    // and passing it up the call stack in the first catch block.
    public static void main(String[] args) throws MathException {
        try {
            System.out.println("Attempting a dangerous math operation...");
            
            // Calling the method instead of throwing directly in the try block
            triggerMathError();
            
        } catch (OverFlowException e) {
            // FIRST catch block: Re-throwing the exception
            System.out.println("Caught OverFlowException in the first block.");
            
        } catch (UnderFlowException e) {
            // SECOND catch block
            System.out.println("Handled UnderFlowException: " + e.getMessage());
            
        } catch (MathException e) {
            // THIRD catch block
            System.out.println("Handled general MathException: " + e.getMessage());
            throw e;
        }
    }
}
