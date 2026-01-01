package it.thecoder.rendcore.employee.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.ebean.Model;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@MappedSuperclass
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@Getter
@Setter
public class BaseTypeModel  extends Model {

    @Id
    private String code;

    @Column(nullable = false)
    private String description;
}
