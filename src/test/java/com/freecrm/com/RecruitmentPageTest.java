package com.freecrm.com;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RecruitmentPageTest extends TestBase {

	@Test
	public void recruitmentOpensCandidatesPage() throws IOException {
		Assert.assertTrue(loginToOrangeHrm().openRecruitmentPage().isCandidatesPageDisplayed(),
				"Recruitment should open the Candidates page");
	}

	@Test
	public void candidateFormRequiresMandatoryFields() throws IOException {
		Assert.assertTrue(loginToOrangeHrm().openRecruitmentPage().candidateFormShowsRequiredValidation(),
				"Submitting an empty candidate form should display required-field validation");
	}
}
