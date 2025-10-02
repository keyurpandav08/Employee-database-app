package com.ElevateLabs.Employee.Dto;

import javax.sql.rowset.spi.SyncResolver;

public class Employee {
    private Long id;
    private String E_Name;
    private String E_Role;
    private String E_Gender;
    private String E_Email;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getE_Name() {
        return E_Name;
    }

    public void setE_Name(String e_Name) {
        E_Name = e_Name;
    }

    public String getE_Role() {
        return E_Role;
    }

    public void setE_Role(String e_Role) {
        E_Role = e_Role;
    }

    public String getE_Gender() {
        return E_Gender;
    }

    public void setE_Gender(String e_Gender) {
        E_Gender = e_Gender;
    }

    public String getE_Email() {
        return E_Email;
    }

    public void setE_Email(String e_Email) {
        E_Email = e_Email;
    }

    public Employee() {
    }

    public Employee(Long id, String e_Name, String e_Gender, String e_Role, String e_Email) {
        this.id = id;
        E_Name = e_Name;
        E_Gender = e_Gender;
        E_Role = e_Role;
        E_Email = e_Email;
    }
}
