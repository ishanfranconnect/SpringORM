package spr.orm;
import java.util.List;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.transaction.annotation.Transactional;

public class EmployeeDao {

    private HibernateTemplate hibtemplate;
    public void setHibtemplate(HibernateTemplate hibtemplate){
        this.hibtemplate=hibtemplate;
    }
    public HibernateTemplate getHibtemplate(){
        return hibtemplate;
    }

    @Transactional
    public int insert(Employee employee){
        Integer i=(Integer) this.hibtemplate.save(employee);
        return i;
    }

    // for getting single data from db
    public Employee getEmp(int Emp_id){
        Employee employee=this.hibtemplate.get(Employee.class, Emp_id);
        return employee;
    }

    // for getting all the data from db
    public List<Employee> getAllData(){
        List<Employee> loadAll=this.hibtemplate.loadAll(Employee.class);
        return loadAll;
    }

    // deleting the data from db
    @Transactional
    public void delete(int Emp_id){
        Employee employee=this.hibtemplate.get(Employee.class, Emp_id);
        this.hibtemplate.delete(employee);
    }

}
