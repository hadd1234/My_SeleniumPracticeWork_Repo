package PriorityTest;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class TestClass1
{
	@Ignore
	@Test
	public void testMethod1()
	{
		System.out.println("TestClass1 >> testMethod1 >>"+Thread.currentThread().getId());
	}
	@Test (enabled = false)
	public void testMethod2()
	{
		System.out.println("TestClass1 >> testMethod2 >>"+Thread.currentThread().getId());
	}
	@Test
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
