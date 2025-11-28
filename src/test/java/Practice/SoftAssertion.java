package Practice;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {

	@Test
	
	public void strictLevelSoftAssertion()
	{
		String expectedValue="Reema";
		String actualValue="Reema";
		System.out.println("Strict level soft assertion starts");
		SoftAssert s=new SoftAssert();
		s.assertEquals(actualValue,expectedValue);
		s.assertTrue(actualValue.equals(expectedValue));
		
		//Assert.assertEquals(actualValue.equals(expectedValue),true);
		Assert.assertFalse(!actualValue.equals(expectedValue));
		//Assert.assertTrue(actualValue.equals(expectedValue));
		//Assert.assertNotEquals(actualValue,expectedValue);
		s.assertAll();
		System.out.println("Strict level hard assertion fails");
	}
	
	@Test
	
	public void containsLevelSoftAssertion()
	{
		String expectedValue="ree";
		String actualValue="Hello";
		System.out.println("Contains level soft assertion starts");
		SoftAssert s=new SoftAssert();
		s.assertTrue(actualValue.contains(expectedValue));
		
		System.out.println("Strict level hard assertion ends");
		
		s.assertEquals(actualValue.contains(expectedValue),true);
		//Assert.assertFalse(!actualValue.equals(expectedValue));
		//Assert.assertTrue(actualValue.equals(expectedValue));
		//Assert.assertNotEquals(actualValue,expectedValue);
		
		System.out.println("Strict level hard assertion fails");
		s.assertAll();
	}
}
