package vvss.steps.serenity;

import net.thucydides.core.annotations.Step;
import vvss.pages.Net2FtpHomePage;
import vvss.pages.Net2FtpLoginPage;
import static org.junit.Assert.assertTrue;

public class Net2FtpSteps {

    Net2FtpLoginPage loginPage;
    Net2FtpHomePage homePage;

    @Step("Deschide aplicatia net2ftp")
    public void openApplication() {
        loginPage.open();
    }

    @Step("Introduce credentialele FTP - Server: {0}, User: {1}")
    public void login(String server, String user, String pass) {
        loginPage.enterCredentials(server, user, pass);
        loginPage.clickLogin();
    }

    @Step("Verifica autentificarea cu succes")
    public void shouldSeeSuccessfulLogin() {
        assertTrue("Autentificarea a eșuat sau interfața principala nu s-a încărcat.",
                homePage.isUpDirectoryLinkVisible());
    }

    @Step("Verifica afisarea erorii de login")
    public void shouldSeeLoginError(String expectedMessage) {
        String errorText = loginPage.getErrorMessage();
        assertTrue("Eroarea așteptată nu a fost afișată. Text găsit: " + errorText,
                errorText.contains(expectedMessage));
    }


    @Step("Initiaza crearea unui nou director")
    public void initiateCreateDirectory(String dirName) {
        homePage.clickNewDir();
        homePage.enterDirectoryName(dirName);
        homePage.clickSubmit();
    }

    @Step("Verifica daca directorul a fost creat cu succes")
    public void shouldSeeDirectoryCreatedSuccess() {
        assertTrue("Mesajul de succes pentru crearea directorului nu a apărut.",
                homePage.isSuccessIndicatorVisible());
    }

    @Step("Buton Inapoi")
    public void back() {
        homePage.clickBack();
    }

    @Step("Verifica daca am revenit pe pagina principala (Home)")
    public void shouldBeBackOnHomePage() {
        assertTrue("Nu am revenit pe pagina principală după apăsarea butonului Back.",
                homePage.isUpDirectoryLinkVisible());
    }
}