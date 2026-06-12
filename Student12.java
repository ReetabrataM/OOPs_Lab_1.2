public class Student12{
private String name;
private double cgpa;
public Student12(String name, double cgpa){
this.name=name;
this.cgpa=cgpa;
}
public String getName(){
return name;
}
public double getCgpa(){
return cgpa;
}
public void changeName(String name){
this.name=name;

}
public void changeCgpa(double cgpa){
this.cgpa=cgpa;
}
public void main(String args[]){
Student12 s1= new Student12("Ram", 9.0);
Student12 s2= new Student12("Shyam", 9.5);
String check1=s1.getName();
double check2=s1.getCgpa();
s2.changeName("Reet");
String check3=s2.getName();
}
}

