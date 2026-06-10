package pages;

import com.codeborne.selenide.Selenide;
import lombok.extern.log4j.Log4j2;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

@Log4j2
public class LoginPage extends BasePage {

    private final String EMAIL = "[name=email]";
    private final String PASSWORD = "[name=password]";
    private final String SIGN_IN = "Sign in";
    private final String CREATE_NEW_PROJECT = "Create new project";
    private final String ACCEPT_COOKIES = "#accept";

    @Override
    public LoginPage openPage() {
        Selenide.open("/login");
        return this;
    }

    public LoginPage login(String email, String password) {
        log.info("Log in with email: '{}'", email);

        $(EMAIL).setValue(email);
        $(PASSWORD).setValue(password);
        $(byText(SIGN_IN)).click();
        log.info("Sign in button clicked for email: '{}'", email);
        return this;
    }

    @Override
    public LoginPage isPageOpened() {
        $(byText(CREATE_NEW_PROJECT)).shouldBe(visible);
        return this;
    }

    public LoginPage acceptCookiesIfVisible() {

        log.info("Check cookies popup");

        if ($(ACCEPT_COOKIES).isDisplayed()) {
            $(ACCEPT_COOKIES).click();
            log.info("Cookies popup accepted");
        } else {
            log.info("Cookies popup is not displayed");
        }
            return this;
        }
    }
