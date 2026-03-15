package spr.orm;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext ac=new ClassPathXmlApplicationContext("hello.xml");
        EmployeeDao bean=ac.getBean("edao",EmployeeDao.class);
        
        Employee employee=new Employee();
        employee.setEmp_id(2);
        employee.setEmp_name("Ishita Anand");
        employee.setEmp_City("Muzaffarpur");

        int result=bean.insert(employee);
        System.out.println(result+"successfully data is to saved in the database");
    };
}

