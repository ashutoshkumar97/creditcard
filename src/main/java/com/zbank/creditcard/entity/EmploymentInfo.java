package com.zbank.creditcard.entity;

import com.zbank.creditcard.enums.EmploymentType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "employment_info",
        uniqueConstraints = {
            @UniqueConstraint(
                    name = "uk_employment_customer",
                    columnNames = "customer_id"
            )
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "customer")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class EmploymentInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "employment_info_seq")
    @SequenceGenerator(
            name = "employment_info_seq",
            sequenceName = "employment_info_id_seq",
            allocationSize = 1
    )
    @EqualsAndHashCode.Include
    @Column(name = "id")
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "customer_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_employment_customer")
    )
    private Customer customer;

    @Column(name = "employer_name", length = 200)
    @Size(max = 200, message = "Employer name cannot be greater than 200 characters.")
    private String employerName;

    @Column(name = "employment_type", nullable = false, length = 50)
    @Enumerated(EnumType.STRING)
    @NotNull(message = "Employment type is required.")
    private EmploymentType employmentType;

    @Column(name = "annual_salary", nullable = false, precision = 15, scale = 2)
    @NotNull(message = "Annual salary is required.")
    @DecimalMin(value = "0.00", inclusive = true, message = "Annual Salary cannot be negative.")
    @Digits(integer = 13, fraction = 2, message = "Annual salary must have at most 13 integer digits and 2 decimal places")
    private BigDecimal annualSalary;

    @Column(name = "years_of_experience")
    @Min(value = 0, message = "Years of experience cannot be negative.")
    @Max(value = 50, message = "Years of experience cannot exceed 50.")
    private Integer yearsOfExperience;


    public void assignToCustomer(Customer customer) {
        this.customer = customer;
        customer.setEmploymentInfo(this);
    }
}
