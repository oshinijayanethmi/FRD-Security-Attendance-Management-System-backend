package lk.slt.frd.tempbackend.codes.service;

import lk.slt.frd.tempbackend.codes.model.Company;
import lk.slt.frd.tempbackend.codes.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;


@Service
public class CompanyService {

    @Autowired
    private CompanyRepository companyRepository;

    @Transactional
    public Company saveCompany(Company company) {
        long count = companyRepository.count(); // Get count of existing records
        String comID = "COM" + String.format("%02d", count + 1); //COM01, COM02, etc.

        company.setComID(comID);
        return companyRepository.save(company);

    }
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }


}


