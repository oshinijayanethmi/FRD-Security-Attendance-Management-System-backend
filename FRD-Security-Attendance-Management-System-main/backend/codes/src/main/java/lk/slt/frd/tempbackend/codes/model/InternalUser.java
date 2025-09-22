package lk.slt.frd.tempbackend.codes.model;

import jakarta.persistence.*;

@Entity
@Table(name = "internal_user")
public class InternalUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "employee_number", unique = true, nullable = false)
    private String employeeNumber;

    @Column(name = "user_level", nullable = false)
    private String userLevel;


    public InternalUser() {
    }

    public InternalUser(Long id, String name, String employeeNumber, String userLevel) {
        this.id = id;
        this.name = name;
        this.employeeNumber = employeeNumber;
        this.userLevel = userLevel;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public String getUserLevel() {
        return userLevel;
    }

    public void setUserLevel(String userLevel) {
        this.userLevel = userLevel;
    }


}