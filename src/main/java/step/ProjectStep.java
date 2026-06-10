package step;

import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import pages.ProjectPage;

@Log4j2
public class ProjectStep {
    ProjectPage projectPage;

    public ProjectStep(ProjectPage projectPage) {
        this.projectPage = projectPage;
        log.info("ProjectStep object was created");
    }

    @Step("Создание проекта с названием: {projectName} и кодом: {projectCode}")
    public void createNewProject(String projectName, String projectCode) {
        log.info("Start creating project. Name: '{}', code: '{}'", projectName, projectCode);
        projectPage
                .openPage()
                .isPageOpened()
                .createNewProjects(projectName, projectCode)
                .checkProjectCreated(projectName);
        log.info("Project created and checked successfully. Name: '{}'", projectName);
    }

    @Step("Удаление проекта с названием: {projectName}")
    public void deleteProject(String projectName) {
        log.info("Start deleting project. Name: '{}'", projectName);

        projectPage
                .openPage()
                .deleteProject(projectName)
                .checkProjectDeleted(projectName);

        log.info("Project deleted and checked successfully. Name: '{}'", projectName);
    }
}