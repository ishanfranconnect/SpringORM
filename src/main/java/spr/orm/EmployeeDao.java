package spr.orm;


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
}
