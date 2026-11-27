package api_tests.tests;

import api_tests.assertions.ProjectAssertions;
import api_tests.base.BaseApiTest;
import api_tests.data.TestData;
import api_tests.models.ModelApiError;
import api_tests.models.ModelProject;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.*;

public class ApiTest extends BaseApiTest {
    private Long createdProjectId = null;

    @AfterEach
    public void cleanUp() {
        if (createdProjectId != null) {
            apiClient.deleteProject(createdProjectId);
            createdProjectId = null;
        }
    }

    @Test
    @DisplayName("GET - Возвращает список всех проектов")
    public void testGetAllProjectList() {
        ValidatableResponse response = apiClient.getAllProjects();
        response.statusCode(200);
        response.contentType(ContentType.JSON);

        ModelProject[] projects = response.extract().as(ModelProject[].class);
        for (ModelProject project : projects) {
            ProjectAssertions.assertProjectSchema(project);
        }
    }

    @Test
    @DisplayName("POST - Создаёт проект")
    public void testCreateProject() {
        ValidatableResponse response = apiClient.createProject(TestData.PROJECT_NAME_NEW);
        response.statusCode(201);
        response.contentType(ContentType.JSON);

        ModelProject project = response.extract().as(ModelProject.class);
        ProjectAssertions.assertProjectSchema(project);
        Assertions.assertEquals(TestData.PROJECT_NAME_NEW, project.name);
        createdProjectId = project.id;
    }

    @Test
    @DisplayName("GET - Найти проект по ID")
    public void testGetProjectById() {
        createdProjectId = apiClient.createProject(TestData.PROJECT_NAME_NEW)
                .extract().as(ModelProject.class).id;

        ValidatableResponse response = apiClient.getProjectById(createdProjectId);
        response.statusCode(200);
        response.contentType(ContentType.JSON);

        ModelProject project = response.extract().as(ModelProject.class);
        ProjectAssertions.assertProjectSchema(project);
        Assertions.assertEquals(createdProjectId, project.id);
        Assertions.assertEquals(TestData.PROJECT_NAME_NEW, project.name);
    }

    @Test
    @DisplayName("PUT - Изменить настройки проекта")
    public void testUpdateProjectById() {
        createdProjectId = apiClient.createProject(TestData.PROJECT_NAME_NEW)
                .extract().as(ModelProject.class).id;

        ValidatableResponse response = apiClient.updateProject(createdProjectId, TestData.PROJECT_NAME_UPDATED);
        response.statusCode(200);
    }

    @Test
    @Disabled("В документации нет описания механизма авторизации для получения токена, воспроизвести сценарий невозможно")
    @DisplayName("PUT 403 - Нет доступа на изменение настроек проекта")
    public void testUpdateProjectByIdForbidden() {
        createdProjectId = apiClient.createProject(TestData.PROJECT_NAME_NEW)
                .extract().as(ModelProject.class).id;

        ValidatableResponse response = apiClient.updateProject(createdProjectId, TestData.PROJECT_NAME_UPDATED);
        response.statusCode(403);
        response.contentType(ContentType.JSON);

        ModelApiError error_project = response.extract().as(ModelApiError.class);
        Assertions.assertEquals(403, error_project.status);
    }

    @Test
    @DisplayName("DELETE - Удалить проект с указанным ID")
    public void testDeleteProjectById() {
        createdProjectId = apiClient.createProject(TestData.PROJECT_NAME_NEW)
                .extract().as(ModelProject.class).id;

        ValidatableResponse response = apiClient.deleteProject(createdProjectId);
        response.statusCode(200);
        createdProjectId = null;
    }
}
