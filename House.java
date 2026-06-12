class Room{
	double width; double  breadth;
	Room(double w, double b){
		this.width=w;
		this.breadth=b;
	}
	double area(){
		return width*breadth;
	}
}
public class House{
	public static void main(String[] args){
		Room bedroom1=new Room(12.0, 15.0);
		Room bedroom2= new Room(11.0,14.0);
		Room drawingroom= new Room(7.0, 5.0);
		Room kitchen=new Room(11.0, 17.0);
		
		double total_area=bedroom1.area()+bedroom2.area()+drawingroom.area()+kitchen.area();
		System.out.println("Total area is " + total_area);
	}
}

