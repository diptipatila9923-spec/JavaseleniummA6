package org.automation.testNGAnnotation;

import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
*
import org.testng.annotations.BeforeTest;
import org.testng.annotations.BeforeSuite;
public class ConfigurationAnnotations {
  @Test
  public void testCase1()
  {
	 Reporter.log("This is @test method1",true);
  }
  @BeforeMethod
  public void beforeMethod()
  {
	  Reporter.log("This is @BeforeMethod method",true);
  }
  @BeforeClass
  public void beforeClass()
  {
	  Reporter.log("This is @BeforeClass method",true);
  }
  @BeforeTest
  public void beforeTest()
  {
	  Reporter.log("This is @BeforeTest method",true);
  }
  @BeforeSuite
  public void beforeSuite()
  {
	  Reporter.log("This is @BeforeSuite method",true);
  }
}
  