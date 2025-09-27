package Listeners;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class TestClass 
{
	
	@Test
	public void testMethod1()
	{
		System.out.println("I am in testMethod1");
	}
	@Test
	public void testMethod2()
	{
		System.out.println("I am in testMethod2");
		Assert.assertTrue(false);
	}
	@Test(timeOut = 1000)
	public void testMethod3() throws InterruptedException
	{
		Thread.sleep(2000);
		System.out.println("I am in testMethod3");
	}
	@Test(dependsOnMethods = "testMethod3")
	public void testMethod4()
	{
		System.out.println("I am in testMethod4");
	}
}
