package com.test.maventest;

import java.time.Duration;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AlertsTest {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		WebElement alertButton =  driver.findElement(By.xpath("//button[text()='Click for JS Alert']"));
		alertButton.click();
		Thread.sleep(3000);
		
		Alert simpleAlert = driver.switchTo().alert();
		simpleAlert.accept();
		
		WebElement alertButton1 =  driver.findElement(By.xpath("//button[text()='Click for JS Confirm']"));
		alertButton1.click();
		Thread.sleep(3000);
		
		Alert simpleAlert1 = driver.switchTo().alert();
		simpleAlert1.dismiss();
		Thread.sleep(3000);
		
		WebElement alertButton3 =  driver.findElement(By.xpath("//button[text()='Click for JS Prompt']"));
		alertButton3.click();
		Thread.sleep(3000);
		
		Alert simpleAlert3 = driver.switchTo().alert();
		
		simpleAlert3.sendKeys("Jk alert text");
		simpleAlert3.accept();	
		
		Thread.sleep(3000);
		
		
		driver.quit();
		
	}
	
	@Test
	public void Test() {
		System.out.println("Checking for the Maven Bild");
	}

}
