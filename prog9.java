class box{
    double height;
    double width;
    double breadth;
    
    public box(double height,double width, double breadth ){
        this.height=height;
        this.width=width;
        this.breadth=breadth;
    }

    public double getVolume(){
        return height*width*breadth;
    }

    public double getArea(){
        return 2* (height*width + width*breadth + breadth*height);
    }
}

public class prog9 {
    public static void main(String[] args){
        box b1= new box(10,5,4);
        box b2=new box(6,6,6);

        System.out.println("Box 1-> Volume: " + b1.getVolume() + " Box1-> surface_area: "+ b1.getArea());
        System.out.println("Box 2-> Volume: " + b2.getVolume() + " Box2-> surface_area: "+ b2.getArea());

        //how many rooms required?
        double roomVolume = 1000.0;
        double totalVolume = (b1.getVolume()*5) + (b2.getVolume()*10);

        int rooms_required= (int) Math.ceil(totalVolume/roomVolume);
        System.out.println("total rooms required: "+ rooms_required);

    }
}