package FirstTestNg;
	
	import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

	public class AnnotationDifferentInputs {


		
//		@DataProvider()
//		public Object[][] searchdetails1() //electronics
//		{
//			Object [][] data=new Object[5][1];
//			data[0][0]="mobiles";
//			data[1][0]="laptop";
//			data[2][0]="mouse";
//			data[3][0]="kayboard";
//			data[4][0]="tv";
//			return data;
//		
//		}
		@DataProvider()
		public Object[][] searchdetails2()//household items
		{
			Object [][] data=new Object[5][1];
			data[0][0]="slipper";
			data[1][0]="freeze";
			data[2][0]="grinder";
			data[3][0]="washing machine";
			data[4][0]="iron box";
			//return data;
			return data;
		
		}
	/*	@DataProvider()
		public  Object[][] throws FileNotFoundException//household items
		{
			FileInputStream fs=new FileInputStream("""");
			Workbook wb=		WorkbookFactory.create();
			String d1	=		wb.getsheet().getrow.getcell.getstringfcellvalue;
			String d2	=		wb.getsheet().getrow.getcell.getstringfcellvalue;
			String d3	=		wb.getsheet().getrow.getcell.getstringfcellvalue;
			String d4	=		wb.getsheet().getrow.getcell.getstringfcellvalue;
			String d5	=		wb.getsheet().getrow.getcell.getstringfcellvalue;

			Object [][] data=new Object[5][1];
			data[0][0]=d1;
			data[1][0]=d2;
			data[2][0]=d3;
			data[3][0]=d4;
			data[4][0]=d5;
			
			return data;
		
		}
		*/
		@Test(dataProvider="searchdetails2")
		public void testcase1_SearchingOnAmaozn(String input) throws InterruptedException
		{
			EdgeDriver driver=new EdgeDriver();
			driver.get("https://www.amazon.in");
			driver.manage().window().maximize();
			//driver.navigate().refresh();
			WebElement e1=		driver.findElement(By.id("twotabsearchtextbox"));
			e1.sendKeys(input+Keys.ENTER);
			Thread.sleep(2000);
			driver.quit();

	

}
}