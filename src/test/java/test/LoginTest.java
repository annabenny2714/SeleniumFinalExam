package test;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.BaseClass;

public class LoginTest extends BaseClass {

@Test(priority=1)
public void Urlverification() {
String url=driver.getCurrentUrl();
System.out.println("current url is"+url);
Assert.assertTrue(url.contains("www.houseofem5.com/account"));
}
@Test(priority=2)
public void loginverification() throws InterruptedException {
lp.Clicklogin("Demouserbot07@gmail.com","123123");
String url =driver.getCurrentUrl();
System.out.println("Url after login is"+url);
Assert.assertTrue(url.contains("account"));
}


}
 
 