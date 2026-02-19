package com.mycompany.myapp.domain;

import java.util.UUID;

public class StudentTestSamples {

    public static Student getStudentSample1() {
        return new Student().id("id1").studentName("studentName1").lastName("lastName1").mailId("mailId1").phoneNumber("phoneNumber1");
    }

    public static Student getStudentSample2() {
        return new Student().id("id2").studentName("studentName2").lastName("lastName2").mailId("mailId2").phoneNumber("phoneNumber2");
    }

    public static Student getStudentRandomSampleGenerator() {
        return new Student()
            .id(UUID.randomUUID().toString())
            .studentName(UUID.randomUUID().toString())
            .lastName(UUID.randomUUID().toString())
            .mailId(UUID.randomUUID().toString())
            .phoneNumber(UUID.randomUUID().toString());
    }
}
