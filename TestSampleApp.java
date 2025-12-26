package com.ibm.webApp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class TestSampleApp {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(45));
		
		Actions acts = new Actions(driver);
		
		//JavascriptExecutor js = (JavascriptExecutor) driver;
		
		driver.get("https://practice.expandtesting.com/");
		
		WebElement Demos = driver.findElement(By.id("examples-dropdown"));
		if(Demos.isDisplayed()) {
			Thread.sleep(2000);
			acts.moveToElement(Demos).click().build().perform();
			driver.findElement(By.linkText("APIs")).click();
			System.out.println("Yeah its Working `~");
			
		}
		
		//driver.findElement(By.className("btn btn-sut d-lg-inline-block my-2 my-md-0 ms-md-3")).click();  Same class name bhut ka hai so chal nahi raha
		driver.findElement(By.linkText("Free ISTQB Mock Exams")).click();
		
		//js.executeScript("window.scrollBy(0,200)");
		
		/*
		 * WebElement Button =
		 * driver.findElement(By.id("btn btn-sut d-lg-inline-block my-2 my-md-0 ms-md-3"
		 * ));
		 * 
		 * 
		 * Action a = acts.moveToElement(Button).click().build();
		 */
		
		//a.perform();
		//driver.findElement(By.id("btn btn-sut d-lg-inline-block my-2 my-md-0 ms-md-3")).click();
		System.out.println("Clickable");
//		driver.get("https://bugbug.io/blog/testing-frameworks/best-selenium-practice-websites/");
//		
////		driver.switchTo().window(null)
//		//acts.moveToElement(product).click().build().perform();
//		driver.findElement(By.id("book_demo_call")).click();
//		System.out.println("Demo call is done - ");
		
		
	}
	
}
