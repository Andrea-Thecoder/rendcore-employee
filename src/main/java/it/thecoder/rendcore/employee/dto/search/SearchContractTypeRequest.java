package it.thecoder.rendcore.employee.dto.search;

import io.ebean.ExpressionList;
import org.apache.commons.lang3.StringUtils;

public final class SearchContractTypeRequest extends SearchRequest{

    public <T> void filterBuilder(ExpressionList<T> query){
        if(StringUtils.isNotBlank(search)){
            String cleanSearch ="%" + search.trim() + "%";
            query.or()
                    .ilike("code", cleanSearch)
                    .ilike("name",cleanSearch)
                    .endOr();
        }
    }
}
