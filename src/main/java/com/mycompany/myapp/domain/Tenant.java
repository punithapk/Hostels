package com.mycompany.myapp.domain;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

/**
 * A Tenant.
 */
@Document(collection = "tenant")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Tenant implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    private String id;

    @NotNull(message = "must not be null")
    @Field("hostel_name")
    private String hostelName;

    @DBRef
    @Field("users")
    private Set<User> users = new HashSet<>();

    @NotNull(message = "must not be null")
    @Field("owner_name")
    private String ownerName;

    @NotNull(message = "must not be null")
    @Field("contact_email")
    private String contactEmail;

    @Field("contact_phone")
    private String contactPhone;

    @Field("address")
    private String address;

    @Field("subscription_plan")
    private String subscriptionPlan;

    @NotNull(message = "must not be null")
    @Field("active")
    private Boolean active;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public String getId() {
        return this.id;
    }

    public Tenant id(String id) {
        this.setId(id);
        return this;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getHostelName() {
        return this.hostelName;
    }

    public Tenant hostelName(String hostelName) {
        this.setHostelName(hostelName);
        return this;
    }

    public void setHostelName(String hostelName) {
        this.hostelName = hostelName;
    }

    public String getOwnerName() {
        return this.ownerName;
    }

    public Tenant ownerName(String ownerName) {
        this.setOwnerName(ownerName);
        return this;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getContactEmail() {
        return this.contactEmail;
    }

    public Tenant contactEmail(String contactEmail) {
        this.setContactEmail(contactEmail);
        return this;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getContactPhone() {
        return this.contactPhone;
    }

    public Tenant contactPhone(String contactPhone) {
        this.setContactPhone(contactPhone);
        return this;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public String getAddress() {
        return this.address;
    }

    public Tenant address(String address) {
        this.setAddress(address);
        return this;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getSubscriptionPlan() {
        return this.subscriptionPlan;
    }

    public Tenant subscriptionPlan(String subscriptionPlan) {
        this.setSubscriptionPlan(subscriptionPlan);
        return this;
    }

    public void setSubscriptionPlan(String subscriptionPlan) {
        this.subscriptionPlan = subscriptionPlan;
    }

    public Boolean getActive() {
        return this.active;
    }

    public Tenant active(Boolean active) {
        this.setActive(active);
        return this;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tenant)) {
            return false;
        }
        return getId() != null && getId().equals(((Tenant) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Tenant{" +
            "id=" + getId() +
            ", hostelName='" + getHostelName() + "'" +
            ", ownerName='" + getOwnerName() + "'" +
            ", contactEmail='" + getContactEmail() + "'" +
            ", contactPhone='" + getContactPhone() + "'" +
            ", address='" + getAddress() + "'" +
            ", subscriptionPlan='" + getSubscriptionPlan() + "'" +
            ", active='" + getActive() + "'" +
            "}";
    }
}
