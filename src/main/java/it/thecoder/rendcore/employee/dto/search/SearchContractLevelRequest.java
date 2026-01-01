package it.thecoder.rendcore.employee.dto.search;

import io.ebean.ExpressionList;
import jakarta.validation.constraints.Positive;
import jakarta.ws.rs.QueryParam;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public final class SearchContractLevelRequest extends SearchRequest {

    @QueryParam("min_ral")
    @Positive(message = "Minimum RAL must be a positive value")
    BigDecimal minRal;

    @QueryParam("max_ral")
    @Positive(message = "Minimum RAL must be a positive value")
    BigDecimal maxRal;


    public <T> void filterBuilder(ExpressionList<T> query) {
        if (StringUtils.isNotBlank(search)) {
            query.ilike("code", "%" + search.trim() + "%");
        }

        if (minRal != null && maxRal != null) {
            query.le("maxRal", maxRal)
                    .ge("minRal", minRal);
        } else if (minRal != null) {
            query.ge("minRal", minRal);
        } else if (maxRal != null) {
            query.le("maxRal", maxRal);
        }
    }

}
