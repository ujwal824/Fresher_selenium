package automationexercise.utilities;
import org.openqa.selenium.WebDriver;
public class browseractions {
	

	


		private WebDriver driver;
		
		public browseractions(WebDriver driver) {
			this.driver = driver;
		}
		
		public void enterUrl(String url) {
			driver.get(url);
		}
		
		public void closeBrowser() {
			driver.quit();
		}
		
		public void maximizeBrowser() {
			driver.manage().window().maximize();
		}

	}

