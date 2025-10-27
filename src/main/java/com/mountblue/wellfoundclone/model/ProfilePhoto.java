package com.mountblue.wellfoundclone.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "profile_photo")
public class ProfilePhoto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "public_id", nullable = false)
    private String publicId;        // Cloudinary's unique file identifier

    @Column(name = "secure_url", nullable = false)
    private String secureUrl;       // Direct HTTPS link to the image

    private Integer width;
    private Integer height;
    //private String email;//removable

    @OneToOne
    @JoinColumn(name = "profile_id", nullable = false)
    private JobSeekerProfile profile;
}
/**
 * modular entity,
 * Later we can add more fields (width, height, format, uploadedAt, transformations) without
 * touching the main profile table
 */