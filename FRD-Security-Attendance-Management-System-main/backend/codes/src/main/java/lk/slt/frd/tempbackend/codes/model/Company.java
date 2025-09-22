package lk.slt.frd.tempbackend.codes.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "company")
public class Company {

//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;

    @Id
    @Column(name = "comID", unique = true)
    private String comID;

    @Column(name = "com_name", nullable = false)
    private String comName;

    @Column(name = "com_address", nullable = false)
    private String comAddress;

    @Column(name = "com_contact_no", nullable = false)
    private String comContactNo;

    @Column(name = "com_email", nullable = false)
    private String comEmail;
/*
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

 */

    public String getComID() {
        return comID;
    }

    public void setComID(String comID) {
        this.comID = comID;
    }

    public String getComName() {
        return comName;
    }

    public void setComName(String comName) {
        this.comName = comName;
    }

    public String getComAddress() {
        return comAddress;
    }

    public void setComAddress(String comAddress) {
        this.comAddress = comAddress;
    }

    public String getComContactNo() {
        return comContactNo;
    }

    public void setComContactNo(String comContactNo) {
        this.comContactNo = comContactNo;
    }

    public String getComEmail() {
        return comEmail;
    }

    public void setComEmail(String comEmail) {
        this.comEmail = comEmail;
    }
}
