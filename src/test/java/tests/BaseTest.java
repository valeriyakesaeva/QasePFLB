package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.selenide.AllureSelenide;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import pages.BasePage;
import pages.LoginPage;
import pages.ProjectPage;
import step.LoginStep;
import step.ProjectStep;
import utils.PropertyReader;

import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

@Log4j2
public class BaseTest {

    protected BasePage basePage;
    protected LoginStep loginStep;
    protected ProjectStep projectStep;

    protected String email = System.getProperty("qase.email", PropertyReader.getProperty("email"));
    protected String password = System.getProperty("qase.password", PropertyReader.getProperty("password"));

    protected boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true, description = "Настройка браузера")
    @Description("Настройка браузера")
    public void setUp() {
        log.info("Start browser setup. Headless: '{}'", headless);
        Configuration.browser = "chrome";
        Configuration.timeout = 10000;
        Configuration.pageLoadStrategy = "eager";
        Configuration.pageLoadTimeout = 30000;
        Configuration.baseUrl = "https://app.qase.io";
        Configuration.clickViaJs = true;
        Configuration.headless = headless;
        Configuration.screenshots = true;
        Configuration.savePageSource = true;
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
 //       options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-quic");
        options.addArguments("--ignore-certificate-errors");
        options.addArguments("--disable-dev-shm-usage");
        Configuration.browserCapabilities = options;

        SelenideLogger.addListener(
                "AllureSelenide",
                new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(true)
                        .includeSelenideSteps(false)
        );

        loginStep = new LoginStep(new LoginPage());
        projectStep = new ProjectStep(new ProjectPage());
    }

    @AfterMethod(alwaysRun = true, description = "Закрытие браузера")
    @Description("Закрытие браузера")
    public void quit() {
        Selenide.closeWebDriver();
        log.info("Browser was closed successfully");
        }
    }
