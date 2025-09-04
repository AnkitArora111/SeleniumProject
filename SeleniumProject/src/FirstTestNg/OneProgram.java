package FirstTestNg;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class OneProgram {
	
	@BeforeSuite
	public void BS()
	{
		System.out.println("Before suite execution");
	}

	@BeforeTest
	public void BT()
	
	{
		System.out.println("Before test Execution");		
	}
	@BeforeClass
	public void BC()
	{
		System.out.println("Before class Execution");
	}
	@BeforeMethod
	public void BM()
	{
		System.out.println("Before Method Execution");
	}
	@Test
	public void Test()
	{
		System.out.println("Test Execution");
	}
	@AfterMethod()
	public void AM()
	{
		System.out.println("After Method Execution");
	}
	@AfterClass()
	public void AC()
	{
		System.out.println("After Class Execution");
	}
	@AfterTest()
	public void AT()
	{
		System.out.println("After Test Execution");
	}
	@AfterSuite()
	public void AS()
	{
		System.out.println("After Suite Execution");
	}
}
