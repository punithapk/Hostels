package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.PaymentTestSamples.*;
import static com.mycompany.myapp.domain.StudentTestSamples.*;
import static com.mycompany.myapp.domain.TenantTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PaymentTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Payment.class);
        Payment payment1 = getPaymentSample1();
        Payment payment2 = new Payment();
        assertThat(payment1).isNotEqualTo(payment2);

        payment2.setId(payment1.getId());
        assertThat(payment1).isEqualTo(payment2);

        payment2 = getPaymentSample2();
        assertThat(payment1).isNotEqualTo(payment2);
    }

    @Test
    void tenantTest() {
        Payment payment = getPaymentRandomSampleGenerator();
        Tenant tenantBack = getTenantRandomSampleGenerator();

        payment.setTenant(tenantBack);
        assertThat(payment.getTenant()).isEqualTo(tenantBack);

        payment.tenant(null);
        assertThat(payment.getTenant()).isNull();
    }

    @Test
    void studentTest() {
        Payment payment = getPaymentRandomSampleGenerator();
        Student studentBack = getStudentRandomSampleGenerator();

        payment.setStudent(studentBack);
        assertThat(payment.getStudent()).isEqualTo(studentBack);

        payment.student(null);
        assertThat(payment.getStudent()).isNull();
    }
}
