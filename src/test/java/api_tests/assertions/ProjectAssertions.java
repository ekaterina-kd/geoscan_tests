package api_tests.assertions;

import api_tests.models.ModelProject;
import org.junit.jupiter.api.Assertions;

public final class ProjectAssertions {
    private ProjectAssertions(){}

    public static void assertProjectSchema(ModelProject project) {
        Assertions.assertNotNull(project);
        Assertions.assertNotNull(project.id);
        Assertions.assertNotNull(project.name);
        Assertions.assertNotNull(project.createdTime);
        Assertions.assertNotNull(project.modifiedTime);
        Assertions.assertNotNull(project.userId);
    }
}
