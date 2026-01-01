package it.thecoder.rendcore.employee.dto.search;

import io.ebean.ExpressionList;
import jakarta.validation.constraints.Positive;
import jakarta.ws.rs.QueryParam;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDate;

public final class SearchEmployeeContractRequest extends SearchRequest{

    @QueryParam("employment_type")
    private String employmentTypeCode;

    @QueryParam( "contract_type")
    private String  contractTypeCode;

    @QueryParam("contract_level")
    private String contractLevelCode;

    @QueryParam("contract_schedule")
    private String contractScheduleCode;

    @QueryParam("stability")
    private String stability;

    @QueryParam("start_date")
    private LocalDate startDate;

    @QueryParam("end_date")
    private LocalDate endDate;

    @QueryParam("min_ral")
    @Positive(message = "Minimum RAL must be a positive value")
    BigDecimal minRal;

    @QueryParam("max_ral")
    @Positive(message = "Minimum RAL must be a positive value")
    BigDecimal maxRal;



    public <T> void filterBuilder(ExpressionList<T> query){
        if(StringUtils.isNotBlank(employmentTypeCode)){
            query.eq("employmentType.id", employmentTypeCode);
        }
        if(StringUtils.isNotBlank(contractTypeCode)){
            query.eq("contractType.id", contractTypeCode);
        }
        if(StringUtils.isNotBlank(contractLevelCode)){
            query.eq("contractLevel.id", contractLevelCode);
        }
        if(StringUtils.isNotBlank(contractScheduleCode)){
            query.eq("contractSchedule.id", contractScheduleCode);
        }
        if(StringUtils.isNotBlank(stability)){
            query.eq("stability", stability.toUpperCase());
        }
        if(startDate != null &&  endDate != null){
            query.between("startDate", startDate, endDate);
        } else if (startDate != null){
            query.ge("startDate", startDate);
        } else if (endDate != null){
            query.le("endDate", endDate);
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
