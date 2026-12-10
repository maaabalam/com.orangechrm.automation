package com.orangeHRMpage;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage{
	private final WebDriver driver;
	
	@FindBy(xpath="//div[@class='oxd-topbar-header-title']//h6")
	private WebElement sTitle;
	
	@FindBy(xpath="//ul[@class= 'oxd-main-menu']//span")
	List<WebElement> sLeftHandMenus;
	
	public HomePage(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public boolean isDashboardDisplayed() {
		String title = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOf(sTitle))
				.getText();
		return title.equals("Dashboard");
	}

	public String openModule(String moduleName) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		String previousTitle = wait.until(ExpectedConditions.visibilityOf(sTitle)).getText().trim();
		if (previousTitle.equals(moduleName)) {
			return previousTitle;
		}
		By moduleLink = By.xpath("//ul[contains(@class, 'oxd-main-menu')]//span[normalize-space()='"
				+ moduleName + "']/parent::a");
		wait.until(ExpectedConditions.elementToBeClickable(moduleLink)).click();

		return wait.until(webDriver -> {
			String title = webDriver.findElement(By.xpath("//div[@class='oxd-topbar-header-title']//h6"))
					.getText().trim();
			return !title.isEmpty() && !title.equals(previousTitle) ? title : null;
		});
	}

	public AdminPage openAdminPage() {
		openModule("Admin");
		return new AdminPage(driver);
	}

	public PIMPage openPIMPage() {
		openModule("PIM");
		return new PIMPage(driver);
	}

	public RecruitmentPage openRecruitmentPage() {
		openModule("Recruitment");
		return new RecruitmentPage(driver);
	}

	public DirectoryPage openDirectoryPage() {
		openModule("Directory");
		return new DirectoryPage(driver);
	}

	public LeavePage openLeavePage() {
		openModule("Leave");
		return new LeavePage(driver);
	}

	public TimePage openTimePage() {
		openModule("Time");
		return new TimePage(driver);
	}
	
	public boolean VerifyLeftHandMenuPresent() {
		List<String> sExpectedMenus = List.of("Admin", "PIM", "Leave", "Time", "Recruitment", "My Info", "Performance", "Dashboard", "Directory", "Maintenance", "Claim", "Buzz");
		List<String> sActualLeftHandMenusn = new ArrayList<>();
		
		for (WebElement sLHM: sLeftHandMenus) {
			String menuText = sLHM.getText();
			if (menuText != null && !menuText.trim().isEmpty()) {
				sActualLeftHandMenusn.add(menuText.trim());
			}
		}
		return sExpectedMenus.equals(sActualLeftHandMenusn);
	}
}