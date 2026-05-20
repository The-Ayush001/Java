package encapsulation_prob.encapsulation3;

public class Employee {
    private String name;
    private int age;
    private int salary;

     Employee(String name,int age,int salary){
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public String  getEmployeeDetails(){;
        return "Name: "+name+", Age: "+age+", salary: "+salary;
    }
    public void setEmployeeDetails(String name,int age,int salary){
        this.name = name;
        this.age = age;
        this.salary = salary;
    }
    // get/set name method.
    public String getName(){
         return name;
    }
    public void setName(String name){
         this.name = name;
    }
    // get/set age method.
    public int getAge(){
         return age;
    }
    public void setAge(int age){
         if(age > 0){
             this.age = age;
         } else{
             System.out.println("Invalid age");
         }
    }
    // get/set salary method.
    public int getSalary(){
         return salary;
    }
    public void setSalary(int salary){
         if(salary > 0){
             this.salary = salary;
         }else{
             System.out.println("Input invalid");
         }
    }

}
