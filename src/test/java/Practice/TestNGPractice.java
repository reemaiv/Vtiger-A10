package Practice;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners(genericUtility.ListneresImplementation.class)
public class TestNGPractice {
	
	
	@Test(priority=1,invocationCount=0)
	public void createUser()
	{
		System.out.println("User created");
	}
	
	@Test(priority=2,dependsOnMethods= {"createUser","deleteUser"})
	public void modifyUser()
	{
		System.out.println("User Modified");
	}
	
	@Test(priority=3)
	public void deleteUser()
	{
		System.out.println("User Deleted");	
	}

}
