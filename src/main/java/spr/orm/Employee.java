package spr.orm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Employee {
    @Id
    @Column(name="EmpId")
    private int Emp_id;
    @Column(name="EmpName")
    private String Emp_Name;
    @Column(name="EmpCity")
    private String Emp_City;

    public void setEmp_id(int Emp_id){
        this.Emp_id=Emp_id;
    }
    public int getEmp_id(){
        return Emp_id;
    }
    public void setEmp_name(String Emp_Name){
        this.Emp_Name=Emp_Name;
    }
    public String getEmp_name(){
        return Emp_Name;
    }
    public void setEmp_City(String Emp_City){
        this.Emp_City=Emp_City;
    }
    public String getEmp_city(){
        return Emp_City;
    }
    public Employee(int Emp_id,String Emp_Name,String Emp_City){
        super();
        this.Emp_id=Emp_id;
        this.Emp_Name=Emp_Name;
        this.Emp_City=Emp_City;
    }
    public Employee(){
        super();
    }
    @Override
    public String toString(){
        return "Employee[Emp_id="+Emp_id+",Emp_Name="+Emp_Name+",Emp_City="+Emp_City+"]";
    }
}
