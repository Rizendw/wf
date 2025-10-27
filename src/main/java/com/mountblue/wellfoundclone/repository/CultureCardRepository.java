package com.mountblue.wellfoundclone.repository;

import com.mountblue.wellfoundclone.model.CultureCard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CultureCardRepository extends JpaRepository<CultureCard, Long> {
    Optional<CultureCard> findByJobSeekerProfile_Id(Long profileId);

}
