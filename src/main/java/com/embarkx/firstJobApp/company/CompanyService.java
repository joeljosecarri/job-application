package com.embarkx.firstJobApp.company;

import java.util.List;

public interface CompanyService {

    Boolean createCompany(Company company);
    List<Company> findAll();
    Company findCompanyById(Long id);
    Boolean updateCompany(Long id, Company company);
    Boolean deleteCompanyById(Long id);

}
