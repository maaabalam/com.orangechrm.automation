package com.freecrm.com;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangeHRMpage.RecruitmentPage;

public class RecruitmentPageTest extends BasePageTest {

	@Test
	public void recruitmentOpensCandidatesPage() {
		RecruitmentPage recruitmentPage = homePage.openRecruitmentPage();
		Assert.assertTrue(recruitmentPage.isCandidatesPageDisplayed(),
				"Recruitment should open the Candidates page");
	}
}
