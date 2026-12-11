package com.orangeHRMpage;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

import com.orangehrm.Driverutility.Base;

public class HomePage extends Base {
	private static final By PAGE_TITLE = By.cssSelector(".oxd-topbar-header-title h6");
	private static final By LEFT_MENU_ITEMS = By.cssSelector(".oxd-main-menu span");
	private static final By DASHBOARD_WIDGET_TITLES = By.cssSelector(".orangehrm-dashboard-widget-name");
	
	public HomePage(WebDriver driver){
		super(driver);
	}
	
	public boolean isDashboardDisplayed() {
		return getText(PAGE_TITLE).equals("Dashboard");
	}

	public boolean areDashboardWidgetsDisplayed() {
		List<String> widgetTitles = getAllVisibleText(DASHBOARD_WIDGET_TITLES);
		return widgetTitles.contains("Time at Work") && widgetTitles.contains("My Actions");
	}

	public String openModule(String moduleName) {
		String previousTitle = getText(PAGE_TITLE).trim();
		if (previousTitle.equals(moduleName)) {
			return previousTitle;
		}
		By moduleLink = By.xpath("//ul[contains(@class, 'oxd-main-menu')]//span[normalize-space()='"
				+ moduleName + "']/parent::a");
		clickOn(moduleLink);
		waitForText(PAGE_TITLE, moduleName);
		return getText(PAGE_TITLE).trim();
	}

	public AdminPage openAdminPage() {
		openModule("Admin");
		return new AdminPage(getDriver());
	}

	public PIMPage openPIMPage() {
		openModule("PIM");
		return new PIMPage(getDriver());
	}

	public RecruitmentPage openRecruitmentPage() {
		openModule("Recruitment");
		return new RecruitmentPage(getDriver());
	}

	public DirectoryPage openDirectoryPage() {
		openModule("Directory");
		return new DirectoryPage(getDriver());
	}

	public LeavePage openLeavePage() {
		openModule("Leave");
		return new LeavePage(getDriver());
	}

	public TimePage openTimePage() {
		openModule("Time");
		return new TimePage(getDriver());
	}
	
	public boolean VerifyLeftHandMenuPresent() {
		List<String> sExpectedMenus = List.of("Admin", "PIM", "Leave", "Time", "Recruitment", "My Info", "Performance", "Dashboard", "Directory", "Maintenance", "Claim", "Buzz");
		List<String> sActualLeftHandMenusn = new ArrayList<>();

		for (String menuText : getAllVisibleText(LEFT_MENU_ITEMS)) {
			if (menuText != null && !menuText.trim().isEmpty()) {
				sActualLeftHandMenusn.add(menuText.trim());
			}
		}
		return sExpectedMenus.equals(sActualLeftHandMenusn);
	}
}