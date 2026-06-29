package com.nology.rest_demo.service;

import com.nology.rest_demo.model.CloudVendor;

import java.util.List;

// This interface just describes what CRUD ops you need, that you can implement in an instantiable class (the implementation)

public interface CloudVendorService {

    public String createCloudVendor(CloudVendor cloudVendor);
    public String updateCloudVendor(CloudVendor cloudVendor);
    public String deleteCloudVendor(String cloudVendorId);
    public CloudVendor getCloudVendor(String cloudVendorId);
    public List<CloudVendor> getAllCloudVendors();
}
