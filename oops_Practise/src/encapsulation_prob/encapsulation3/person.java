package encapsulation_prob.encapsulation3;

public class person {
    static void main() {
        Employee employee = new Employee("Ayush",19,150000);
        System.out.println(employee.getEmployeeDetails());

        employee.setEmployeeDetails("Suraj",21,4782);
        System.out.println(employee.getEmployeeDetails());

        employee.setName("Golu Kumar");
        System.out.println(employee.getName());
        employee.setAge(22);
        System.out.println(employee.getAge());
        employee.setSalary(150000);
        System.out.println(employee.getSalary());
    }
}
