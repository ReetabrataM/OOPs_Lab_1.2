class Box{
	double height, width, breadth;
	Box(double h,double w, double b){
		this.height=h;
		this.width=w;
		this.breadth=b;
	}
	double getVolume(){
		return (height*width*breadth);
	}
	double getArea(){
		return (breadth*width);
	}
}
public class Nine{
	public static void main(String[]args){
	Box Room1=new Box(5.0,7.0, 9.0);
	Box Room2=new Box(8.0,6.0, 11.0);
	double volume1=Room1.getVolume();
	double area2=Room2.getArea();
	System.out.println("Volume of 1 is" + volume1);
	System.out.println("Area of 2 is"+ area2);
}
}

