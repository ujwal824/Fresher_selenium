package automationexercisetestcases;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import automationexercisebase.basetest;
import automationexercise.pageobjects.testcasepage;

public class testcase1  extends basetest{
	@Test
	public void validateTestCasePage() {
		String expectedHomePageTitle= readConfig.readProperty("expectedHomePageTitle");
		String actualTitle = homePage.validateHomepageTitle();
		Assert.assertEquals(actualTitle, expectedHomePageTitle);
		Reporter.log("TestCase1 validate with homepage displayed", true);
		testcasepage testCasePage = homePage.clickOnTestcasesBtn();
		Boolean ActualTestcasesHeading = testCasePage.validateTestcasesheading();
		Assert.assertTrue(ActualTestcasesHeading);
		Reporter.log("TestCase1 validated with testcasespage displayed",true);
		
		
		
		
		
	}

}
