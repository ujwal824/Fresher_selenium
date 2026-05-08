package automationexercise.pageobjects;


	
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;

	public class homepage extends basepage {
		public homepage(WebDriver driver) {
			super(driver);
			// TODO Auto-generated constructor stub
		}

		final private By testCaseElement = By.xpath("(//a[@href='/test_cases'])[1]");
		
		
		
		public String validateHomepageTitle() {
			return driver.getTitle();
		}
		
		public testcasepage clickOnTestcasesBtn() {
			driver.findElement(testCaseElement).click();
			return new testcasepage(driver);
		}

	}

