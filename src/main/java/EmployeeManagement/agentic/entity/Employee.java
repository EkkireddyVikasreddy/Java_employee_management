package EmployeeManagement.agentic.entity;


public class Employee {

    private Long id;
    private String name;
    private String email;
public Employee(){}
    public Employee(Long id, String n, String e){
    this.id=id;name=n;email=e;
}
public Long getId(){
    return id;
}
public void setId(Long id){
    this.id=id;
}
public String getName(){
    return name;
}
public void setName(String n){
    name=n;
}
public String getEmail(){
    return email;
} public void setEmail(String e){
    email=e;
}
}