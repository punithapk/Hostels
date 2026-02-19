package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.domain.Complaint;
import com.mycompany.myapp.repository.ComplaintRepository;
import com.mycompany.myapp.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.util.ForwardedHeaderUtils;
import reactor.core.publisher.Mono;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.reactive.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.myapp.domain.Complaint}.
 */
@RestController
@RequestMapping("/api/complaints")
public class ComplaintResource {

    private static final Logger LOG = LoggerFactory.getLogger(ComplaintResource.class);

    private static final String ENTITY_NAME = "complaint";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ComplaintRepository complaintRepository;

    public ComplaintResource(ComplaintRepository complaintRepository) {
        this.complaintRepository = complaintRepository;
    }

    /**
     * {@code POST  /complaints} : Create a new complaint.
     *
     * @param complaint the complaint to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new complaint, or with status {@code 400 (Bad Request)} if the complaint has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<Complaint>> createComplaint(@Valid @RequestBody Complaint complaint) throws URISyntaxException {
        LOG.debug("REST request to save Complaint : {}", complaint);
        if (complaint.getId() != null) {
            throw new BadRequestAlertException("A new complaint cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return complaintRepository
            .save(complaint)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/complaints/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /complaints/:id} : Updates an existing complaint.
     *
     * @param id the id of the complaint to save.
     * @param complaint the complaint to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated complaint,
     * or with status {@code 400 (Bad Request)} if the complaint is not valid,
     * or with status {@code 500 (Internal Server Error)} if the complaint couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<Complaint>> updateComplaint(
        @PathVariable(value = "id", required = false) final String id,
        @Valid @RequestBody Complaint complaint
    ) throws URISyntaxException {
        LOG.debug("REST request to update Complaint : {}, {}", id, complaint);
        if (complaint.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, complaint.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return complaintRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return complaintRepository
                    .save(complaint)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /complaints/:id} : Partial updates given fields of an existing complaint, field will ignore if it is null
     *
     * @param id the id of the complaint to save.
     * @param complaint the complaint to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated complaint,
     * or with status {@code 400 (Bad Request)} if the complaint is not valid,
     * or with status {@code 404 (Not Found)} if the complaint is not found,
     * or with status {@code 500 (Internal Server Error)} if the complaint couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<Complaint>> partialUpdateComplaint(
        @PathVariable(value = "id", required = false) final String id,
        @NotNull @RequestBody Complaint complaint
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Complaint partially : {}, {}", id, complaint);
        if (complaint.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, complaint.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return complaintRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<Complaint> result = complaintRepository
                    .findById(complaint.getId())
                    .map(existingComplaint -> {
                        if (complaint.getTitle() != null) {
                            existingComplaint.setTitle(complaint.getTitle());
                        }
                        if (complaint.getDescription() != null) {
                            existingComplaint.setDescription(complaint.getDescription());
                        }
                        if (complaint.getStatus() != null) {
                            existingComplaint.setStatus(complaint.getStatus());
                        }
                        if (complaint.getCreatedDate() != null) {
                            existingComplaint.setCreatedDate(complaint.getCreatedDate());
                        }

                        return existingComplaint;
                    })
                    .flatMap(complaintRepository::save);

                return result
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(res ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, res.getId()))
                            .body(res)
                    );
            });
    }

    /**
     * {@code GET  /complaints} : get all the complaints.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of complaints in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<Complaint>>> getAllComplaints(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of Complaints");
        return complaintRepository
            .count()
            .zipWith(complaintRepository.findAllBy(pageable).collectList())
            .map(countWithEntities ->
                ResponseEntity.ok()
                    .headers(
                        PaginationUtil.generatePaginationHttpHeaders(
                            ForwardedHeaderUtils.adaptFromForwardedHeaders(request.getURI(), request.getHeaders()),
                            new PageImpl<>(countWithEntities.getT2(), pageable, countWithEntities.getT1())
                        )
                    )
                    .body(countWithEntities.getT2())
            );
    }

    /**
     * {@code GET  /complaints/:id} : get the "id" complaint.
     *
     * @param id the id of the complaint to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the complaint, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<Complaint>> getComplaint(@PathVariable("id") String id) {
        LOG.debug("REST request to get Complaint : {}", id);
        Mono<Complaint> complaint = complaintRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(complaint);
    }

    /**
     * {@code DELETE  /complaints/:id} : delete the "id" complaint.
     *
     * @param id the id of the complaint to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteComplaint(@PathVariable("id") String id) {
        LOG.debug("REST request to delete Complaint : {}", id);
        return complaintRepository
            .deleteById(id)
            .then(
                Mono.just(
                    ResponseEntity.noContent().headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id)).build()
                )
            );
    }
}
