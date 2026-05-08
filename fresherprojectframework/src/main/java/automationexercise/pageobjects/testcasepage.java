package automationexercise.pageobjects;


	

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;

	public class testcasepage extends basepage {
		final private By pageHeading = By.xpath("//h2[@class ='title text-center']");
		
		public testcasepage(WebDriver driver) {
			super(driver);
		
		}
		
		public boolean validateTestcasesheading() {
			return driver.findElement(pageHeading).isDisplayed();
		}
		

	}

