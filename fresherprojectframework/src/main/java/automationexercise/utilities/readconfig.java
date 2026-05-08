package automationexercise.utilities;


	

	import java.io.FileInputStream;
	import java.io.IOException;
	import java.util.Properties;

	public class readconfig {
		Properties prop;
		
		public readconfig() throws IOException {
			FileInputStream fis = new FileInputStream("./src/test/resources/TestData.Properties");
			prop = new Properties();
			prop.load(fis);
			
		}
		
		public String readProperty(String key) {
			return prop.getProperty(key);
		}

	}

