package lk.slt.frd.tempbackend.codes.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "systemuser")
public class SystemUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userno;

    @Column(name = "user_name", unique = true)
    private String userName;

    @Column(nullable = false)
    private Long userid;

    @Column(nullable = false)
    private String userpw;

    public Long getUserno() {
        return userno;
    }

    public void setUserno(Long userno) {
        this.userno = userno;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Long getUserid() {
        return userid;
    }

    public void setUserid(Long userid) {
        this.userid = userid;
    }

    public String getUserpw() {
        return userpw;
    }

    public void setUserpw(String userpw) {
        this.userpw = userpw;
    }

    public void setUserId(Long id) {

    }

    public void setUserPw(String encode) {

    }

    public void setUser_name(String employeeNumber) {

    }

    public void setUserLevel(UserRole userRole) {

    }
}
