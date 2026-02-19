package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.ComplaintAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.Complaint;
import com.mycompany.myapp.domain.Student;
import com.mycompany.myapp.domain.Tenant;
import com.mycompany.myapp.repository.ComplaintRepository;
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
 * Integration tests for the {@link ComplaintResource} REST controller.
 */
@IntegrationTest
@AutoConfigureWebTestClient(timeout = IntegrationTest.DEFAULT_ENTITY_TIMEOUT)
@WithMockUser
class ComplaintResourceIT {

    private static final String DEFAULT_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_TITLE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_STATUS = "AAAAAAAAAA";
    private static final String UPDATED_STATUS = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_CREATED_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_CREATED_DATE = LocalDate.now(ZoneId.systemDefault());

    private static final String ENTITY_API_URL = "/api/complaints";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ComplaintRepository complaintRepository;

    @Autowired
    private WebTestClient webTestClient;

    private Complaint complaint;

    private Complaint insertedComplaint;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Complaint createEntity() {
        Complaint complaint = new Complaint()
            .title(DEFAULT_TITLE)
            .description(DEFAULT_DESCRIPTION)
            .status(DEFAULT_STATUS)
            .createdDate(DEFAULT_CREATED_DATE);
        // Add required entity
        Tenant tenant;
        tenant = TenantResourceIT.createEntity();
        tenant.setId("fixed-id-for-tests");
        complaint.setTenant(tenant);
        // Add required entity
        Student student;
        student = StudentResourceIT.createEntity();
        student.setId("fixed-id-for-tests");
        complaint.setStudent(student);
        return complaint;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Complaint createUpdatedEntity() {
        Complaint updatedComplaint = new Complaint()
            .title(UPDATED_TITLE)
            .description(UPDATED_DESCRIPTION)
            .status(UPDATED_STATUS)
            .createdDate(UPDATED_CREATED_DATE);
        // Add required entity
        Tenant tenant;
        tenant = TenantResourceIT.createUpdatedEntity();
        tenant.setId("fixed-id-for-tests");
        updatedComplaint.setTenant(tenant);
        // Add required entity
        Student student;
        student = StudentResourceIT.createUpdatedEntity();
        student.setId("fixed-id-for-tests");
        updatedComplaint.setStudent(student);
        return updatedComplaint;
    }

    @BeforeEach
    public void initTest() {
        complaint = createEntity();
    }

    @AfterEach
    public void cleanup() {
        if (insertedComplaint != null) {
            complaintRepository.delete(insertedComplaint).block();
            insertedComplaint = null;
        }
    }

    @Test
    void createComplaint() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Complaint
        var returnedComplaint = webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(complaint))
            .exchange()
            .expectStatus()
            .isCreated()
            .expectBody(Complaint.class)
            .returnResult()
            .getResponseBody();

        // Validate the Complaint in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertComplaintUpdatableFieldsEquals(returnedComplaint, getPersistedComplaint(returnedComplaint));

        insertedComplaint = returnedComplaint;
    }

    @Test
    void createComplaintWithExistingId() throws Exception {
        // Create the Complaint with an existing ID
        complaint.setId("existing_id");

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(complaint))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Complaint in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    void checkTitleIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        complaint.setTitle(null);

        // Create the Complaint, which fails.

        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(complaint))
            .exchange()
            .expectStatus()
            .isBadRequest();

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    void checkDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        complaint.setDescription(null);

        // Create the Complaint, which fails.

        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(complaint))
            .exchange()
            .expectStatus()
            .isBadRequest();

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        complaint.setStatus(null);

        // Create the Complaint, which fails.

        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(complaint))
            .exchange()
            .expectStatus()
            .isBadRequest();

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    void checkCreatedDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        complaint.setCreatedDate(null);

        // Create the Complaint, which fails.

        webTestClient
            .post()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(complaint))
            .exchange()
            .expectStatus()
            .isBadRequest();

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    void getAllComplaints() {
        // Initialize the database
        insertedComplaint = complaintRepository.save(complaint).block();

        // Get all the complaintList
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
            .value(hasItem(complaint.getId()))
            .jsonPath("$.[*].title")
            .value(hasItem(DEFAULT_TITLE))
            .jsonPath("$.[*].description")
            .value(hasItem(DEFAULT_DESCRIPTION))
            .jsonPath("$.[*].status")
            .value(hasItem(DEFAULT_STATUS))
            .jsonPath("$.[*].createdDate")
            .value(hasItem(DEFAULT_CREATED_DATE.toString()));
    }

    @Test
    void getComplaint() {
        // Initialize the database
        insertedComplaint = complaintRepository.save(complaint).block();

        // Get the complaint
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, complaint.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isOk()
            .expectHeader()
            .contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id")
            .value(is(complaint.getId()))
            .jsonPath("$.title")
            .value(is(DEFAULT_TITLE))
            .jsonPath("$.description")
            .value(is(DEFAULT_DESCRIPTION))
            .jsonPath("$.status")
            .value(is(DEFAULT_STATUS))
            .jsonPath("$.createdDate")
            .value(is(DEFAULT_CREATED_DATE.toString()));
    }

    @Test
    void getNonExistingComplaint() {
        // Get the complaint
        webTestClient
            .get()
            .uri(ENTITY_API_URL_ID, Long.MAX_VALUE)
            .accept(MediaType.APPLICATION_PROBLEM_JSON)
            .exchange()
            .expectStatus()
            .isNotFound();
    }

    @Test
    void putExistingComplaint() throws Exception {
        // Initialize the database
        insertedComplaint = complaintRepository.save(complaint).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the complaint
        Complaint updatedComplaint = complaintRepository.findById(complaint.getId()).block();
        updatedComplaint.title(UPDATED_TITLE).description(UPDATED_DESCRIPTION).status(UPDATED_STATUS).createdDate(UPDATED_CREATED_DATE);

        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, updatedComplaint.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(updatedComplaint))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Complaint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedComplaintToMatchAllProperties(updatedComplaint);
    }

    @Test
    void putNonExistingComplaint() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        complaint.setId(UUID.randomUUID().toString());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, complaint.getId())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(complaint))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Complaint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithIdMismatchComplaint() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        complaint.setId(UUID.randomUUID().toString());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL_ID, UUID.randomUUID().toString())
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(complaint))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Complaint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void putWithMissingIdPathParamComplaint() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        complaint.setId(UUID.randomUUID().toString());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .put()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(om.writeValueAsBytes(complaint))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the Complaint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void partialUpdateComplaintWithPatch() throws Exception {
        // Initialize the database
        insertedComplaint = complaintRepository.save(complaint).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the complaint using partial update
        Complaint partialUpdatedComplaint = new Complaint();
        partialUpdatedComplaint.setId(complaint.getId());

        partialUpdatedComplaint.title(UPDATED_TITLE).description(UPDATED_DESCRIPTION).createdDate(UPDATED_CREATED_DATE);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedComplaint.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedComplaint))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Complaint in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertComplaintUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedComplaint, complaint),
            getPersistedComplaint(complaint)
        );
    }

    @Test
    void fullUpdateComplaintWithPatch() throws Exception {
        // Initialize the database
        insertedComplaint = complaintRepository.save(complaint).block();

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the complaint using partial update
        Complaint partialUpdatedComplaint = new Complaint();
        partialUpdatedComplaint.setId(complaint.getId());

        partialUpdatedComplaint
            .title(UPDATED_TITLE)
            .description(UPDATED_DESCRIPTION)
            .status(UPDATED_STATUS)
            .createdDate(UPDATED_CREATED_DATE);

        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, partialUpdatedComplaint.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(partialUpdatedComplaint))
            .exchange()
            .expectStatus()
            .isOk();

        // Validate the Complaint in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertComplaintUpdatableFieldsEquals(partialUpdatedComplaint, getPersistedComplaint(partialUpdatedComplaint));
    }

    @Test
    void patchNonExistingComplaint() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        complaint.setId(UUID.randomUUID().toString());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, complaint.getId())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(complaint))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Complaint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithIdMismatchComplaint() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        complaint.setId(UUID.randomUUID().toString());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL_ID, UUID.randomUUID().toString())
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(complaint))
            .exchange()
            .expectStatus()
            .isBadRequest();

        // Validate the Complaint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void patchWithMissingIdPathParamComplaint() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        complaint.setId(UUID.randomUUID().toString());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        webTestClient
            .patch()
            .uri(ENTITY_API_URL)
            .contentType(MediaType.valueOf("application/merge-patch+json"))
            .bodyValue(om.writeValueAsBytes(complaint))
            .exchange()
            .expectStatus()
            .isEqualTo(405);

        // Validate the Complaint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    void deleteComplaint() {
        // Initialize the database
        insertedComplaint = complaintRepository.save(complaint).block();

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the complaint
        webTestClient
            .delete()
            .uri(ENTITY_API_URL_ID, complaint.getId())
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus()
            .isNoContent();

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return complaintRepository.count().block();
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

    protected Complaint getPersistedComplaint(Complaint complaint) {
        return complaintRepository.findById(complaint.getId()).block();
    }

    protected void assertPersistedComplaintToMatchAllProperties(Complaint expectedComplaint) {
        assertComplaintAllPropertiesEquals(expectedComplaint, getPersistedComplaint(expectedComplaint));
    }

    protected void assertPersistedComplaintToMatchUpdatableProperties(Complaint expectedComplaint) {
        assertComplaintAllUpdatablePropertiesEquals(expectedComplaint, getPersistedComplaint(expectedComplaint));
    }
}
