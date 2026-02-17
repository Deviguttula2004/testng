package task;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class type {
  @Test
  public void f() {
	  System.out.println("FIRST");
  }
  @BeforeTest
  public void beforeTest() {
	  System.out.println("second");
  }

  @AfterTest
  public void afterTest() {
	  System.out.println("three");
  }

  @BeforeSuite
  public void beforeSuite() {
	  System.out.println("four");
  }

  @AfterSuite
  public void afterSuite() {
	  System.out.println("five");
  }

}
