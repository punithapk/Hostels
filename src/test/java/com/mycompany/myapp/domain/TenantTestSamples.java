package com.mycompany.myapp.domain;

import java.util.UUID;

public class TenantTestSamples {

    public static Tenant getTenantSample1() {
        return new Tenant()
            .id("id1")
            .hostelName("hostelName1")
            .ownerName("ownerName1")
            .contactEmail("contactEmail1")
            .contactPhone("contactPhone1")
            .address("address1")
            .subscriptionPlan("subscriptionPlan1");
    }

    public static Tenant getTenantSample2() {
        return new Tenant()
            .id("id2")
            .hostelName("hostelName2")
            .ownerName("ownerName2")
            .contactEmail("contactEmail2")
            .contactPhone("contactPhone2")
            .address("address2")
            .subscriptionPlan("subscriptionPlan2");
    }

    public static Tenant getTenantRandomSampleGenerator() {
        return new Tenant()
            .id(UUID.randomUUID().toString())
            .hostelName(UUID.randomUUID().toString())
            .ownerName(UUID.randomUUID().toString())
            .contactEmail(UUID.randomUUID().toString())
            .contactPhone(UUID.randomUUID().toString())
            .address(UUID.randomUUID().toString())
            .subscriptionPlan(UUID.randomUUID().toString());
    }
}
