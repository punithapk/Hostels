package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.StudentTestSamples.*;
import static com.mycompany.myapp.domain.TenantTestSamples.*;
import static com.mycompany.myapp.domain.VisitorTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class VisitorTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Visitor.class);
        Visitor visitor1 = getVisitorSample1();
        Visitor visitor2 = new Visitor();
        assertThat(visitor1).isNotEqualTo(visitor2);

        visitor2.setId(visitor1.getId());
        assertThat(visitor1).isEqualTo(visitor2);

        visitor2 = getVisitorSample2();
        assertThat(visitor1).isNotEqualTo(visitor2);
    }

    @Test
    void tenantTest() {
        Visitor visitor = getVisitorRandomSampleGenerator();
        Tenant tenantBack = getTenantRandomSampleGenerator();

        visitor.setTenant(tenantBack);
        assertThat(visitor.getTenant()).isEqualTo(tenantBack);

        visitor.tenant(null);
        assertThat(visitor.getTenant()).isNull();
    }

    @Test
    void studentTest() {
        Visitor visitor = getVisitorRandomSampleGenerator();
        Student studentBack = getStudentRandomSampleGenerator();

        visitor.setStudent(studentBack);
        assertThat(visitor.getStudent()).isEqualTo(studentBack);

        visitor.student(null);
        assertThat(visitor.getStudent()).isNull();
    }
}
