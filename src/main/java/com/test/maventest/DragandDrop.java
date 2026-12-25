package com.test.maventest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragandDrop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		try {
			
			driver.get("https://jqueryui.com/droppable/");
		    WebElement frame =	driver.findElement(By.className("demo-frame"));
			
			driver.switchTo().frame(frame);
			
			WebElement dragableSource = driver.findElement(By.id("draggable"));
			WebElement dropableDest = driver.findElement(By.id("droppable"));
			
			Actions action = new Actions(driver);
			action.dragAndDrop(dragableSource, dropableDest).perform();			
			Thread.sleep(3000);
		
		}
		finally{
			driver.quit();
			
		}

	}

}
