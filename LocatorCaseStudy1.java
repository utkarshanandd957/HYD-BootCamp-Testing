package com.Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LocatorCaseStudy1 {
	WebDriver driver;

	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.navigate().to("https://www.login.hiox.com/register?referrer=easycalculation.com");
		driver.manage().window().maximize();

	}

	@Test
	public void locatorsID() {
		driver.findElement(By.id("xreg_usr")).sendKeys("Sunil");
		driver.findElement(By.id("xreg_email")).sendKeys("sunil123@gmail.com");
		driver.findElement(By.id("xreg_pass")).sendKeys("pass12345");
		driver.findElement(By.id("xreg_confirm")).sendKeys("pass12345");
		driver.findElement(By.id("xreg_cnt")).sendKeys("India");;
		driver.findElement(By.id("xreg_mob")).sendKeys("5996547976");

		String title = driver.getTitle();
		System.out.println("Page Title: " + title);
		String page = driver.getPageSource();
		System.out.println(page);
		String pageSource = driver.getPageSource();
		System.out.println("Page Source Length: " + pageSource.length());

	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
