package com.ibm.webApp;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class TestOtpLoginPage {
	
	static WebDriver driver;
	public static void setup() {
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
		
	}
//	public static void 
	

}
