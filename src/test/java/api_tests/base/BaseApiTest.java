package api_tests.base;

import api_tests.client.ApiClient;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import config.TestConfig;

public abstract class BaseApiTest {
    protected static ApiClient apiClient;

    @BeforeAll
    static void initBaseUri() {
        RestAssured.baseURI = TestConfig.getApiBaseUrl();
    }

    @BeforeEach
    void initClient() {
        apiClient = new ApiClient();
    }
}
