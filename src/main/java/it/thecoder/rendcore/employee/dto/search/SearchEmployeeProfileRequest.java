package it.thecoder.rendcore.employee.dto.search;


import io.ebean.ExpressionList;
import jakarta.ws.rs.QueryParam;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public final class SearchEmployeeProfileRequest extends SearchRequest {

    @QueryParam("email")
    private String email;

    public <T> void filterBuilder(ExpressionList<T> query) {
        if (StringUtils.isNotBlank(search)) {
            String clearSearch = "%" + search.trim() + "%";
            query.or()
                    .ilike("firstname", clearSearch)
                    .ilike("lastname", clearSearch)
                    .ilike("fiscalCode", clearSearch)
                    .endOr();
        }
        if (StringUtils.isNotBlank(email)) {
            query.ilike("email", "%" + email.trim() + "%");
        }
    }

}
