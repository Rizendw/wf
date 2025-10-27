package com.mountblue.wellfoundclone.repository;

import com.mountblue.wellfoundclone.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OnboardingRepository extends JpaRepository<Company,Long> {
}
