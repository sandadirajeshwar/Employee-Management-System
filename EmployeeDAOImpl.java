
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAOImpl implements EmployeeDAO {
    
    @Override
    public boolean addEmployee(Employee e){
        String query = "INSERT INTO employees(empId, name, email, phone, department, salary, city) VALUES(?, ? ,?, ?, ?, ?, ?)";
        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, e.getEmpId());
            preparedStatement.setString(2, e.getName());
            preparedStatement.setString(3, e.getEmail());
            preparedStatement.setString(4, e.getPhone());
            preparedStatement.setString(5, e.getDepartment());
            preparedStatement.setDouble(6, e.getSalary());
            preparedStatement.setString(7, e.getCity());
            int affectedRows = preparedStatement.executeUpdate();
            if(affectedRows>0){
                return true;
            }else{
                return false;
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    @Override
    public Employee getEmployeeById(int empId){
        String query = "SELECT * FROM employees WHERE empId = ?";
        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, empId);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                int id = resultSet.getInt("empId");
                String name = resultSet.getString("name");
                String email = resultSet.getString("email");
                String phone = resultSet.getString("phone");
                String department = resultSet.getString("department");
                double salary = resultSet.getDouble("salary");
                String city = resultSet.getString("city");
                return new Employee(id, name, email, phone, department, salary, city);
            }else{
                return null;
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Employee> getAllEmployees(){
        List<Employee> list = new ArrayList<>();
        String query = "SELECT * FROM employees";
         try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                int id = resultSet.getInt("empId");
                String name = resultSet.getString("name");
                String email = resultSet.getString("email");
                String phone = resultSet.getString("phone");
                String department = resultSet.getString("department");
                double salary = resultSet.getDouble("salary");
                String city = resultSet.getString("city");
                Employee e = new Employee(id, name, email, phone, department, salary, city);
                list.add(e);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean updateEmployee(Employee e){
        String query = "UPDATE employees SET name = ?, email = ?, phone = ?, department = ?, salary = ?, city = ? WHERE empId = ?";
        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            
            preparedStatement.setString(1, e.getName());
            preparedStatement.setString(2, e.getEmail());
            preparedStatement.setString(3, e.getPhone());
            preparedStatement.setString(4, e.getDepartment());
            preparedStatement.setDouble(5, e.getSalary());
            preparedStatement.setString(6, e.getCity());
            preparedStatement.setInt(7, e.getEmpId());

            int affectedRows = preparedStatement.executeUpdate();
            if(affectedRows>0){
                return true;
            }else{
                return false;
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteEmployee(int empId){
        String query = "DELETE FROM employees WHERE empId = ?";
        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, empId);
            int affectedRows = preparedStatement.executeUpdate();
            if(affectedRows>0){
                return true;
            }else{
                return false;
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }
    
}
