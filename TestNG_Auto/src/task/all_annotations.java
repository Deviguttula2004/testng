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

public class all_annotations {
  @Test
  public void f() {
	  System.out.println("damon salavatore");
  }
  @BeforeMethod
  public void beforeMethod() {
	  System.out.println("stefen salavatore");
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("elena glibert");
  }

  @BeforeClass
  public void beforeClass() {
	  System.out.println("klaus nikloson");
  }

  @AfterClass
  public void afterClass() {
	  System.out.println("elijah niklosan");
  }

  @BeforeTest
  public void beforeTest() {
	  System.out.println("rehbaka niklosan");
  }

  @AfterTest
  public void afterTest() {
	  System.out.println("bonnie ");
  }

  @BeforeSuite
  public void beforeSuite() {
	  System.out.println("carlione");
  }

  @AfterSuite
  public void afterSuite() {
	  System.out.println("katherien");
  }

}
