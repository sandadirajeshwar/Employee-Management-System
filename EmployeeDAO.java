
import java.util.List;

public interface  EmployeeDAO {
    public boolean addEmployee(Employee e);
    public Employee getEmployeeById(int empId);
    public List<Employee> getAllEmployees();
    public boolean updateEmployee(Employee e);
    public boolean deleteEmployee(int empId);
}
