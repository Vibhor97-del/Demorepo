package PageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocator;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

import java.util.List;

public class LoginPage_PF {
    WebDriver driver;

    @FindBy(id ="user-name")
    WebElement txt_username;

    @FindBy(id = "password")
    WebElement txt_password;

    @FindBy(id = "login-button")
    WebElement btn_login;

   // @FindBy(partialLinkText = "")
    //List<WebElement> mylinks;

   // @FindBy(how = How.ID ,using = "user-name")
    //WebElement name;

    public LoginPage_PF(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);

        //AjaxElementLocatorFactory factory = new AjaxElementLocatorFactory(driver,30);
        //PageFactory.initElements(factory,this);

    }
    public void enterusername(String username){
        txt_username.sendKeys(username);

    }
    public void enterpassword(String password){
        txt_password.sendKeys(password);
    }
    public void clicklogin(){
        btn_login.click();
    }


}
