package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.RoomTestSamples.*;
import static com.mycompany.myapp.domain.TenantTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RoomTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Room.class);
        Room room1 = getRoomSample1();
        Room room2 = new Room();
        assertThat(room1).isNotEqualTo(room2);

        room2.setId(room1.getId());
        assertThat(room1).isEqualTo(room2);

        room2 = getRoomSample2();
        assertThat(room1).isNotEqualTo(room2);
    }

    @Test
    void tenantTest() {
        Room room = getRoomRandomSampleGenerator();
        Tenant tenantBack = getTenantRandomSampleGenerator();

        room.setTenant(tenantBack);
        assertThat(room.getTenant()).isEqualTo(tenantBack);

        room.tenant(null);
        assertThat(room.getTenant()).isNull();
    }
}
