package com.freecrm.com;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TimePageTest extends TestBase {

	@Test
	public void timeModuleOpens() throws IOException {
		Assert.assertTrue(loginToOrangeHrm().openTimePage().isTimePageDisplayed(),
				"Time module should be displayed");
	}
}
