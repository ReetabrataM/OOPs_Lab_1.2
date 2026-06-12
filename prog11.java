class student{
    private String name;
    private int rollno;
    private double[] marks= new double[3];


    public student(String name, int rollno, double m1, double m2, double m3){
        this.name = name;
        this.rollno = rollno;
        this.marks[0] = m1;
        this.marks[1] = m2;
        this.marks[2] = m3;
    }

    public double total(){
        return marks[0]+marks[1]+marks[2];
    }

    public double average(){
        return total()/3;
    }

    public void display(){
        System.out.println("Name: "+ name);
        System.out.println("Roll No: "+ rollno);
        System.out.println("Marks: "+ marks[0]+", "+ marks[1]+", "+ marks[2]);
        System.out.println("Total: "+ total());
        System.out.println("Average: "+ average());
    }

}

public class prog11 {
    public static void main(String[] args) {
        student[] students = new student[4];
        students[0] = new student("Alice", 1, 85.5, 90.0, 78.5);
        students[1] = new student("Bob", 2, 92.0, 88.5, 91.0);
        students[2] = new student("Charlie", 3, 76.5, 82.0, 85.5);
        students[3] = new student("David", 4, 88.0, 94.5, 89.0);

        for(student s: students){
            s.display();
            System.out.println();
        }
    }

}
