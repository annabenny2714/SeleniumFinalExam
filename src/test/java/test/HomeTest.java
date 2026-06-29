package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;

public class HomeTest extends BaseClass {

@Test(priority=1)
public void titleverification() {
String title=driver.getTitle();
System.out.println("Title of HomePage is"+title);
Assert.assertTrue(title.contains("Best Body Perfume Brand for Men and Women Online in India - Houseof EM5"));
}
@Test(priority=2)
public void clicklogin() {
hp.clicklogin();
String url =driver.getCurrentUrl();
System.out.println("Url after login is"+url);
Assert.assertTrue(url.contains("login"));
}


}
