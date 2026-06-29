package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;

public class MyAccountTest extends BaseClass {

@Test(priority=1)
public void collections() {
ap.clickcollections();
}
@Test(priority=2)
public void firstproduct(){
ap.clickfirstproduct();
}
@Test(priority=3)
public void clicksort(){
ap.clicksort();
}


} 
