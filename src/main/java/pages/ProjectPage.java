package pages;

import com.codeborne.selenide.Selenide;
import lombok.extern.log4j.Log4j2;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

@Log4j2
public class ProjectPage extends BasePage {

    private final String BUTTON_CREATE_NEW_PROJECT = "Create new project";
    private final String PROJECT_NAME = "#project-name";
    private final String PROJECT_CODE = "#project-code";
    private final String BUTTON_CREATE_PROJECT = "Create project";
    private final String REMOVE_PROJECT = "[data-testid=remove]";
    private final String DELETE_PROJECT = "//span[text()='Delete project']";

    @Override
    public ProjectPage openPage() {
        Selenide.open("/projects");
        return this;
    }

    public ProjectPage createNewProjects(String projectName, String projectCode) {
        $(byText(BUTTON_CREATE_NEW_PROJECT)).click();
        $(PROJECT_NAME).setValue(projectName);
        $(PROJECT_CODE).setValue(projectCode);
        $(byText(BUTTON_CREATE_PROJECT)).click();
        log.info("Create project button clicked. Project name: '{}'", projectName);
        return this;
    }

    public ProjectPage checkProjectCreated(String projectName) {
        $(byText(projectName)).shouldBe(visible);
        return this;
    }

    @Override
    public ProjectPage isPageOpened() {
        $(byText(BUTTON_CREATE_NEW_PROJECT)).shouldBe(visible);
        return this;
    }

    public ProjectPage deleteProject(String projectName) {
        $x("//button[@aria-label='Open action menu']").click();
        $(REMOVE_PROJECT).click();
        $x(DELETE_PROJECT).click();
        return this;
    }
    public ProjectPage checkProjectDeleted(String projectName) {

        $(byText(projectName)).should(disappear);

        log.info("Project was deleted successfully. Project name: '{}'", projectName);

        return this;
    }
}
