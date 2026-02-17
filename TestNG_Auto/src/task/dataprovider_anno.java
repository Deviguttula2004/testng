package task;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class dataprovider_anno {
  @Test(dataProvider = "devi")
public void testmethod(String data) {
	  System.out.println("data is:"+data);

  }

  @DataProvider(name="devi")
  public Object[][] dataProviderMethod() {
    return new Object[][] {
       { "1. devi" },
       { "2. kumari" }
    };
  }
}
