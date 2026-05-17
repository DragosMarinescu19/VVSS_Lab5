package vvss.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.pages.PageObject;

public class Net2FtpHomePage extends PageObject {

    // Check with Inspect Element
    @FindBy(css = "input[value='New dir']")
    private WebElementFacade newDirButton;

    @FindBy(css = "input[name='newNames[1]']")
    private WebElementFacade directoryNameInput;

    @FindBy(css = "a[title='Submit (accesskey v)']") // Butonul de confirmare a creării
    private WebElementFacade submitNewDirButton;

    @FindBy(xpath = "//a[contains(text(), 'Up ..')]")
    private WebElementFacade upDirectoryLink;

    @FindBy(css = "a[title='Back (accesskey b)']")
    private WebElementFacade backLink;

    @FindBy(xpath = "//*[contains(., 'successfully created.')]")
    private WebElementFacade successIndicator;

    public boolean isUpDirectoryLinkVisible() {
        return upDirectoryLink.isVisible();
    }
    public boolean isSuccessIndicatorVisible() {
        return successIndicator.isVisible();
    }

    public void enterDirectoryName(String dirName) {
        directoryNameInput.type(dirName);
    }
    public void clickSubmit() {
        submitNewDirButton.click();
    }

    public void clickNewDir() {
        newDirButton.click();
    }

    public void clickBack() {
        backLink.click();
    }
}