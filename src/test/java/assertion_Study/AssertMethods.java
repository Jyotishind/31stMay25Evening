package assertion_Study;

import org.assertj.core.api.AssertDelegateTarget;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertMethods {
	@Test
	public void a() {
		String a = "Test1";
		String b = "Test";
		Assert.assertEquals(a,b, "a and b are not equal Tc failed");
	}
	@Test
	public void b() {
		String c = "Manual";
		String d = "manual";
		Assert.assertNotEquals(c, d,"c and d are equal Tc failed");
	}
	@Test
	public void c() {
		boolean result = true;
		Assert.assertTrue(result, "result is false Tc failed");
	}
	@Test
	public void d() {
		boolean result1 = false;
		Assert.assertFalse(result1, "result is true Tc failed");
	}
	@Test
	public void e() {
		String value = null;
		Assert.assertNotNull(value, "value is null Tc is failed");
	}
	@Test
	public void f() {
		String value1="abc";
		Assert.assertNull(value1, "value1 is not null Tc is failed");
	}
//	 fail()= used to Intentionally fail the test method for testing purpose
	
	
//  @Test
//  public void f() {
//	  
//  }
}
