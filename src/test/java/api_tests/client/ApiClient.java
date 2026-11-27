package api_tests.client;

import api_tests.data.ApiEndpoints;
import api_tests.data.ApiPath;
import io.restassured.response.ValidatableResponse;
import static io.restassured.RestAssured.given;

public final class ApiClient {

    public ValidatableResponse getAllProjects() {
        return given()
                .when()
                .get(ApiEndpoints.PROJECTS)
                .then();
    }

    public ValidatableResponse createProject(String projectName) {
        return given()
                .queryParam(ApiPath.PARAM_PROJECT_NAME, projectName)
                .when()
                .post(ApiEndpoints.PROJECTS)
                .then();
    }

    public ValidatableResponse getProjectById(Long projectId) {
        return given()
                .pathParam(ApiPath.PARAM_PROJECT_ID, projectId)
                .when()
                .get(ApiEndpoints.PROJECT_BY_ID)
                .then();
    }

    public ValidatableResponse updateProject(Long projectId, String newName) {
        return given()
                .pathParam(ApiPath.PARAM_PROJECT_ID, projectId)
                .queryParam(ApiPath.PARAM_PROJECT_NAME, newName)
                .when()
                .put(ApiEndpoints.PROJECT_BY_ID)
                .then();
    }

    public ValidatableResponse deleteProject(long projectId) {
        return given()
                .pathParam(ApiPath.PARAM_PROJECT_ID, projectId)
                .when()
                .delete(ApiEndpoints.PROJECT_BY_ID)
                .then();
    }
}
