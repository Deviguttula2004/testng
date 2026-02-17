package pack;

import org.testng.annotations.Test;

public class groupsTest {
  @Test(groups= {"devi"})
  public void f() {
	  System.out.println("first testcase");
  }
  @Test
  public void f1() {
	  System.out.println("second testcase");
  }
}
