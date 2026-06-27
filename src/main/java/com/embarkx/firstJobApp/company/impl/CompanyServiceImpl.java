package com.embarkx.firstJobApp.company.impl;

import com.embarkx.firstJobApp.company.Company;
import com.embarkx.firstJobApp.company.CompanyRepository;
import com.embarkx.firstJobApp.company.CompanyService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyServiceImpl implements CompanyService {

    private CompanyRepository companyRepository;

    public CompanyServiceImpl(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Override
    public Boolean createCompany(Company company) {

        try {
            companyRepository.save(company);
            return true;
        } catch (Exception e){
            return false;
        }
    }

    @Override
    public List<Company> findAll() {
        return companyRepository.findAll();
    }

    @Override
    public Company findCompanyById(Long id) {
        return companyRepository.findById(id).orElse(null);
    }

    @Override
    public Boolean updateCompany(Long id, Company updateCompany) {
        Optional<Company> companyOptional = companyRepository.findById(id);
        if (companyOptional.isPresent()) {
            Company company = companyOptional.get();
            company.setCompanyName(updateCompany.getCompanyName());
            companyRepository.save(company);
            return true;
        }
        return false;
    }

    @Override
    public Boolean deleteCompanyById(Long id) {
        if (companyRepository.existsById(id)){
            companyRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
