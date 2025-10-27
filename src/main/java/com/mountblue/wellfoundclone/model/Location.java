package com.mountblue.wellfoundclone.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "locations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String cityName;
    private String stateName;
    private String countryName;

    @JsonIgnore
    @ManyToMany(mappedBy = "locations", cascade = CascadeType.ALL)
    Set<Company> Companies;

    @JsonIgnore
    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL)
    private Set<JobDetails> jobs;
}
