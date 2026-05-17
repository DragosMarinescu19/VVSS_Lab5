package vvss.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.annotations.DefaultUrl;
import net.thucydides.core.pages.PageObject;

// Autentificarea HTTP Basic este rezolvată direct în URL
@DefaultUrl("https://vvss:strugure@scs.ubbcluj.ro/vvta/net2ftp/index.php")
public class Net2FtpLoginPage extends PageObject {

    @FindBy(name = "ftpserver")
    private WebElementFacade serverInput;

    @FindBy(name = "username")
    private WebElementFacade usernameInput;

    @FindBy(name = "password")
    private WebElementFacade passwordInput;

    @FindBy(css = "input[value='Login']")
    private WebElementFacade loginButton;

    @FindBy(css = ".error-box")
    private WebElementFacade errorMessage;

    public void enterCredentials(String server, String user, String pass) {
        serverInput.clear();
        serverInput.type(server);
        usernameInput.type(user);
        passwordInput.type(pass);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public String getErrorMessage() {
        return errorMessage.getText();
    }
}