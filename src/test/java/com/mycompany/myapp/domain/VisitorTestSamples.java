package com.mycompany.myapp.domain;

import java.util.UUID;

public class VisitorTestSamples {

    public static Visitor getVisitorSample1() {
        return new Visitor().id("id1").visitorName("visitorName1");
    }

    public static Visitor getVisitorSample2() {
        return new Visitor().id("id2").visitorName("visitorName2");
    }

    public static Visitor getVisitorRandomSampleGenerator() {
        return new Visitor().id(UUID.randomUUID().toString()).visitorName(UUID.randomUUID().toString());
    }
}
