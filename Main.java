import java.util.*;
//Addition
public class Main{
    public static void main(String[] args){
        EmployeeManagement Em = new EmployeeManagement();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("1. addEmployee");
            System.out.println("2. viewEmployee");
            System.out.println("3.updat");
            System.out.println("4. deletee");
            System.out.println("5. exit");
            System.out.println("enter  your choice");
            choice = sc.nextInt();
            
            switch(choice){
              case 1:
                Em.addEmployee();
                break;
              case 2:
                Em.viewEmployees();
                break;
              case 3:
                Em.update();
                break;
              case 4:
                Em.delete();
                break;
              case 5:
                System.out.println("exit");
                break;
              default :
                System.out.println("invalid choice");
            }
        }
        while(choice != 5);
    }
}