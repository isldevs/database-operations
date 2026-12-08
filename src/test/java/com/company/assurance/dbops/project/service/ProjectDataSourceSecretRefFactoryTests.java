package com.company.assurance.dbops.project.service;

import org.junit.jupiter.api.Test;

import com.company.assurance.dbops.datasource.ProjectDataSourceSecretRefFactory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProjectDataSourceSecretRefFactoryTests {

    private static final String TEMPLATE = "projects/{PROJECT_CODE}/environments/{ENVIRONMENT}/data-sources/{DATA_SOURCE}";

    @Test
    void createsNormalizedSecretRefForProjectDatasourceMappingOnly() {
        ProjectDataSourceSecretRefFactory factory = new ProjectDataSourceSecretRefFactory(TEMPLATE);

        assertEquals("projects/ISLDEVS_CORE/environments/UAT/data-sources/CORE_DB", factory.forMapping("isldevs_core", "uat", "CORE_DB"));
        assertEquals("projects/ORACLE/environments/UAT/data-sources/ORACLE_DB", factory.forMapping("oracle", "uat", "ORACLE_DB"));
    }

    @Test
    void rejectsUnsafePathSegmentsAndInvalidTemplates() {
        assertThrows(IllegalArgumentException.class, () -> new ProjectDataSourceSecretRefFactory("projects/{PROJECT_CODE}/../{ENVIRONMENT}/{DATA_SOURCE}"));
        ProjectDataSourceSecretRefFactory factory = new ProjectDataSourceSecretRefFactory(TEMPLATE);
        assertThrows(IllegalArgumentException.class, () -> factory.forMapping("ISLDEVS/CORE", "UAT", "CORE_DB"));
    }
}
