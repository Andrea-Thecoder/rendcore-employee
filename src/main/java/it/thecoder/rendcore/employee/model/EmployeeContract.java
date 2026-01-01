package it.thecoder.rendcore.employee.model;

import io.ebean.annotation.Index;
import it.thecoder.rendcore.employee.model.enumerator.ContractStability;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "employment_contract")
public class EmployeeContract extends AbstractAuditable {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private EmployeeProfile employeeProfile;

    @ManyToOne
    @JoinColumn(name = "employment_type_id")
    private EmploymentType employmentType;

    @ManyToOne
    @JoinColumn(name = "contract_type_id")
    private ContractType contractType;

    @ManyToOne
    @JoinColumn(name = "contract_level_id")
    private ContractLevelType contractLevel;

    @ManyToOne
    @JoinColumn(name = "contract_schedule_id")
    private ContractScheduleType contractSchedule;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ContractStability stability;

    @Column(nullable = false)
    @Index
    private LocalDate startDate;

    @Index
    private LocalDate endDate;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal ral;

    @Column(columnDefinition = "TEXT")
    private String note;


}
