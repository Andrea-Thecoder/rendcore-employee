package it.thecoder.rendcore.employee.model.enumerator;

import lombok.Getter;

@Getter
public enum EmployeeStatus {
    ACTIVE("Dipendente attualmente attivo e operativo all'interno dell'organizzazione."),
    SUSPENDED("Dipendente temporaneamente sospeso a seguito di provvedimenti o verifiche interne."),
    TERMINATED("Rapporto di lavoro terminato in modo definitivo."),
    RETIRED("Dipendente che ha concluso la propria attività lavorativa per pensionamento."),
    ON_LEAVE("Dipendente in periodo di assenza autorizzata (congedo, permessi o altre forme di leave).");

    private final String description;

    EmployeeStatus(String description) {
        this.description = description;
    }

}
