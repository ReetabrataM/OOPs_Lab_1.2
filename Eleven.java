class Student{
	private String name;
	private int rollno;
	private double m1,m2,m3;
	private double total;
	private double average;

	public Student(String name, int rollno, double m1, double m2, double m3){
		this.name=name;
		this.rollno=rollno;
		this.m1=m1;
		this.m2=m2;
this.m3=m3;
		compute();
}
public void compute(){
	this.total=m1+m2+m3;
	this.average=this.total/3.0;
}
public void display(){
	System.out.printf("%-12s | %-8s | %-8s | %-8s\n", name, rollno, total, average);
}
}
public class Eleven{
	public static void main(String[] args){
	Student[] students={new Student("Ram", 101, 85.0,90.0,78.0), new Student("Shyam",102, 85.0, 65.0, 100.0), new Student("Hari",103, 99.0, 99.0, 95.0), new Student("Lokesh",104, 84.0,89.0,20.0)};
for(Student s:students)
s.display();
}
}
