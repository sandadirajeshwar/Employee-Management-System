
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while(true){
            System.out.println("WELCOME EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employee by ID");
            System.out.println("3. View All Employees");
            System.out.println("4. Update the Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    System.out.print("Enter Employee ID: ");
                    int eid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter dep: ");
                    String department = sc.nextLine();

                    System.out.print("Enter salary: ");
                    double salary = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter city: ");
                    String city = sc.nextLine();

                    Employee e = new Employee(eid, name, email, phone, department, salary, city);
                    boolean added = service.addEmployee(e);
                    if(added){
                        System.out.println("Successfull");      
                    }else{
                        System.out.println("Fail");
                    }
                    break;
                case 2:
                    System.out.print("Enter id: ");
                    int vid = sc.nextInt();
                    sc.nextLine();

                    Employee emp = service.getEmployeeById(vid);
                    if(emp!=null){
                        System.out.println(emp);
                    }else{
                        System.out.println("Employee Not found");
                    }
                    break;
                case 3:
                    List<Employee> list = service.getAllEmployees();
                    if(list.isEmpty()){
                        System.out.println("Not available");
                    }else{
                        for(Employee el: list){
                            System.out.println(el);
                        }
                    }
                    break;
                case 4:
                    System.out.print("Enter Employee ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String uname = sc.nextLine();

                    System.out.print("Enter email: ");
                    String uemail = sc.nextLine();

                    System.out.print("Enter phone: ");
                    String uphone = sc.nextLine();

                    System.out.print("Enter dep: ");
                    String udepartment = sc.nextLine();

                    System.out.print("Enter salary: ");
                    double usalary = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter city: ");
                    String ucity = sc.nextLine();

                    Employee ue = new Employee(uid, uname, uemail, uphone, udepartment, usalary, ucity);  
                    boolean updated = service.updateEmployee(ue);
                    if(updated){
                        System.out.println("Successfully updated");
                    }else{
                        System.out.println("Failed to update");
                    }

                    break;
                case 5:
                    System.out.print("Enter id: ");
                    int did = sc.nextInt();
                    sc.nextLine(); 

                    if(service.deleteEmployee(did)){
                        System.out.println("Deleted");
                    }else{
                        System.out.println("Failed to delete");
                    }
                    break;
                case 6:
                    System.out.println("Thanku for Using");
                    sc.close();
                    return;
                default:
                    System.out.println("Enter valid choice");    
            }
        }
    }
}
