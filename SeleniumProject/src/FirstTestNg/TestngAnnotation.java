package FirstTestNg;

import static org.testng.Assert.assertEquals;

import org.dataloader.impl.Assertions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestngAnnotation {

	@Test
	
	void testTitle()
	{
		String exp_Title = "opencart";
		String act_Title = "opencart";
		
//		assert.assertEquals(exp_Title,act_Title);
		Assert.assertEquals(exp_Title,act_Title);
		Assert.assertEquals(false,false);
	}

}
