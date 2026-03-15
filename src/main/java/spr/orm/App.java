package spr.orm;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext ac=new ClassPathXmlApplicationContext("hello.xml");
        EmployeeDao bean=ac.getBean("edao",EmployeeDao.class);
        
        // Employee employee=new Employee();
        // employee.setEmp_id(2);
        // employee.setEmp_name("Ishita Anand");
        // employee.setEmp_City("Muzaffarpur");

        // int result=bean.insert(employee);
        // System.out.println(result+"successfully data is to saved in the database");

        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        boolean run=true;
        while(run){
            System.out.println("press 1 to add new Employee Data");
            System.out.println("press 2 to display all Employee Data");
            System.out.println("press 3 to display single Employee Data");
            System.out.println("press 4 to delete a Employee Data");

            try{
                int choice=Integer.parseInt(br.readLine());
                switch(choice){
                    case 1:
                        System.out.println("Enter Emp_id");
                        int eId=Integer.parseInt(br.readLine());
                        System.out.println("Enter Emp_name");
                        String eName=br.readLine();
                        System.out.println("Enter Emp_city");
                        String eCity=br.readLine();

                        Employee employee=new Employee();
                        employee.setEmp_id(eId);
                        employee.setEmp_name(eName);
                        employee.setEmp_City(eCity);

                        int r=bean.insert(employee);
                        System.out.println(r+"Employee added!!");
                        System.out.println("====================");
                        break;
                    case 2:
                        System.out.println("***********************");
                        List<Employee> allData=bean.getAllData();
                        for(Employee e:allData){
                            System.out.println("ID:"+e.getEmp_id());
                            System.out.println("Name"+e.getEmp_name());
                            System.out.println("City"+e.getEmp_city());
                        }
                        System.out.println("======================");
                        break;
                    case 3:
                        System.out.println("***********************");
                        System.out.println("Enter the empId");
                        int eid=Integer.parseInt(br.readLine());
                        Employee emp=bean.getEmp(eid);
                        System.out.println(emp.getEmp_id());
                        System.out.println(emp.getEmp_name());
                        System.out.println(emp.getEmp_city());
                        break;
                    case 4:
                        System.out.println("***********************");
                        System.out.println("Enter the empId");
                        int Eid=Integer.parseInt(br.readLine());
                        bean.delete(Eid);
                        break;
                }
            }catch(Exception e){
                e.printStackTrace();
            }
        }
    };
}

