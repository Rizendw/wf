package com.mountblue.wellfoundclone.specification;

import com.mountblue.wellfoundclone.model.JobDetails;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

public class JobSpecification {
    public static Specification<JobDetails> companyNameContains(String keyword) {
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("company").get("companyName")), "%" + keyword.toLowerCase() + "%");
    }

    public static Specification<JobDetails> locationContains(String location) {
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("location").get("cityName")), "%" + location.toLowerCase() + "%");
    }

    public static Specification<JobDetails> postedWithinDays(int days) {
        LocalDateTime cutoff = LocalDateTime.now().minusDays(days);
        return (root, query, cb) ->
                cb.greaterThanOrEqualTo(root.get("createdAt"), cutoff);
    }
}
