class student{
    private String name;
    private int rollno;

    public student(String name, int rollno) {
        this.name = name;
        this.rollno = rollno;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getRollno() {
        return rollno;
    }
    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

}


public class prog12 {
    public static void main(String[] args) {
        student student1 = new student("Samriddha Marick", 123);
        student student2 = new student("John Doe", 456);

        // using accessor to print user data
        System.out.println("--- Student 1 Details ---");
        System.out.println("Name: " + student1.getName());
        System.out.println("Roll Number: " + student1.getRollno());

        System.out.println("--- Student 2 Details ---");
        System.out.println("Name: " + student2.getName());
        System.out.println("Roll Number: " + student2.getRollno());

        // change data using mutator

        student1.setName("anuj jain");
        student1.setRollno(789);
        // updated data
        System.out.println("--- Updated Student 1 Details ---");
        System.out.println("Name: " + student1.getName());
        System.out.println("Roll Number: " + student1.getRollno());
    }
}
