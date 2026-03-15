package spr.orm;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext ac=new ClassPathXmlApplicationContext("hello.xml");
        EmployeeDao bean=ac.getBean("edao",EmployeeDao.class);
        
        Employee employee=new Employee();
        employee.setEmp_id(1);
        employee.setEmp_name("Ishan Anand");
        employee.setEmp_City("Muzaffarpur");

        int result=bean.insert(employee);
        System.out.println(result+"successfully data is to saved in the database");
    };
}

