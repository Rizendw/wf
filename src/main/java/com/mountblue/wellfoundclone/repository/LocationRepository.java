package com.mountblue.wellfoundclone.repository;

import com.mountblue.wellfoundclone.model.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {
    Optional<Location> findByCityNameIgnoreCaseAndStateNameIgnoreCaseAndCountryNameIgnoreCase(
            String cityName, String stateName, String countryName);
}

