package it.thecoder.rendcore.employee.model;


import io.ebean.annotation.Index;
import it.thecoder.rendcore.employee.model.enumerator.EmployeeStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "employee_position")
public class EmployeePosition extends  AbstractAuditable {

    @Id
    @GeneratedValue
    private UUID id;

    @OneToOne
    @JoinColumn(name = "employee_profile_id",nullable = false)
    private EmployeeProfile employeeProfile;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    @Index
    private EmployeeStatus status;

    @Column(columnDefinition = "TEXT")
    private String note;







}
