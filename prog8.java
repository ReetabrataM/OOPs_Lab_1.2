// program 8

class Room{
    double width;
    double breadth;

    public Room(double width,double breadth){
        this.width=width;
        this.breadth=breadth;
    }

    public double getArea(){
        return width*breadth;
    }
}

public class prog8{
    public static void main(String[] args){
        // initialising the reference variables 

        Room bedroom1= new Room(12.0,10.0);
        Room bedroom2= new Room(11.0, 10.0);

        Room drawingroom = new Room(15.0, 12.0);
        Room kitchen = new Room(8.0, 10.0);

        double total= bedroom1.getArea() + bedroom2.getArea() +
                drawingroom.getArea() + 
                kitchen.getArea();
                
        System.out.println("the details are: ");
        System.out.println("bedroom1 area: " + bedroom1.getArea());
        System.out.println("bedroom2 area: " + bedroom2.getArea());
        System.out.println("drawingroom area: " + drawingroom.getArea());
        System.out.println("kitchen area: " + kitchen.getArea());

        System.out.println("total area: " + total);
    }
}


