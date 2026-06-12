import java.util.*;

class Student{
    private String name;
    private int rollno;
    private String[] subjectNames;

    public Student(String name,int  rollno,String[] subjectNames){
        this.name=name;
        this.rollno=rollno;
        this.subjectNames=subjectNames;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getRollno() {
        return rollno;
    }

    public String[] getSubjectNames() {
        return subjectNames;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public void setSubjectNames(String[] subjectNames) {
        this.subjectNames = subjectNames;
    }
}



class TabulationSheet{
    private String subjectName;

    private Map<Integer,Integer> studentMArks;

    public TabulationSheet(String subjectName){
        this.subjectName=subjectName;
        this.studentMArks= new HashMap<>();
    }

    public void addMarks(int rollNumber,int marks){
        studentMArks.put(rollNumber, marks);
    }
    public String getSubjectName() {
        return subjectName;
    }
}

// Implement a class “MarkSheet”. A mark sheet contains marks of all subjects for a particular student. 
// This class should have a method to add name of a student and marks in each subject. Write a “main” 
// function to create three “Student” objects, Five “Tabulationsheet” objects for Five subjects and three 
// “Marksheet” object for three students. Print the mark sheets. 


class MarkSheet{
    private String studentName;

    private Map<String,Integer> subjectMarks;

    public MarkSheet(){
        this.subjectMarks = new HashMap<>();
    }

    public void setStudentName(String studentName){
        this.studentName=studentName;
    }

    public void addMarks(String subjectName,int marks){
        subjectMarks.put(subjectName,marks);
    }


    public void displayMarkSheet(){
        System.out.println("Mark Sheet for: " + studentName);
        for(Map.Entry<String,Integer> entry : subjectMarks.entrySet()){
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        System.out.println("-------------------------");    
    }
}


public class Ass18{
    public static void main(String[] args){
        String[] subjects = {"Data Structures", "Algorithms", "Operating Systems", "Databases", "Computer Networks"};

        Student student1= new Student("Alice", 1, subjects);
        Student student2= new Student("Alex", 2, subjects);
        Student student3= new Student("Mica", 3, subjects);

        TabulationSheet tabDSA = new TabulationSheet(subjects[0]);
        TabulationSheet tabAlgo = new TabulationSheet(subjects[1]);
        TabulationSheet tabOS = new TabulationSheet(subjects[2]);
        TabulationSheet tabDB = new TabulationSheet(subjects[3]);
        TabulationSheet tabCN = new TabulationSheet(subjects[4]);

        
        tabDSA.addMarks(student1.getRollno(), 88);
        tabDSA.addMarks(student2.getRollno(), 75);
        tabDSA.addMarks(student3.getRollno(), 92);

        tabAlgo.addMarks(student1.getRollno(), 90);
        tabAlgo.addMarks(student2.getRollno(), 82);
        tabAlgo.addMarks(student3.getRollno(), 85);

        tabOS.addMarks(student1.getRollno(), 78);
        tabOS.addMarks(student2.getRollno(), 88);
        tabOS.addMarks(student3.getRollno(), 79);

        tabDB.addMarks(student1.getRollno(), 95);
        tabDB.addMarks(student2.getRollno(), 91);
        tabDB.addMarks(student3.getRollno(), 89);

        tabCN.addMarks(student1.getRollno(), 84);
        tabCN.addMarks(student2.getRollno(), 76);
        tabCN.addMarks(student3.getRollno(), 94);

        
        MarkSheet markSheet1 = new MarkSheet();
        markSheet1.setStudentName(student1.getName());
        markSheet1.addMarks(subjects[0], 88);
        markSheet1.addMarks(subjects[1], 90);
        markSheet1.addMarks(subjects[2], 78);
        markSheet1.addMarks(subjects[3], 95);
        markSheet1.addMarks(subjects[4], 84);
        markSheet1.displayMarkSheet();

        MarkSheet markSheet2 = new MarkSheet();
        markSheet2.setStudentName(student2.getName());
        markSheet2.addMarks(subjects[0], 75);
        markSheet2.addMarks(subjects[1], 82);
        markSheet2.addMarks(subjects[2], 88);
        markSheet2.addMarks(subjects[3], 91);
        markSheet2.addMarks(subjects[4], 76);
        markSheet2.displayMarkSheet();
    

        MarkSheet markSheet3 = new MarkSheet();
        markSheet3.setStudentName(student3.getName());
        markSheet3.addMarks(subjects[0], 92);
        markSheet3.addMarks(subjects[1], 85);
        markSheet3.addMarks(subjects[2], 79);
        markSheet3.addMarks(subjects[3], 89);
        markSheet3.addMarks(subjects[4], 94);
        markSheet3.displayMarkSheet();
    }
}


