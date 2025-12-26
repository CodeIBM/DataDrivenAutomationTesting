package com.ibm.webApp;



import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class TestMyWebApp {
	
	static WebDriver driver;
	static Alert al;
	static Actions acts;
	static XSSFWorkbook wb;
	
	static XSSFSheet sh;
	
	static FileInputStream fin;
	
	static File fileDataSheet;
	
	
	public static void setup() {
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(45));
		
//		driver.switchTo().alert().accept();
		
	}
	public static void getApp() {
		driver.get("file:///C:/Users/GurpreetSingh/eclipse-workspace/DemoMavenAutomation/MyWebApp/index.html");
		al = driver.switchTo().alert();
		
		String alertText = al.getText();
		System.out.println(alertText);
		al.accept();
	}
	
	public static void navigate() throws IOException {
		String parentWin = driver.getWindowHandle();
		driver.findElement(By.partialLinkText("Google")).click();
		driver.findElement(By.partialLinkText("Yahoo")).click();
		driver.findElement(By.partialLinkText("Rediff")).click();
		
		Set<String> wins = driver.getWindowHandles();
		
		int i = 0;
		for(String win : wins) {
			i++;
			if(i==1) {
				driver.switchTo().window(win);
				takePic(driver, "./src/test/resources/p1.jpeg");
				System.out.println(driver.getTitle());
				break;
			}
			//takePic(driver, "./src/test/resources/p2.jpeg");
		}
		driver.switchTo().window(parentWin);
	}	
	
	
	public static void selectFromDropDown() {
		Select car = new Select(driver.findElement(By.id("cars")));
	
		List <WebElement> cars = car.getOptions();
		System.out.println("The car availble are: " + cars.size());
		System.out.println("The availble cars : ");
//		System.out.println(cars);
		for(WebElement c: cars) {
			System.out.println(c.getText());
		}
	}
	
	
	public static void readTableData() {
		List<WebElement> trs = new ArrayList<WebElement>();
		List<WebElement> tds = new ArrayList<WebElement>();
		
		WebElement table = driver.findElement(By.id("t1"));
		if(table.isDisplayed()) {
			trs = table.findElements(By.tagName("tr"));
			for(WebElement tr : trs) {
				tds = tr.findElements(By.tagName("td"));
				for(WebElement td : tds) {
					System.out.print(td.getText() + " ");
				}
				System.out.println();
			}
		}
	}
	// this is for normal taing ss
//	public static void takePic(String filePath) throws IOException {
//		File file = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//		Files.copy(file, new File(filePath));
//	}
	
	
	//and this is for ss with time stamps
	
	
	public static void takePic(WebDriver driver,String filePath) throws IOException {
		File file = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		Files.copy(file, new File(filePath + timestamp() + ".png"));
	}
	
	public static String timestamp() {
        return new SimpleDateFormat("yyyy-MM-dd HH-mm-ss").format(new Date());
	}
	
	public static void tearDown() {
		driver.quit();
	}
	
	public static void handleKeyboard() throws InterruptedException {
			
		 acts = new Actions(driver);
//		 Thread.sleep(4000);
		 Action ac = acts.click(driver.findElement(By.name("un"))).keyDown(Keys.SHIFT).sendKeys("gur34PREET").build();
		 
		 ac.perform();
		 System.out.println("Successfully use of shift key - ");
		}
	
	
	
	public static void testLoginWithMultipleDataSet() throws Exception {

//			FileInputStream fis = new FileInputStream("C:/Users/GurpreetSingh/Downloads/Credentials.xlsx");
//			XSSFWorkbook wb = new XSSFWorkbook(fis);
//			XSSFSheet sh = wb.getSheet("Login"); // Ensure this name exists
//
//		

			

			fileDataSheet = new File("C:/Users/GurpreetSingh/Downloads/Credentials.xlsx");
			
			fin = new FileInputStream(fileDataSheet);
			
			wb = new XSSFWorkbook(fin);
			
			sh = wb.getSheet("Sheet1");
			
			//wb = new XSSFWorkbook(new FileInputStream(new File("C:/Users/GurpreetSingh/Downloads/Credentials.xlsx")));
			
			for(int i = sh.getFirstRowNum(); i <= sh.getLastRowNum(); i++) {
				driver.findElement(By.name("un")).sendKeys(sh.getRow(i).getCell(0).getStringCellValue());
				driver.findElement(By.name("pw")).sendKeys(sh.getRow(i).getCell(1).getStringCellValue());
				
//				driver.findElement(By.name("login")).click();
			}
			
		}
	
	
	public static void main(String[] args) throws Exception {
		setup();
		getApp();
//		navigate();
//		selectFromDropDown();
		testLoginWithMultipleDataSet();
		//readTableData();
		//handleKeyboard();
//		tearDown();
	}

}
