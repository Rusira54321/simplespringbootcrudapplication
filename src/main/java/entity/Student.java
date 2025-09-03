package entity;

import jakarta.persistence.*;

@Entity
@Table(name="students")
public class Student
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private int age;

    //default constructor
    public Student()
    {
    }
    //parameterized constructor
    public Student(String name,String email,int age)
    {
        this.name = name;
        this.email = email;
        this.age = age;
    }
    //Getters and setters
    public void setId(Long id)
    {
        this.id = id;
    }
    public Long getId()
    {
        return  id;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public String getName()
    {
        return name;
    }
    public void setEmail(String email)
    {
        this.email  = email;
    }
    public String getEmail()
    {
        return email;
    }
    public void setAge(int age)
    {
        this.age = age;
    }
    public int getAge()
    {
        return age;
    }
}
