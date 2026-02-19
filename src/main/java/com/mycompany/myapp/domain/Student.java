package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.myapp.domain.enumeration.EducationType;
import com.mycompany.myapp.domain.enumeration.FoodStatus;
import com.mycompany.myapp.domain.enumeration.FoodType;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

/**
 * A Student.
 */
@Document(collection = "student")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    private String id;

    @NotNull(message = "must not be null")
    @Field("student_name")
    private String studentName;

    @NotNull(message = "must not be null")
    @Field("last_name")
    private String lastName;

    @NotNull(message = "must not be null")
    @Field("mail_id")
    private String mailId;

    @NotNull(message = "must not be null")
    @Field("phone_number")
    private String phoneNumber;

    @NotNull(message = "must not be null")
    @Field("admission_date")
    private LocalDate admissionDate;

    @NotNull(message = "must not be null")
    @Field("food_type")
    private FoodType foodType;

    @NotNull(message = "must not be null")
    @Field("food_status")
    private FoodStatus foodStatus;

    @NotNull(message = "must not be null")
    @Field("education_type")
    private EducationType educationType;

    @NotNull(message = "must not be null")
    @Field("active")
    private Boolean active;

    @Field("tenant")
    private Tenant tenant;

    @Field("room")
    @JsonIgnoreProperties(value = { "tenant" }, allowSetters = true)
    private Room room;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public String getId() {
        return this.id;
    }

    public Student id(String id) {
        this.setId(id);
        return this;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStudentName() {
        return this.studentName;
    }

    public Student studentName(String studentName) {
        this.setStudentName(studentName);
        return this;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public Student lastName(String lastName) {
        this.setLastName(lastName);
        return this;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getMailId() {
        return this.mailId;
    }

    public Student mailId(String mailId) {
        this.setMailId(mailId);
        return this;
    }

    public void setMailId(String mailId) {
        this.mailId = mailId;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public Student phoneNumber(String phoneNumber) {
        this.setPhoneNumber(phoneNumber);
        return this;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getAdmissionDate() {
        return this.admissionDate;
    }

    public Student admissionDate(LocalDate admissionDate) {
        this.setAdmissionDate(admissionDate);
        return this;
    }

    public void setAdmissionDate(LocalDate admissionDate) {
        this.admissionDate = admissionDate;
    }

    public FoodType getFoodType() {
        return this.foodType;
    }

    public Student foodType(FoodType foodType) {
        this.setFoodType(foodType);
        return this;
    }

    public void setFoodType(FoodType foodType) {
        this.foodType = foodType;
    }

    public FoodStatus getFoodStatus() {
        return this.foodStatus;
    }

    public Student foodStatus(FoodStatus foodStatus) {
        this.setFoodStatus(foodStatus);
        return this;
    }

    public void setFoodStatus(FoodStatus foodStatus) {
        this.foodStatus = foodStatus;
    }

    public EducationType getEducationType() {
        return this.educationType;
    }

    public Student educationType(EducationType educationType) {
        this.setEducationType(educationType);
        return this;
    }

    public void setEducationType(EducationType educationType) {
        this.educationType = educationType;
    }

    public Boolean getActive() {
        return this.active;
    }

    public Student active(Boolean active) {
        this.setActive(active);
        return this;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Tenant getTenant() {
        return this.tenant;
    }

    public void setTenant(Tenant tenant) {
        this.tenant = tenant;
    }

    public Student tenant(Tenant tenant) {
        this.setTenant(tenant);
        return this;
    }

    public Room getRoom() {
        return this.room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public Student room(Room room) {
        this.setRoom(room);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Student)) {
            return false;
        }
        return getId() != null && getId().equals(((Student) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Student{" +
            "id=" + getId() +
            ", studentName='" + getStudentName() + "'" +
            ", lastName='" + getLastName() + "'" +
            ", mailId='" + getMailId() + "'" +
            ", phoneNumber='" + getPhoneNumber() + "'" +
            ", admissionDate='" + getAdmissionDate() + "'" +
            ", foodType='" + getFoodType() + "'" +
            ", foodStatus='" + getFoodStatus() + "'" +
            ", educationType='" + getEducationType() + "'" +
            ", active='" + getActive() + "'" +
            "}";
    }
}
