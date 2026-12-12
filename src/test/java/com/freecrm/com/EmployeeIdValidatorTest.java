package com.freecrm.com;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangehrm.utilities.EmployeeIdValidator;

public class EmployeeIdValidatorTest {

	@Test
	public void acceptsEmployeeIdsWithUpToNineDigits() {
		EmployeeIdValidator.validate("123456789");
	}

	@Test
	public void rejectsEmployeeIdsWithTenDigits() {
		Assert.expectThrows(IllegalArgumentException.class,
				() -> EmployeeIdValidator.validate("1234567890"));
	}

	@Test
	public void rejectsNonNumericOrEmptyIds() {
		Assert.expectThrows(IllegalArgumentException.class, () -> EmployeeIdValidator.validate("12345A"));
		Assert.expectThrows(IllegalArgumentException.class, () -> EmployeeIdValidator.validate(""));
	}
}
