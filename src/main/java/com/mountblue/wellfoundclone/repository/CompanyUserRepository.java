package com.mountblue.wellfoundclone.repository;

import com.mountblue.wellfoundclone.model.CompanyUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyUserRepository extends JpaRepository<CompanyUser,Long> {
}
