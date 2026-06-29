package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyAccountPage {
	WebDriver driver;
	 @FindBy(xpath="//*[@id=\"velaMegamenu\"]/nav/ul/li[1]/a[1]/span")
	 WebElement collections;
	 @FindBy(xpath="//*[@id=\"8873996091446\"]/div[1]/div[2]/div/div/div[2]/button")
	 WebElement firstperfume;              
	 
	 @FindBy(xpath="//span[@class='boost-sd__sorting-value']")
	 WebElement sortby; 
	 
	 @FindBy(xpath="//*[@id=\"sort-option-3\"]")
	 WebElement sortby3; 
	 
		public MyAccountPage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		
	public void clickcollections() {
	collections.click();	
	}
	public void clickfirstproduct() {
		firstperfume.click();	
		}
	
	public void clicksort() {
		sortby.click();	
		}
	public void select3rdoption(){
		
	}
	

}
