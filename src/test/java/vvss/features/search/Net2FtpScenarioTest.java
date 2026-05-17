package vvss.features.search;

import net.serenitybdd.junit.runners.SerenityRunner;
import net.thucydides.core.annotations.Managed;
import net.thucydides.core.annotations.Steps;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;
import vvss.steps.serenity.Net2FtpSteps;

@RunWith(SerenityRunner.class)
public class Net2FtpScenarioTest {

    @Managed(uniqueSession = true, driver = "chrome")
    public WebDriver webdriver;

    @Steps
    public Net2FtpSteps user;

    @Test
    public void fullEndToEndScenario() {
        user.openApplication();
        user.login("localhost", "vvta21", "vvta21");
        user.shouldSeeSuccessfulLogin();

        String folderName = "TestDir_" + System.currentTimeMillis();
        user.initiateCreateDirectory(folderName);

        user.shouldSeeDirectoryCreatedSuccess();

        user.back();
        user.shouldBeBackOnHomePage();
    }
}