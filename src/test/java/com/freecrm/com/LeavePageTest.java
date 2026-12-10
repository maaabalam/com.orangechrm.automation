package com.freecrm.com;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangeHRMpage.LeavePage;

public class LeavePageTest extends BasePageTest {

	@Test
	public void leaveOpensLeaveList() {
		LeavePage leavePage = homePage.openLeavePage();
		Assert.assertTrue(leavePage.isLeaveListDisplayed(),
				"Leave should open the Leave List page");
	}
}
