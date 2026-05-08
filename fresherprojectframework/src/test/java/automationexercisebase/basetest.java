package automationexercisebase;
	import java.io.IOException;
	//import java.net.http.WebSocket;

	import org.openqa.selenium.WebDriver;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;

	import automationexercise.browserfactory.driverfactory;
	import automationexercise.pageobjects.homepage;
	import automationexercise.pageobjects.testcasepage;
	import automationexercise.utilities.browseractions;
	import automationexercise.utilities.readconfig;
	public class basetest{
		private WebDriver driver;
		private driverfactory driverFactory;
		protected browseractions browserActions;
		protected readconfig readConfig;
		protected homepage homePage;
		protected testcasepage testCasesPage;
		
		@BeforeMethod
		public void launchBrowser() throws IOException {
			driverFactory = new driverfactory();
			readConfig = new readconfig();
			driver = driverFactory.initDriver("CHROME");
			browserActions = new browseractions(driver);
			browserActions.enterUrl(readConfig.readProperty("testurl"));
			homePage = new homepage(driver);
			
		}
		
		@AfterMethod
		public void terminateBrowser() {
			browserActions.closeBrowser();
		}

	
}
