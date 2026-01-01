package it.thecoder.rendcore.employee.model;

import io.ebean.annotation.Index;
import io.ebean.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "employee_profile")
@Index(name = "fullname",columnNames = {"firstname","lastname"})
@Index(name = "fullname_with_fiscal_code",columnNames = {"firstname","lastname","fiscal_code"},unique = true)

public class EmployeeProfile extends  AbstractAuditable{


    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false,length = 100)
    @Index
    private String firstname;

    @Column(nullable = false,length = 100)
    @Index
    private String lastname;

    @Column(nullable = false, unique = true, length = 16)
    @Index
    private String fiscalCode;

    @Column(nullable = false)
    @Index
    private String email;

    @Column(nullable = false,length = 15)
    @Index
    private String phoneNumber;

    @Column(nullable = false)
    private LocalDate birthDate;

    @Column(nullable = false, unique = true, length = 11)
    @Index
    private String employeeNumber;

    @OneToOne(mappedBy = "employeeProfile", cascade = CascadeType.REMOVE, orphanRemoval = true)
    @JsonIgnore
    private EmployeePosition position;

    private boolean archived;




}
