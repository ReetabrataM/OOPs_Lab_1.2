// Implement a class for a “Person”. Person has data members „age‟, ‟weight‟, „height‟, „dateOfBirth‟, 
// „address‟ with proper reader/write methods etc. Now create two subclasses “Employee” and 
// “Student”. Employee will have additional data member „salary‟, „dateOfJoining‟, „experience‟ etc. 
// Student has data members „roll‟, „listOfSubjects‟, their marks, and methods „calculateGrade‟.

import java.util.*;

class Person{
    private int age;
    private double weight;
    private double height;
    private String dateOfBirth;
    private String address;

    public Person(int age,double weight,double height,String dateOfBirth,String address){
        this.age=age;
        this.weight=weight;
        this.height=height;
        this.dateOfBirth=dateOfBirth;
        this.address=address;
    }

    public int getAge(){return age;}
    public double getWeight(){return weight;}
    public double getHeight(){return height;}
    public String getDateOfBirth(){return dateOfBirth;}
    public String getAddress(){return address;}

    public void setAge(int age){this.age=age;}
    public void setWeight(double weight){this.weight=weight;}
    public void setHeight(double height){this.height=height;}
    public void setDateOfBirth(String dateOfBirth){this.dateOfBirth=dateOfBirth;}
    public void setAddress(String address){this.address=address;}
}

class Employee extends Person{
    private int salary;
    private String dateOfJoining;
    private String experience;

    public Employee(int age,double weight,double height,String dateOfBirth,String address,int salary,String dateOfJoining,String experience){
        super(age,weight,height,dateOfBirth,address);
        this.salary=salary;
        this.dateOfJoining=dateOfJoining;
        this.experience=experience;
    }
    

    public int getSalary(){return salary;}
    public String getDateOfJoining(){return dateOfJoining;}
    public String getExperience(){return experience;}

    
    public void setSalary(int salary){this.salary=salary;}
    public void setDateOfJoining(String dateOfJoining){this.dateOfJoining=dateOfJoining;}
    public void setExperience(String experience){this.experience=experience;}

}

class Student extends Person{

    private int roll;
    private String[] listOfSubjects;
    private int[] marks;

    public Student(int age,double weight,double height,String dateOfBirth,String address,int roll,String[] listOfSubjects,int[] marks){
        super(age,weight,height,dateOfBirth,address);
        this.roll=roll;
        this.listOfSubjects=listOfSubjects;
        this.marks=marks;
    }

    public String calculateGrade(){
        String grade="";
        int totalMarks=0;
        for(int mark:marks){
            totalMarks+=mark;
        }
        double averageMarks=totalMarks/marks.length;
        if(averageMarks>=90) grade="A";
        else if(averageMarks>=80) grade="B";
        else if(averageMarks>=70) grade="C";
        else if(averageMarks>=60) grade="D";
        else grade="F";
        return grade;
    }

    public int getRoll(){return roll;}
    public String[] getListOfSubjects(){return listOfSubjects;}
    public int[] getMarks(){return marks;}

    public void setRoll(int roll){this.roll=roll;}
    public void setListOfSubjects(String[] listOfSubjects){this.listOfSubjects=listOfSubjects;}
    public void setMarks(int[] marks){this.marks=marks;}

}
//  Again 
// create two sub-classes “Technician” and “Professor” from Employee. Professor has data members 
// „courses‟, „listOfAdvisee‟ and their add/remove methods. Write a main function to demonstrate the 
// creation of objects pf different classes and their method calls. 


class Technician extends Employee{
    public Technician(int age,double weight,double height,String dateOfBirth,String address,int salary,String dateOfJoining,String experience){
        super(age,weight,height,dateOfBirth,address,salary,dateOfJoining,experience);
    }

    // getter and setter functions are inherited from Employee class
}

class Professor extends Employee{
    private String[] courses;
    private String[] listOfAdvisee;

    public Professor(int age,double weight,double height,String dateOfBirth,String address,int salary,String dateOfJoining,String experience,String[] courses,String[] listOfAdvisee){
        super(age,weight,height,dateOfBirth,address,salary,dateOfJoining,experience);
        this.courses=courses;
        this.listOfAdvisee=listOfAdvisee;
    }

    public void addAdvisee(String advisee){
        String[] newList=new String[listOfAdvisee.length+1];
        for(int i=0;i<listOfAdvisee.length;i++){
            newList[i]=listOfAdvisee[i];
        }
        newList[newList.length-1]=advisee;
        listOfAdvisee=newList;
    }

    public void removeAdvisee(String advisee){
        String[] newList=new String[listOfAdvisee.length-1];
        int index=0;
        for(int i=0;i<listOfAdvisee.length;i++){
            if(!listOfAdvisee[i].equals(advisee)){
                newList[index++]=listOfAdvisee[i];
            }
        }
        listOfAdvisee=newList;
    }

    public String[] getCourses(){return courses;}
    public String[] getListOfAdvisee(){return listOfAdvisee;}

    public void setCourses(String[] courses){this.courses=courses;}
    public void setListOfAdvisee(String[] listOfAdvisee){this.listOfAdvisee=listOfAdvisee;}

}

public class Ass21 {
    public static void main(String[] args) {
        Employee emp=new Employee(30,70.5,175.0,"01-01-1990","123 Street",50000,"01-01-2020","5 years");
        Student stu=new Student(20,60.0,165.0,"01-01-2000","456 Street",101,new String[]{"Math","Science"},new int[]{85,90});
        Technician tech=new Technician(25,65.0,170.0,"01-01-1995","789 Street",40000,"01-01-2018","3 years");
        Professor prof=new Professor(40,80.0,180.0,"01-01-1980","321 Street",70000,"01-01-2010","10 years",new String[]{"Computer Science"},new String[]{"Student1"});

        System.out.println("Employee Salary: "+emp.getSalary());
        System.out.println("Student Grade: "+stu.calculateGrade());
        System.out.println("Technician Experience: "+tech.getExperience());
        System.out.println("Professor Courses: "+Arrays.toString(prof.getCourses()));
    }
}


