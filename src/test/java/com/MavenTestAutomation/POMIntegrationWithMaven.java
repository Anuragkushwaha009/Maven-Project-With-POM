package com.MavenTestAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class POMIntegrationWithMaven {
	WebDriver driver;
	String ChromeBaseUrl = "https://www.selenium.dev/downloads/";
	String FirefoxBaseUrl = "https://www.hollandandbarrett.com/";
	String EdgeBaseUrl= "https://testing.org/";
	
	
	
	@Test(priority = 0)
	public void ChromeTest() {
		System.setProperty("webdriver.chrome.driver", "D:\\SeleniumCompletePrograms\\BootCampMavenInstallation\\ChromeDriverJars\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(ChromeBaseUrl);
		
		String expectedTitle ="Downloads | Selenium";
		String actualTitle = driver.getTitle();
		String url = driver.getCurrentUrl();
		int urllength= url.length();
		System.out.println(url);
		System.out.println(urllength);
		
		if(expectedTitle.equals(actualTitle)) {
			System.out.println("Title mathced. You did a wonderfull job!");
		}else {
			System.out.println("Title not matched.");
		}
		System.out.println(actualTitle);
		
		String actualURL =url;
		String expectedURL = driver.getCurrentUrl();
		driver.navigate().refresh();
		if(actualURL.equals(expectedURL)) {
			System.out.println("URL matched:Test Script Passed :Did a wonderful Job....!");
		}else {
			System.out.println("URL not matched:Test Script Failed : ");
		}
		driver.quit();
		
		
		
	}
	@Test(priority = 1)
	public void FirefoxTest() {
		System.setProperty("webdriver.chrome.driver", "D:\\SeleniumCompletePrograms\\BootCampMavenInstallation\\EdgeDriverJars\\msedgedriver.exe");
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get(ChromeBaseUrl);
		
		String expectedTitle ="Downloads | Selenium";
		String actualTitle = driver.getTitle();
		String url = driver.getCurrentUrl();
		int urllength= url.length();
		System.out.println(url);
		System.out.println(urllength);
		
		if(expectedTitle.equals(actualTitle)) {
			System.out.println("Title mathced. You did a wonderfull job!");
		}else {
			System.out.println("Title not matched.");
		}
		System.out.println(actualTitle);
		
		String actualURL =url;
		String expectedURL = driver.getCurrentUrl();
		driver.navigate().refresh();
		if(actualURL.equals(expectedURL)) {
			System.out.println("URL matched:Test Script Passed :Did a wonderful Job....!");
		}else {
			System.out.println("URL not matched:Test Script Failed : ");
		}
		driver.quit();
	}
		
		
	
	@Test(priority = 2)
	public void IDLocator() {
		System.setProperty("webdriver.chrome.driver", "D:\\\\SeleniumCompletePrograms\\\\BootCampMavenInstallation\\\\ChromeDriverJars\\\\chromedriver.exe");
		ChromeDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.name("password")).sendKeys("Password123");
		driver.findElement(By.xpath("//button[@id='submit']")).click();
		
		driver.quit();
		
		
	}

}
