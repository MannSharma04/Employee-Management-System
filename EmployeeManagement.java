import java.util.*;
public class EmployeeManagement{
    ArrayList<Employee> Employees = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    public void addEmployee(){
        System.out.println("enter name");
        String Name = sc.nextLine();
        sc.nextLine();
        System.out.println("enter id");
        int Id = sc.nextInt();
        sc.nextLine();
        sc.nextLine();
        System.out.println("enter department");
        String Department = sc.nextLine();
        sc.nextLine();
        System.out.println("enter salary");
        int Salary = sc.nextInt();
        sc.nextLine();
        Employee e = new Employee(Name,Id,Department,Salary);
        Employees.add(e);
    }
    public void viewEmployees(){
        for(int i=0;i<Employees.size();i++){
            Employee E = Employees.get(i);
            System.out.println(E.getName()+ " " +E.getId()+ " " +E.getDepartment()+ " " +E.getSalary());
            sc.nextLine();
        }
    }
    public void update(){
        System.out.println("enter id you want to update");
        int Id = sc.nextInt();
        for(int i =0;i<Employees.size();i++){
            Employee E = Employees.get(i);
            if(E.getId() == Id){
            System.out.println("enter new name");
            String name = sc.nextLine();
            sc.nextLine();
            sc.nextLine();
            System.out.println("enter department");
            String Department = sc.nextLine();
            sc.nextLine();
            System.out.println("enter salary");
            int Salary = sc.nextInt();
            sc.nextLine();
            }
            else{
                System.out.println("incorrect id");
                sc.nextLine();
                
            }
        }
        System.out.println("update successfully");
        sc.nextLine();
    } 
    public void delete(){
        System.out.println("enter id you want to delete");
        int Id = sc.nextInt();
        for(int i=0;i<Employees.size();i++){
            Employee E = Employees.get(i);
            if(E.getId() == Id){
                Employees.remove(i);
            }
            else{
                System.out.println("wrong id");
                sc.nextLine();
            }
        }
        System.out.println("delete successfully");
    }
}