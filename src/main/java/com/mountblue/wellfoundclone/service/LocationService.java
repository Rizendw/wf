package com.mountblue.wellfoundclone.service;

import com.mountblue.wellfoundclone.model.Location;
import com.mountblue.wellfoundclone.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LocationService {
    private final LocationRepository locationRepository;

    @Autowired
    public LocationService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    public Location saveLocation(String cityName, String stateName, String countryName) {
        String city = cityName == null ? "" : cityName.trim();
        String state = stateName == null ? "" : stateName.trim();
        String country = countryName == null ? "" : countryName.trim();


        Location location = locationRepository.findByCityNameIgnoreCaseAndStateNameIgnoreCaseAndCountryNameIgnoreCase(
                cityName, stateName, countryName).orElse(null);
        if (location == null) {
            location = new Location();
            location.setCityName(city);
            location.setStateName("d");
            location.setCountryName(country);
            location = locationRepository.save(location);
        }
        return location;
    }
    public Location getLocation(String cityName, String stateName, String countryName) {
        return locationRepository.findByCityNameIgnoreCaseAndStateNameIgnoreCaseAndCountryNameIgnoreCase(cityName, stateName,  countryName).orElse(null);
    }
}
