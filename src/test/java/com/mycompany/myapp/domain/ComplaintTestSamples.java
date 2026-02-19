package com.mycompany.myapp.domain;

import java.util.UUID;

public class ComplaintTestSamples {

    public static Complaint getComplaintSample1() {
        return new Complaint().id("id1").title("title1").description("description1").status("status1");
    }

    public static Complaint getComplaintSample2() {
        return new Complaint().id("id2").title("title2").description("description2").status("status2");
    }

    public static Complaint getComplaintRandomSampleGenerator() {
        return new Complaint()
            .id(UUID.randomUUID().toString())
            .title(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .status(UUID.randomUUID().toString());
    }
}
