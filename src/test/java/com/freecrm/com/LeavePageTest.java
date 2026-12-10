package com.freecrm.com;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LeavePageTest extends TestBase {

	@Test
	public void leaveOpensLeaveList() throws IOException {
		Assert.assertTrue(loginToOrangeHrm().openLeavePage().isLeaveListDisplayed(),
				"Leave should open the Leave List page");
	}
}
