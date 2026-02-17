package task;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class annotations {
  @Test
  public void f() {
	  System.out.println("eleven");
  }
  @BeforeMethod
  public void beforeMethod() {
	  System.out.println("mike");
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("lucus");
  }

  @BeforeClass
  public void beforeClass() {
	  System.out.println("max");
  }

  @AfterClass
  public void afterClass() {
	  System.out.println("dustin");
  }

  @BeforeTest
  public void beforeTest() {
	  System.out.println("steve");
  }
  

  @AfterTest
  public void afterTest() {
	  System.out.println("nancy");
  }

  @BeforeSuite
  public void beforeSuite() {
	  System.out.println("johnathan");
  }

  @AfterSuite
  public void afterSuite() {
	  System.out.println("robinjava.lang.String");
  }

}
