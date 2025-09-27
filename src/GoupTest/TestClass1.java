package GoupTest;

import org.testng.annotations.Test;
@Test(groups = {"all"})
public class TestClass1
{
	@Test (groups = {"smoke", "windows.smoke"})
	public void testMethod1()
	{
		System.out.println("TestClass1 >> testMethod1 >>"+Thread.currentThread().getId());
	}
	@Test (groups = {"smoke", "functional", "sanity", "ios.smoke"})
	public void testMethod2()
	{
		System.out.println("TestClass1 >> testMethod2 >>"+Thread.currentThread().getId());
	}
	@Test (groups = {"regression", "windows.regression"})
	public void testMethod3()
	{
		System.out.println("TestClass1 >> testMethod3 >>"+Thread.currentThread().getId());
	}
	@Test
	public void testMethod4()
	{
		System.out.println("TestClass1 >> testMethod4 >>"+Thread.currentThread().getId());
	}
	

}
