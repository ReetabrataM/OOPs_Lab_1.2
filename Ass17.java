import java.util.*;

class Employee{
    private String name;
    private int id;
    private String address;
    private int salary;

    public Employee(String name,int id,String address,int salary){
        this.name=name;
        this.id=id;
        this.address=address;
        this.salary=salary;
    }

    // reader methods
    public String getName(){
        return name;
    }
    public int getId(){
        return id;
    }
    public String getAddress(){
        return address;
    }
    public int getSalary(){
        return salary;
    }

    public double getAnnualSalary() {
        return this.salary * 12;
    }

    // writer methods
    public void setName(String name){ this.name=name;}
    public void setId(int id){this.id=id;}
    public void setAddress(String address){this.address=address;}
    public void setSalary(int salary){this.salary=salary;}
}

class Dept{
    private String name;
    private String location;
    private int yearOfEstablishment;

    private List<Employee> employees;

    public Dept(String name,String location ,int yearOfEstablishment ){
        this.name=name;
        this.location=location;
        this.yearOfEstablishment=yearOfEstablishment;
        this.employees =new ArrayList<>();
    }


    // add employee
    public void addEmployee(Employee employee){
        if(employee!=null){
            employees.add(employee);
             System.out.println("Added: " + employee.getName());
        }
    }

    // remove employee
    public boolean removeEmployee(int id){
        for(int i=0;i<employees.size();i++){
            if(employees.get(i).getId()==id){
                System.out.println("\nemployee with name as: "+ employees.get(i).getName() + "is removed. ");
                employees.remove(i);

                return false;
            }
        }
        System.out.println("employee with given id not found!!");
        return false;
    }

    // total annual salary of department 
    public double getTotalAnnualSalary(){
        double total=0.0;
        for(Employee employee: employees){
            total+=employee.getAnnualSalary();
        }
        return total;
    }
}

public class Ass17{
    public static void main(String[] args) {
        Dept department = new Dept("Information Technology", "SaltLake,Kolkata", 2010);

        Employee employee1 = new Employee("raju", 100, "india", 15000);
        Employee employee2 = new Employee("pinky", 101, "india", 25000);
        Employee employee3 = new Employee("sam", 102, "india", 45000);
        Employee employee4 = new Employee("derek", 103, "india", 45000);
        Employee employee5 = new Employee("pritha", 104, "india", 65000);
   
         
        // adding employees
        department.addEmployee(employee1);
        department.addEmployee(employee2);
        department.addEmployee(employee3);
        department.addEmployee(employee4);
        department.addEmployee(employee5);

        System.out.println("Total annual salary for department: " + department.getTotalAnnualSalary());
    }
}