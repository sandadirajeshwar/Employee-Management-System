import java.util.List;

public class EmployeeService {
    private EmployeeDAOImpl dao = new EmployeeDAOImpl();

    public boolean addEmployee(Employee e){
        if (e == null) return false;
        if (e.getEmpId() <= 0) return false;
        if (e.getName() == null || e.getName().trim().isEmpty()) return false;
        if (e.getSalary() <= 0) return false;
        return dao.addEmployee(e);
    }

     public Employee getEmployeeById(int empId) {

        if (empId <= 0) return null;

        return dao.getEmployeeById(empId);
    }

     public List<Employee> getAllEmployees() {

        return dao.getAllEmployees();
    }

    public boolean updateEmployee(Employee e) {
        if (e == null) return false;
        if (e.getEmpId() <= 0) return false;
        if (e.getName() == null || e.getName().trim().isEmpty()) return false;
        if (e.getSalary() <= 0) return false;

        return dao.updateEmployee(e);
    }

    public boolean deleteEmployee(int empId) {
        if (empId <= 0) return false;

        return dao.deleteEmployee(empId);
    }

}
