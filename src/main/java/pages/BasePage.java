package pages;

public abstract class BasePage {

    public static final String BASE_URL = "https://app.qase.io";

    public abstract BasePage openPage();

    public abstract BasePage isPageOpened();
}
