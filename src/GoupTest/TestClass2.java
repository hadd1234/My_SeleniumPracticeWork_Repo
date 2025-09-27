package GoupTest;

import org.testng.annotations.Test;

public class TestClass2 
{
	@Test(groups = {"smoke", "ios.snoke"})
	public void testMethod5()
	{
		System.out.println("TestClass2 >> testMethod5 >>"+Thread.currentThread().getId());
	}
	@Test(groups = {"smoke", "regression", "sanity", "windows.sanity"})
	public void testMethod6()
	{
		System.out.println("TestClass2 >> testMethod6 >>"+Thread.currentThread().getId());
	}
	@Test(groups = {"sanity", "ios.sanity"})
	public void testMethod7()
	{
		System.out.println("TestClass2 >> testMethod7 >>"+Thread.currentThread().getId());
	}
	@Test
	public void testMethod8()
	{
		System.out.println("TestClass2 >> testMethod8 >>"+Thread.currentThread().getId());
	}
	

}
