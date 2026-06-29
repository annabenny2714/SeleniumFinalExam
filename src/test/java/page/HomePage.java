package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
 WebDriver driver;
 @FindBy(xpath="//*[@id=\"velaHeader\"]/section/div[2]/div/div/div[4]/div[3]/ul/li[1]/a")
 WebElement Loginicon;
 @FindBy(xpath=" //*[@id=\"velaHeader\"]/section/div[2]/div/div/div[3]/h1/a/div/div/img")
 WebElement pagetitle;              
 
 
 
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
  public String gettitle() {
	  return pagetitle.getText() ;
	  
  }
  
  public void clicklogin() {
	  Loginicon.click();
  }
}
