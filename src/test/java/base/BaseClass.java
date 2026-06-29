package base;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import page.HomePage;
import page.LoginPage;
import page.MyAccountPage;

public class BaseClass {
public static WebDriver driver;
public LoginPage lp;
public HomePage hp;
public MyAccountPage ap;

@BeforeTest
public void setup() {
ChromeOptions options = new ChromeOptions();	
options.addArguments("--incognito");
driver=new ChromeDriver(options);
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
driver.get("https://www.houseofem5.com/");
	
}
@BeforeMethod
public void methd(Method method) {
lp=new LoginPage(driver);
hp=new HomePage(driver);
ap= new MyAccountPage(driver);
}
@AfterTest
public void teardown() {
driver.quit();
}
}
