package com.freecrm.com;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangeHRMpage.TimePage;

public class TimePageTest extends BasePageTest {

	@Test
	public void timeModuleOpens() {
		TimePage timePage = homePage.openTimePage();
		Assert.assertTrue(timePage.isTimePageDisplayed(),
				"Time module should be displayed");
	}
}
