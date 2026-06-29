package com.nology.rest_demo.repository;

import com.nology.rest_demo.model.CloudVendor;
import org.springframework.data.jpa.repository.JpaRepository;

// This Repo Interface exists simply to extend JPA repo and gain access to its methods

public interface CloudVendorRepository extends JpaRepository<CloudVendor, String> {

}
