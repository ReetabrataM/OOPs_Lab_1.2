class Stack{
	private int[] arr;
	private int top;
	private int capacity;
	public Stack(int size){
		arr=new int[size];
		capacity=size;
		top=-1;
	}
	public void push(int value){
		if(top==capacity-1){
			System.out.println("Stack Overflow");
			return;
		}
	arr[++top]=value;
	}
	public int pop(){
		if(top==-1){
			System.out.println("Underflow");
			return -1;
		}
	return arr[top--];
	}
	public void print(){
		if(top==-1){
			System.out.println("Stack empty");
			return;}
		for(int i=top; i>=0; i--){
			System.out.print(arr[i]+ " ");
			}
		System.out.println();
		
	}
	public static void main(String[] args){
		Stack myStack=new Stack(10);
		myStack.push(2);
		myStack.push(7);
		myStack.push(11);
		myStack.push(17);
		myStack.pop();
		myStack.pop();
		myStack.print();
	}
}
