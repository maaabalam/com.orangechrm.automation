package com.orangehrm.utilities;

public final class EmployeeIdValidator {
	private EmployeeIdValidator() {
	}

	public static void validate(String employeeId) {
		if (employeeId == null || !employeeId.matches("[0-9]{1,9}")) {
			throw new IllegalArgumentException("Employee ID must contain between 1 and 9 digits");
		}
	}
}
