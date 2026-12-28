package model;

import java.math.BigDecimal;
import java.time.LocalDate;

/** One staff record with a changeable job title. */
public class Employee {
    private final int id;
    private final String name;
    private final String department;
    private String designation;
    private final BigDecimal salary;
    private final String contact;
    private final LocalDate joined;

    public Employee(int id, String name, String department, String designation, BigDecimal salary, String contact, LocalDate joined) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.contact = contact;
        this.joined = joined;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getDesignation() {
        return designation;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public String getContact() {
        return contact;
    }

    public LocalDate getJoined() {
        return joined;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }
}
