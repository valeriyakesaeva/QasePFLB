package step;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;

@Log4j2
public class LoginStep {
    LoginPage loginPage;

    public LoginStep(LoginPage loginPage) {
        this.loginPage = loginPage;
        log.info("LoginStep object was created");
    }

    public void auth(String email, String password) {
        Allure.step("Авторизация в Qase", () -> {
            log.info("Start authorization. Email: '{}'", email);
            loginPage
                    .openPage()
                    .acceptCookiesIfVisible()
                    .login(email, password)
                    .isPageOpened();
            log.info("Authorization finished successfully. Email: '{}'", email);
        });
    }
}

