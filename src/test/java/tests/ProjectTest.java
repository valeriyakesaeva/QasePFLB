package tests;

import com.codeborne.selenide.selector.ByText;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class ProjectTest extends BaseTest {

    @Test(description = "Создание и удаление проекта")
    public void checkCreateAndDeleteProject() {
        String projectName = "PFLB";
        String projectCode = "PFLB";

        loginStep.auth(email, password);
        projectStep.createNewProject(projectName, projectCode);
        projectStep.deleteProject(projectName);

    }
}
