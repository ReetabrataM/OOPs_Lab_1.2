
class stack{
    private int[] stackarray;
    private int top;
    private int max_size;


    public stack(int size){
        this.max_size=size;
        this.stackarray=new int[max_size];
        this.top= -1;
    }


    // push 
    public void push(int value){
        if(top == max_size-1){
            System.out.println("Stack Overflow! Cannot push "+ value);
        }else{
            stackarray[++top]=value;
        }
    }

    // pop
    public int pop(){
        if(top==-1){
            System.out.println("Stack is empty(underflow!) ");
            return -1;
        }else{
            return stackarray[top--];
        }
    }

    // print stack
    public void print(){
        if (top == -1){
            System.err.println("Stack us empty: ");
            return;
        }
        System.err.print("stack top to bottom: ");
        for(int i=top;i>=0;i--){
            System.err.print(stackarray[i] + " ");
        }
        System.out.println();
    }
}


public class prog10 {
    public static void main(String[] args) {
        // Create a stack to hold maximum of 10 integers
        stack myStack = new stack(10);

        // Push the numbers 10, 20, 30, 15, 9
        System.out.println("Pushing: 10, 20, 30, 15, 9");
        myStack.push(10);
        myStack.push(20);
        myStack.push(30);
        myStack.push(15);
        myStack.push(9);

        // Print the stack
        myStack.print();

        // Pop thrice
        System.out.println("Popping three times: ");
        myStack.pop();
        myStack.pop();
        myStack.pop();

        // Print the stack again
        myStack.print();
    }
}
