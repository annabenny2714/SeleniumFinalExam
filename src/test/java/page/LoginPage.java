package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	//Email
	 @FindBy(id="CustomerEmail")
	 WebElement email;
	 //Password
	 @FindBy(id="CustomerPassword")
	 WebElement passwd;
	 //clicklogin
	 @FindBy(xpath="//*[@id=\"customer_login\"]/div/div[3]/input")
	 WebElement clicklogin; 
	 
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void Clicklogin(String mail, String pass) throws InterruptedException {
		email.clear();
		email.sendKeys(mail);
		passwd.clear();
		passwd.sendKeys(pass);
		clicklogin.click();
		Thread.sleep(2000);
		
	}

}
