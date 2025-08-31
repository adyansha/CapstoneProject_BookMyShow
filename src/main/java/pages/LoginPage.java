package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//input[@placeholder='Search for your city']")
    private WebElement citySearchBox;

    @FindBy(xpath = "//div[contains(@class,'sc-fv93km-0')]//div[1]//div[1]")
    private WebElement firstSuggestedCity;

    @FindBy(xpath = "//div[text()='Sign in']")
    private WebElement loginIcon;

    @FindBy(id = "userMobileNumber")
    private WebElement mobileField;

    @FindBy(xpath = "//div[text()='Continue']")
    private WebElement continueBtn;

    @FindBy(xpath = "//div[contains(@class,'sc-zgl7vj-7') and contains(@class,'iFxnzW')]" )
    private WebElement disabledContinueBtn;

    @FindBy(xpath = "//div[contains(@class,'sc-zgl7vj-7') and contains(@class,'cCdQFC')]" )
    private WebElement enabledContinueBtn;

    @FindBy(xpath = "//input[@type='tel']" )
    List<WebElement> otpField;

    @FindBy(xpath = "//div[text()='Invalid mobile number']" )
    private WebElement errMsg;

    @FindBy(xpath = "//div[contains(@class,'sc-1ydq0aj-6')]" )
    private WebElement closePopupButton;

    @FindBy(xpath = "//div[contains(@class,'sc-1ydq0aj-0')]" )
    private WebElement popupBackBtn;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void selectCity(String cityName) {
        wait.until(ExpectedConditions.elementToBeClickable(citySearchBox)).clear();
        citySearchBox.sendKeys(cityName);
        wait.until(ExpectedConditions.elementToBeClickable(firstSuggestedCity)).click();
    }

    public void goToLoginPage() {
        wait.until(ExpectedConditions.elementToBeClickable(loginIcon)).click();
    }

    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
    }

    public boolean verifyOTPBoxIsVisible() {
        return wait.until(ExpectedConditions.visibilityOfAllElements(otpField)).size() > 0;
    }

    public void backToLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(popupBackBtn)).click();
    }

    public String verifyErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(errMsg)).getText();
    }

    public boolean isMobileNumberFieldVisible() {
        return wait.until(ExpectedConditions.visibilityOf(mobileField)).isDisplayed();
    }

    public boolean isContinueButtonVisible() {
        try {
            return continueBtn.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

//    public boolean isContinueButtonDisbled() {
//        try {
//            return disabledContinueBtn.isDisplayed();
//        } catch (Exception e) {
//            return false;
//        }
//    }

//    public boolean isContinueButtonEnabled() {
//        try {
//            return enabledContinueBtn.isDisplayed();
//        } catch (Exception e) {
//            return false;
//        }
//    }

    public void enterMobileNumber(String number) throws InterruptedException {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userMobileNumber")));
        // Clear using JS to avoid masking/formatting issues
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = '';", field);
        field.sendKeys(number);
    }

    public void closeLoginPopup() {
        wait.until(ExpectedConditions.elementToBeClickable(closePopupButton)).click();
    }
}
