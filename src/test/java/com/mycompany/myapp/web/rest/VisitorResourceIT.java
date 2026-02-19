package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.VisitorAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.Student;
import com.mycompany.myapp.domain.Tenant;
import com.mycompany.myapp.domain.Visitor;
import com.mycompany.myapp.repository.VisitorRepository;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.UUID;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.reactive.server.WebTestClient;

/**
 * Integration tests for the {@link VisitorResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class VisitorResourceIT {

    private static final String DEFAULT_VISITOR_NAME = "AAAAAAAAAA";
    private static final String UPDATED_VISITOR_NAME = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_VISIT_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_VISIT_DATE = LocalDate.now(ZoneId.systemDefault());

    private static final String ENTITY_API_URL = "/api/visitors";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    @Autowired
    private ObjectMapper om;

    @Autowired
    private VisitorRepository visitorRepository;

    @Autowired
    private WebTestClient webTestClient;

    private Visitor visitor;

    private Visitor insertedVisitor;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Visitor createEntity() {
        Visitor visitor = new Visitor().visitorName(DEFAULT_VISITOR_NAME).visitDate(DEFAULT_VISIT_DATE);
        // Add required entity
        Tenant tenant;
        tenant = TenantResourceIT.createEntity();
        tenant.setId("fixed-id-for-tests");
        visitor.setTenant(tenant);
        // Add required entity
        Student student;
        student = StudentResourceIT.createEntity();
        student.setId("fixed-id-for-tests");
        visitor.setStudent(student);
        return visitor;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Visitor createUpdatedEntity() {
        Visitor updatedVisitor = new Visitor().visitorName(UPDATED_VISITOR_NAME).visitDate(UPDATED_VISIT_DATE);
        // Add required entity
        Tenant tenant;
        tenant = TenantResourceIT.createUpdatedEntity();
        tenant.setId("fixed-id-for-tests");
        updatedVisitor.setTenant(tenant);
        // Add required entity
        Student student;
        student = StudentResourceIT.createUpdatedEntity();
        student.setId("fixed-id-for-tests");
        updatedVisitor.setStudent(student);
        return updatedVisitor;
    }

    @BeforeEach
    public void initTest() {
        visitor = createEntity();
    }

    @AfterEach
    public void cleanup() {
        if (insertedVisitor != null) {
            visitorRepository.delete(insertedVisitor).block();
            insertedVisitor = null;
        }
    }

    @Test
    void createVisitor() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Visitor
        var returnedVisitor = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(visitor))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(Visitor.class)
            .returnResult()
            .getResponseBody();

        // Validate the Visitor in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertVisitorUpdatableFieldsEquals(returnedVisitor, getPersistedVisitor(returnedVisitor));

        insertedVisitor = returnedVisitor;
    }

    @Test
    void createVisitorWithExistingId() throws Exception {
        // Create the Visitor with an existing ID
        visitor.setId("existing_id");

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(visitor))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Visitor in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void checkVisitorNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        visitor.setVisitorName(null);

        // Create the Visitor, which fails.

        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(visitor))
            .exchange()
            .expectStatus()
            .isBadRequest();

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    void checkVisitDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        visitor.setVisitDate(null);

        // Create the Visitor, which fails.

        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(visitor))
            .exchange()
            .expectStatus()
            .isBadRequest();

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    void getAllVisitors() {
        // Initialize the database
        insertedVisitor = visitorRepository.save(visitor).block();

        // Get all the visitorList
        webTestClient
            .get()
            .uri(ENTITY_API_URL + "?sort=id,desc")
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.[*].id")
            .value(hasItem(visitor.getId()))
            .jsonPath("$.[*].visitorName")
            .value(hasItem(DEFAULT_VISITOR_NAME))
            .jsonPath("$.[*].visitDate")
            .value(hasItem(DEFAULT_VISIT_DATE.toString()));
    }

    @Test
    void getVisitor() {
        // Initialize the database
        insertedVisitor = visitorRepository.save(visitor).block();

        // Get the visitor
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, visitor.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(visitor.getId()))
            .jsonPath("$.visitorName")
            .value(is(DEFAULT_VISITOR_NAME))
            .jsonPath("$.visitDate")
            .value(is(DEFAULT_VISIT_DATE.toString()));
    }

    @Test
    void getNonExistingVisitor() {
        // Get the visitor
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingVisitor() throws Exception {
        // Initialize the database
        insertedVisitor = visitorRepository.save(visitor).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the visitor
        Visitor updatedVisitor = visitorRepository.findById(visitor.getId()).block();
        updatedVisitor.visitorName(UPDATED_VISITOR_NAME).visitDate(UPDATED_VISIT_DATE);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, updatedVisitor.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(updatedVisitor))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Visitor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedVisitorToMatchAllProperties(updatedVisitor);
    }

    @Test
    void putNonExistingVisitor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        visitor.setId(UUID.randomUUID().toString());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, visitor.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(visitor))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Visitor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchVisitor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        visitor.setId(UUID.randomUUID().toString());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, UUID.randomUUID().toString())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(visitor))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Visitor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamVisitor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        visitor.setId(UUID.randomUUID().toString());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(visitor))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the Visitor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdateVisitorWithPatch() throws Exception {
        // Initialize the database
        insertedVisitor = visitorRepository.save(visitor).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the visitor using partial update
        Visitor partialUpdatedVisitor = new Visitor();
        partialUpdatedVisitor.setId(visitor.getId());

        partialUpdatedVisitor.visitorName(UPDATED_VISITOR_NAME);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedVisitor.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedVisitor))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Visitor in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertVisitorUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedVisitor, visitor), getPersistedVisitor(visitor));
    }

    @Test
    void fullUpdateVisitorWithPatch() throws Exception {
        // Initialize the database
        insertedVisitor = visitorRepository.save(visitor).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the visitor using partial update
        Visitor partialUpdatedVisitor = new Visitor();
        partialUpdatedVisitor.setId(visitor.getId());

        partialUpdatedVisitor.visitorName(UPDATED_VISITOR_NAME).visitDate(UPDATED_VISIT_DATE);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedVisitor.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedVisitor))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Visitor in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertVisitorUpdatableFieldsEquals(partialUpdatedVisitor, getPersistedVisitor(partialUpdatedVisitor));
    }

    @Test
    void patchNonExistingVisitor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        visitor.setId(UUID.randomUUID().toString());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, visitor.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(visitor))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Visitor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchVisitor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        visitor.setId(UUID.randomUUID().toString());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, UUID.randomUUID().toString())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(visitor))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Visitor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamVisitor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        visitor.setId(UUID.randomUUID().toString());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(visitor))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the Visitor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deleteVisitor() {
        // Initialize the database
        insertedVisitor = visitorRepository.save(visitor).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the visitor
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, visitor.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return visitorRepository.count().block();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected Visitor getPersistedVisitor(Visitor visitor) {
        return visitorRepository.findById(visitor.getId()).block();
    }

    protected void assertPersistedVisitorToMatchAllProperties(Visitor expectedVisitor) {
        assertVisitorAllPropertiesEquals(expectedVisitor, getPersistedVisitor(expectedVisitor));
    }

    protected void assertPersistedVisitorToMatchUpdatableProperties(Visitor expectedVisitor) {
        assertVisitorAllUpdatablePropertiesEquals(expectedVisitor, getPersistedVisitor(expectedVisitor));
    }
}
