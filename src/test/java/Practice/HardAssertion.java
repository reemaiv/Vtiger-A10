package Practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion {

	@Test
	
	public void strictLevelHardAssertion()
	{
		String expectedValue="Reema";
		String actualValue="Reemmmma";
		System.out.println("Strict level hard assertion starts");
		//Assert.assertEquals(actualValue,expectedValue);
		//Assert.assertEquals(actualValue.equals(expectedValue),true);
		Assert.assertFalse(!actualValue.equals(expectedValue));
		//Assert.assertTrue(actualValue.equals(expectedValue));
		//Assert.assertNotEquals(actualValue,expectedValue);
		System.out.println("Strict level hard assertion fails");
		
	}
	
	@Test
	
	public void partialLevelHardAssertion()
	{
		String expectedValue="Ree";
		String actualValue="Reema";
		System.out.println("Contains level hard assertion starts");
		Assert.assertEquals(actualValue.contains(expectedValue),true);
		//Assert.assertFalse(!actualValue.contains(expectedValue));
		//Assert.assertTrue(actualValue.contains(expectedValue));
		//Assert.assertNotEquals(actualValue,expectedValue);
		System.out.println("Strict level hard assertion fails");
		
	}
	
	
	
}
