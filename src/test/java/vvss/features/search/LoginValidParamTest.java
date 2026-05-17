package vvss.features.search;

import net.serenitybdd.junit.runners.SerenityParameterizedRunner;
import net.thucydides.core.annotations.Managed;
import net.thucydides.core.annotations.Steps;
import net.thucydides.junit.annotations.UseTestDataFrom;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;
import vvss.steps.serenity.Net2FtpSteps;

@RunWith(SerenityParameterizedRunner.class)
@UseTestDataFrom("src/test/resources/features/search/valid_login.csv")
public class LoginValidParamTest {

    @Managed(uniqueSession = true, driver = "chrome")
    public WebDriver webdriver;

    @Steps
    public Net2FtpSteps user;

    public String server;
    public String username;
    public String password;

    @Test
    public void validLoginTest() {
        user.openApplication();
        user.login(server, username, password);
        user.shouldSeeSuccessfulLogin();
    }
}