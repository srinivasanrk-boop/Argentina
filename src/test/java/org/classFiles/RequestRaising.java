package org.classFiles;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoConferenceRequest;
import org.pojoClass.PojoRequest;
import org.pojoClass.PojoSeriesRequest;
import org.utilities.BaseClass;

import com.fasterxml.jackson.databind.deser.std.DateDeserializers.CalendarDeserializer;

public class RequestRaising extends BaseClass {

	/**
	 * Helper method to extract and write request ID to Excel sheet
	 * Looks for ID containing "GRP" in the success message
	 */
	private static void extractAndWriteRequestID(int sheetnum, int rownum, int cellnum, String messageXPath) throws Throwable {
		try {
			WebDriverWait wait = new WebDriverWait(driver, 60);
			WebElement web = null;
			
			try {
				web = driver.findElement(By.xpath(messageXPath));
			} catch (Exception e) {
				// Try alternative XPath if primary fails
				System.out.println("Primary XPath failed: " + messageXPath + ". Trying alternative...");
				try {
					web = driver.findElement(By.xpath("//p[@id='setInfoMessage']"));
				} catch (Exception e2) {
					System.out.println("Alternative XPath also failed. Available message elements:");
					throw new Exception("Could not find success message element. ID will not be written to sheet.");
				}
			}
			
			wait.until(ExpectedConditions.elementToBeClickable(web));
			String text1 = web.getText().trim();
			System.out.println("[RequestRaising] Success message: " + text1);
			
			String[] split = text1.split(" ");
			boolean idFound = false;
			
			for (int i = 0; i < split.length; i++) {
				String text = split[i];
				Thread.sleep(300);
				if (text.contains("GRP")) {
					System.out.println("[RequestRaising] Request ID extracted: " + text);
					Thread.sleep(500);
					excellwrite(sheetnum, rownum, cellnum, text);
					System.out.println("[RequestRaising] Request ID written to sheet[" + sheetnum + "], row[" + rownum + "], column[" + cellnum + "]: " + text);
					idFound = true;
					break;
				}	
			}
			
			if (!idFound) {
				System.out.println("[RequestRaising] WARNING: No GRP ID found in message: " + text1);
				System.out.println("[RequestRaising] Message parts: " + java.util.Arrays.toString(split));
			}
		} catch (Exception e) {
			System.out.println("[RequestRaising] ERROR extracting/writing request ID: " + e.getMessage());
			e.printStackTrace();
		}
	}

	public static void AdhocOneWay(int sheetnum, int rownum, int cellnum) throws Throwable {

		
		
		implicitwaits();
		Login login = new Login();
		login.tc1();
		mousecurserWait();
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
	   // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebDriverWait wait = new WebDriverWait(driver, 60);
		PojoRequest pj = new PojoRequest();
		wait.until(ExpectedConditions.elementToBeClickable(pj.getNewbooking()));
		clicks(pj.getNewbooking());
		Thread.sleep(1000);
		clicks(pj.getAdhoc());
		sendkey(pj.getGrouppname(), "automation");
		Thread.sleep(1000);
		javascriptclick(pj.getOneway());
		Thread.sleep(1000);
		WebElement groupcategory = pj.getGroupcategory();
		Select select = new Select(groupcategory);
		select.selectByIndex(2);
		Thread.sleep(1000);
		WebElement cabin = driver.findElement(By.xpath("//select[@name='cabinVal']"));
		Select select2 = new Select(cabin);
		select2.selectByVisibleText(getdataxlsheet(0, 1, 8));
		Thread.sleep(1000);
		sendkey(pj.getOrigin(), getdataxlsheet(0, 1, 0));
		mousecurserWait();
		down();
		Thread.sleep(1000);
		Enter();
		sendkey(pj.getDesignation(), getdataxlsheet(0, 1, 1));
		mousecurserWait();
		Thread.sleep(2000);
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
		clicks(pj.getDepaturedate());
		Thread.sleep(1000);
		datepicks(getdataxlsheet(0, 1, 2));
	//	wait.until(ExpectedConditions.elementToBeClickable(pj.getFlightselect()));
		Thread.sleep(1000);
		sendkey(pj.getNoofadults(), getdataxlsheet(0, 1, 4));
		Thread.sleep(1000);
		try {
			sendkey(pj.getNoofchilds(), getdataxlsheet(0, 1, 5));
			Thread.sleep(1000);
		sendkey(pj.getNoOfInfant(), getdataxlsheet(0, 1, 6));
			Thread.sleep(1000);
		} catch (Throwable e1) {
			System.out.println("No child and infant ");
		}
		
		WebElement Currency = driver.findElement(By.xpath("//select[contains(@id,'currencyType')]"));
		Select select1 = new Select(Currency);
		select1.selectByVisibleText(getdataxlsheet(0, 1, 9));
		
		if (pj.getExpectedspares().isDisplayed()) {
			sendkey(pj.getExpectedspares(), getdataxlsheet(0, 1, 7));
		}
		List<WebElement> allflights = driver.findElements(By.xpath("//*[contains(@class,'searching-flights-panel')]"));
		for (int i = 0; i < allflights.size(); i++) {
		    WebElement flight = allflights.get(i);
		    Thread.sleep(300);
		    clicks(flight); // Assuming clicks is a custom click method
		    mousecurserWait(); // Custom wait method
		    Thread.sleep(1000);
		    WebElement SeatInavailablityalertOkbtn = null;
		    try {
		        SeatInavailablityalertOkbtn = driver.findElement(By.xpath("//button[text()='Ok ']"));
		    } catch (Throwable e) {
		        // Optional: Log or handle exception
		    }

		    if (SeatInavailablityalertOkbtn != null && SeatInavailablityalertOkbtn.isDisplayed()) {
		        clicks(SeatInavailablityalertOkbtn);
		        Thread.sleep(500);
		    } else {
		        break;
		    }
		}

		Thread.sleep(2000);
		WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='col-sm-12 text-center mb-3']//input[@name='submit button']")));
		javascriptclick(submit);
		Thread.sleep(1000);
		webdriverwaitalert();
		try {
			//WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait1 = new WebDriverWait(driver, 5);
			wait1.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Exception e) {
			System.out.println("Dulpicate request notifaction not displayed");
		}
		extractAndWriteRequestID(sheetnum, rownum, cellnum, "//p[@id='setInfoMessage1234']");
	
	}

	public static void AdhocRoundTrip(int sheetnum, int rownum, int cellnum) throws Throwable {

		

		implicitwaits();
		Login login = new Login();
		login.tc1();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		WebDriverWait wait = new WebDriverWait(driver, 60);
		Thread.sleep(1000);
		PojoRequest pj = new PojoRequest();
		wait.until(ExpectedConditions.elementToBeClickable(pj.getNewbooking()));
		clicks(pj.getNewbooking());
		mousecurserWait();
		Thread.sleep(1000);
		clicks(pj.getAdhoc());
		sendkey(pj.getGrouppname(), "automation");
		Thread.sleep(1000);
		WebElement groupcategory = pj.getGroupcategory();
		wait.until(ExpectedConditions.elementToBeClickable(pj.getGroupcategory()));
		Select select = new Select(groupcategory);
		select.selectByVisibleText("Sports");
		Thread.sleep(1000);
		WebElement cabin = driver.findElement(By.xpath("//select[@name='cabinVal']"));
		Select select2 = new Select(cabin);
		select2.selectByVisibleText(getdataxlsheet(0, 1, 8));
		Thread.sleep(1000);
		sendkey(pj.getOrigin(), getdataxlsheet(0, 1, 0));
		mousecurserWait();
		down();
		Thread.sleep(500);
		Enter();
		sendkey(pj.getDesignation(), getdataxlsheet(0, 1, 1));
		mousecurserWait();
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
		clicks(pj.getDepaturedate());
		Thread.sleep(1000);
		datepicks(getdataxlsheet(0, 1, 2));
		Thread.sleep(2000);
		clicks(pj.getDepaturedatetrip2());
		Thread.sleep(1000);
		datepicks2(getdataxlsheet(0, 1, 3));
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		//wait.until(ExpectedConditions.elementToBeClickable(pj.getFlightselect()));
		sendkey(pj.getNoofadults(), getdataxlsheet(0, 1, 4));
     	Thread.sleep(1000);
		try {
		sendkey(pj.getNoofchilds(), getdataxlsheet(0, 1, 5));
			Thread.sleep(1000);
			sendkey(pj.getNoOfInfant(), getdataxlsheet(0, 1, 6));
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		WebElement Currency = driver.findElement(By.xpath("//select[contains(@id,'currencyType')]"));
		Select select1 = new Select(Currency);
		select1.selectByVisibleText(getdataxlsheet(0, 1, 9));
		
	Thread.sleep(1000);
		if (pj.getExpectedspares().isDisplayed()) {
			sendkey(pj.getExpectedspares(), getdataxlsheet(0, 1, 7));
		}
		List<WebElement> allflights = driver.findElements(By.xpath("//*[contains(@class,'searching-flights-panel')]"));
		for (int i = 0; i < allflights.size(); i++) {
		    WebElement flight = allflights.get(i);
		    Thread.sleep(300);
		    clicks(flight); // Assuming clicks is a custom click method
		    mousecurserWait(); // Custom wait method
		    Thread.sleep(1000);
		    WebElement SeatInavailablityalertOkbtn = null;
		    try {
		        SeatInavailablityalertOkbtn = driver.findElement(By.xpath("//button[text()='Ok ']"));
		    } catch (Throwable e) {
		        // Optional: Log or handle exception
		    }

		    if (SeatInavailablityalertOkbtn != null && SeatInavailablityalertOkbtn.isDisplayed()) {
		        clicks(SeatInavailablityalertOkbtn);
		        Thread.sleep(500);
		    } else {
		        break;
		    }
		}
		Thread.sleep(1000);
		List<WebElement> allflights2 = driver.findElements(By.xpath("//div[@id='showFlightNo1']//*[contains(@class,'searching-flights-panel')]"));
		for (int i = 0; i < allflights2.size(); i++) {
		    WebElement flight = allflights2.get(i);
		    Thread.sleep(300);
		    clicks(flight); // Assuming clicks is a custom click method
		    mousecurserWait(); // Custom wait method
		    Thread.sleep(1000);
		    WebElement SeatInavailablityalertOkbtn = null;
		    try {
		        SeatInavailablityalertOkbtn = driver.findElement(By.xpath("//button[text()='Ok ']"));
		    } catch (Throwable e) {
		        // Optional: Log or handle exception
		    }

		    if (SeatInavailablityalertOkbtn != null && SeatInavailablityalertOkbtn.isDisplayed()) {
		        clicks(SeatInavailablityalertOkbtn);
		        Thread.sleep(500);
		    } else {
		        break;
		    }
		}
		mousecurserWait();
		javascriptclick(pj.getSubmit());
		Thread.sleep(1000);
		webdriverwaitalert();
		try {
			// WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait1 = new WebDriverWait(driver, 5);
			wait1.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Exception e) {
			System.out.println("Dulpicate request notifaction not displayed");
		}
		Thread.sleep(1000);
		extractAndWriteRequestID(sheetnum, rownum, cellnum, "//p[@id='setInfoMessage']");
	
	}
	public static void AdhocMultiCity(int sheetnum, int rownum, int cellnum) throws Throwable {

		 

		implicitwaits();
		Login login = new Login();
		login.tc1();
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		PojoRequest pj = new PojoRequest();
		clicks(pj.getNewbooking());
		mousecurserWait();
		Thread.sleep(1000);
		clicks(pj.getAdhoc());
		sendkey(pj.getGrouppname(), "automation");
		Thread.sleep(4000);
		javascriptclick(pj.getMulticiti());
		Thread.sleep(1000);
		WebElement groupcategory = pj.getGroupcategory();
		Select select = new Select(groupcategory);
		select.selectByVisibleText("Sports");
		Thread.sleep(1000);
		sendkey(pj.getOrigin(), getdataxlsheet(0, 1, 0));
		mousecurserWait();
		down();
		Thread.sleep(500);
		Enter();
		sendkey(pj.getDesignation(), getdataxlsheet(0, 1, 1));
		mousecurserWait();
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
		WebElement dateTrip1 = driver.findElement(By.xpath("(//input[@class='form-control date'])[1]"));
		clicks(dateTrip1);
		Thread.sleep(1000);
		datepicks(getdataxlsheet(0, 1, 2));
		Thread.sleep(3000);
		WebElement dateTrip2 = driver.findElement(By.xpath("(//input[@class='form-control date'])[2]"));
		javascriptclick(dateTrip2);
		Thread.sleep(1000);
		datepicks2(getdataxlsheet(0, 1, 3));
		mousecurserWait();
		WebElement origin2 = driver.findElement(By.xpath("(//input[@placeholder='Enter origin city'])[2]"));
		javascriptclick(origin2);
		Thread.sleep(1000);
		WebElement destination2 = driver.findElement(By.xpath("//input[@id='destinationVal1']"));
		Thread.sleep(1000);
		sendkey(destination2, getdataxlsheet(0, 1, 0));
		//sendkey(destination2, "SCL");
		mousecurserWait();
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
		javascriptscrolldown(pj.getNoofadults());
		Thread.sleep(1000);
		sendkey(pj.getNoofadults(), getdataxlsheet(0, 1, 4));
    	try {
			sendkey(pj.getNoofchilds(), getdataxlsheet(0, 1, 5));
			Thread.sleep(1000);
			sendkey(pj.getNoOfInfant(), getdataxlsheet(0, 1, 6));
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
    	
    	WebElement Currency = driver.findElement(By.xpath("//select[contains(@id,'currencyType')]"));
		Select select1 = new Select(Currency);
		select1.selectByVisibleText(getdataxlsheet(0, 1, 9));
    	
		Thread.sleep(1000);
		Thread.sleep(1000);
		if (pj.getExpectedspares().isDisplayed()) {
			sendkey(pj.getExpectedspares(), getdataxlsheet(0, 1, 7));
		}
		List<WebElement> allflights = driver.findElements(By.xpath("//*[contains(@class,'searching-flights-panel')]"));
		for (int i = 0; i < allflights.size(); i++) {
		    WebElement flight = allflights.get(i);
		    Thread.sleep(300);
		    clicks(flight); // Assuming clicks is a custom click method
		    mousecurserWait(); // Custom wait method
		    Thread.sleep(1000);
		    WebElement SeatInavailablityalertOkbtn = null;
		    try {
		        SeatInavailablityalertOkbtn = driver.findElement(By.xpath("//button[text()='Ok ']"));
		    } catch (Throwable e) {
		        // Optional: Log or handle exception
		    }

		    if (SeatInavailablityalertOkbtn != null && SeatInavailablityalertOkbtn.isDisplayed()) {
		        clicks(SeatInavailablityalertOkbtn);
		        Thread.sleep(500);
		    } else {
		        break;
		    }
		}
		Thread.sleep(1000);
		List<WebElement> allflights2 = driver.findElements(By.xpath("//div[@id='showFlightNo1']//*[contains(@class,'searching-flights-panel')]"));
		for (int i = 0; i < allflights2.size(); i++) {
		    WebElement flight = allflights2.get(i);
		    Thread.sleep(300);
		    clicks(flight); // Assuming clicks is a custom click method
		    mousecurserWait(); // Custom wait method
		    Thread.sleep(1000);
		    WebElement SeatInavailablityalertOkbtn = null;
		    try {
		        SeatInavailablityalertOkbtn = driver.findElement(By.xpath("//button[text()='Ok ']"));
		    } catch (Throwable e) {
		        // Optional: Log or handle exception
		    }

		    if (SeatInavailablityalertOkbtn != null && SeatInavailablityalertOkbtn.isDisplayed()) {
		        clicks(SeatInavailablityalertOkbtn);
		        Thread.sleep(500);
		    } else {
		        break;
		    }
		}
		mousecurserWait();
		javascriptclick(pj.getSubmit());
		Thread.sleep(1000);
		webdriverwaitalert();
		try {
			//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait = new WebDriverWait(driver, 4);
			wait.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Exception e) {
			System.out.println("Dulpicate request notifaction not displayed");
		}
		Thread.sleep(1000);
		extractAndWriteRequestID(sheetnum, rownum, cellnum, "//p[@id='setInfoMessage']");
		
	}

	public static void SeriesOneWay(int sheetnum, int rownum, int cellnum) throws Throwable {

		 
		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoRequest p = new PojoRequest();
		PojoSeriesRequest pj = new PojoSeriesRequest();
		WebDriverWait wait = new WebDriverWait(driver, 80);
		wait.until(ExpectedConditions.elementToBeClickable(p.getNewbooking()));
		clicks(p.getNewbooking());
		Thread.sleep(1000);
		clicks(p.getSeries());
		Thread.sleep(1000);
		javascriptclick(p.getOneway());
		Thread.sleep(1000);
		sendkey(p.getGrouppname(), "automation");
		Thread.sleep(1000);
		WebElement groupcategory = driver.findElement(By.xpath("//select[@id='groupCategoryValue']"));
		Select select = new Select(groupcategory);
		select.selectByVisibleText("Sports");
		Thread.sleep(1000);
		sendkey(p.getOrigin(), getdataxlsheet(0, 7, 0));
		mousecurserWait();
		down();
		Thread.sleep(1000);
		Enter();
		Thread.sleep(1000);
		sendkey(p.getDesignation(), getdataxlsheet(0, 7, 1));
		mousecurserWait();
		down();
		Thread.sleep(1000);
		Enter();
		PojoSeriesRequest ps = new PojoSeriesRequest();
		sendkey(ps.getNoofadult(), getdataxlsheet(0, 7, 4));
		Thread.sleep(1000);
		sendkey(ps.getNoOfChild(), getdataxlsheet(0, 7, 5));
		Thread.sleep(1000);
		sendkey(ps.getNoofinfant(), getdataxlsheet(0, 7, 6));
		Thread.sleep(1000);
		
		WebElement Currency = driver.findElement(By.xpath("//select[contains(@id,'currencyType')]"));
		Select select1 = new Select(Currency);
		select1.selectByVisibleText(getdataxlsheet(0, 1, 9));
		
		if (ps.getExpectedfare().isDisplayed()) {
			sendkey(ps.getExpectedfare(), getdataxlsheet(0, 7, 7));
		}
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		WebElement selectDate = driver.findElement(By.xpath("//input[@value='Select date']"));
		Thread.sleep(1000);
		clicks(selectDate);
		Thread.sleep(2000);
		javascriptscrolldown(pj.getDateroundtripstartdate());
		Thread.sleep(1000);
		clicks(pj.getDateroundtripstartdate());
		Thread.sleep(1000);
		datepicks(getdataxlsheet(0, 7, 2) );
		Thread.sleep(1000);
		javascriptclick(pj.getDateroundtripenddate());
		Thread.sleep(2000);
		datepicks2(getdataxlsheet(0, 7, 3));
		Thread.sleep(1000);
		WebElement proceed = driver.findElement(By.xpath("(//input[@aria-label='Proceed to flight selection'])[1]"));
		clicks(proceed);
		Thread.sleep(1000);
		WebElement proceed2 = driver.findElement(By.xpath("(//input[@aria-label='Proceed to flight selection'])[2]"));
		javascriptscrolldown(proceed2);
		Thread.sleep(1000);
		clicks(proceed2);
		Thread.sleep(1000);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//WebDriverWait wait = new WebDriverWait(driver, 60);
		mousecurserWait();
		Thread.sleep(1000);
		List<WebElement> allflights = driver.findElements(By.xpath("//*[contains(@class,'searching-flights-panel')]"));
		for (int i = 0; i < allflights.size(); i++) {
		    WebElement flight = allflights.get(i);
		    Thread.sleep(300);
		    clicks(flight); // Assuming clicks is a custom click method
		    mousecurserWait(); // Custom wait method
		    Thread.sleep(1000);
		    WebElement SeatInavailablityalertOkbtn = null;
		    try {
		        SeatInavailablityalertOkbtn = driver.findElement(By.xpath("//button[text()='Ok ']"));
		    } catch (Throwable e) {
		        // Optional: Log or handle exception
		    }

		    if (SeatInavailablityalertOkbtn != null && SeatInavailablityalertOkbtn.isDisplayed()) {
		        clicks(SeatInavailablityalertOkbtn);
		        Thread.sleep(500);
		    } else {
		        break;
		    }
		}
		mousecurserWait();
		Thread.sleep(1000);
		WebElement createList = driver.findElement(By.xpath("//input[@value='Create list']"));
		clicks(createList);
		Thread.sleep(1000);
		mousecurserWait();
		try {
			serieschangeflightOW();serieschangeflightOW();serieschangeflightOW();serieschangeflightOW();serieschangeflightOW();
		} catch (Exception e1) {
			
		}
		mousecurserWait();
		Thread.sleep(1000);
		mousecurserWait();
		Thread.sleep(1000);
		WebElement submitbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='sendRequest']")));
		javascriptscrolldown(submitbtn);
		Thread.sleep(500);
		clicks(submitbtn);
		Thread.sleep(1000);
		webdriverwaitalert();
		try {
			// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			Thread.sleep(1000);
			WebDriverWait wait1 = new WebDriverWait(driver, 20);
			wait1.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Exception e) {

			System.out.println("Duplicate request not presented");
		}
		try {
			SeriesSeatNotavailableOW();
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println("Seat available");
		}
		
		
		try {
			// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			Thread.sleep(1000);
			WebDriverWait wait1 = new WebDriverWait(driver, 20);
			wait1.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Exception e) {

			System.out.println("Duplicate request not presented");
		}
		extractAndWriteRequestID(sheetnum, rownum, cellnum, "//p[@id='setInfoMessage']");

	}

	public static void SeriesRoundTrip(int sheetnum, int rownum, int cellnum) throws Throwable {

		 

		implicitwaits();
		Login login = new Login();
		login.tc1();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		Thread.sleep(1000);
		javascriptclick(caches);
		PojoRequest p = new PojoRequest();
		PojoSeriesRequest pj = new PojoSeriesRequest();
		clicks(p.getNewbooking());
		Thread.sleep(1000);
		clicks(p.getSeries());
		Thread.sleep(1000);
		sendkey(p.getGrouppname(), "automation");
		Thread.sleep(1000);
		WebElement groupcategory = driver.findElement(By.xpath("//select[@id='groupCategoryValue']"));
		Select select = new Select(groupcategory);
		select.selectByVisibleText("Sports");
		Thread.sleep(1000);
		sendkey(p.getOrigin(), getdataxlsheet(0, 7, 0));
		Thread.sleep(3000);
		down();
		Thread.sleep(1000);
		Enter();
		Thread.sleep(1000);
		sendkey(p.getDesignation(), getdataxlsheet(0, 7, 1));
		Thread.sleep(3000);
		down();
		Thread.sleep(1000);
		Enter();
		Thread.sleep(1000);
		PojoSeriesRequest ps = new PojoSeriesRequest();
		sendkey(ps.getNoofadult(), getdataxlsheet(0, 7, 4));
		Thread.sleep(1000);
     	sendkey(ps.getNoOfChild(), getdataxlsheet(0, 7, 5));
    	Thread.sleep(1000);
	    sendkey(ps.getNoofinfant(), getdataxlsheet(0, 7, 6));
		Thread.sleep(1000);
		
		WebElement Currency = driver.findElement(By.xpath("//select[contains(@id,'currencyType')]"));
		Select select1 = new Select(Currency);
		select1.selectByVisibleText(getdataxlsheet(0, 1, 9));
		Thread.sleep(1000);
		
		if (ps.getExpectedfare().isDisplayed()) {
			sendkey(ps.getExpectedfare(), getdataxlsheet(0, 7, 7));
		}
		WebElement selectDate = driver.findElement(By.xpath("//input[@value='Select date']"));
		Thread.sleep(1000);
		clicks(selectDate);
		Thread.sleep(2000);
		javascriptscrolldown(pj.getDateroundtripstartdate());
		Thread.sleep(1000);
		clicks(pj.getDateroundtripstartdate());
		Thread.sleep(1000);
		datepicks(getdataxlsheet(0, 7, 2));
		Thread.sleep(1000);
		clicks(pj.getDateroundtripenddate());
		Thread.sleep(1000);
		datepicks2(getdataxlsheet(0, 7, 3));
		Thread.sleep(1000);
		WebElement proceed = driver.findElement(By.xpath("(//input[@aria-label='Proceed to flight selection'])[1]"));
		clicks(proceed);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div//input[@id='lagDaysContent']")).sendKeys("2");
		Thread.sleep(1000);
		Enter();
		Thread.sleep(1000);
		WebElement proceed2 = driver.findElement(By.xpath("(//input[@aria-label='Proceed to flight selection'])[2]"));
		javascriptscrolldown(proceed2);
		Thread.sleep(1000);
		clicks(proceed2);
		mousecurserWait();
		Thread.sleep(1000);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 60);
		List<WebElement> allflights = driver.findElements(By.xpath("//*[contains(@class,'searching-flights-panel')]"));
		for (int i = 0; i < allflights.size(); i++) {
		    WebElement flight = allflights.get(i);
		    Thread.sleep(300);
		    clicks(flight); // Assuming clicks is a custom click method
		    mousecurserWait(); // Custom wait method
		    Thread.sleep(1000);
		    WebElement SeatInavailablityalertOkbtn = null;
		    try {
		        SeatInavailablityalertOkbtn = driver.findElement(By.xpath("//button[text()='Ok ']"));
		    } catch (Throwable e) {
		        // Optional: Log or handle exception
		    }

		    if (SeatInavailablityalertOkbtn != null && SeatInavailablityalertOkbtn.isDisplayed()) {
		        clicks(SeatInavailablityalertOkbtn);
		        Thread.sleep(500);
		    } else {
		        break;
		    }
		}
		Thread.sleep(1000);
		List<WebElement> allflights2 = driver.findElements(By.xpath("//div[@id='showFlightNo1']//*[contains(@class,'searching-flights-panel')]"));
		for (int i = 0; i < allflights2.size(); i++) {
		    WebElement flight = allflights2.get(i);
		    Thread.sleep(300);
		    clicks(flight); // Assuming clicks is a custom click method
		    mousecurserWait(); // Custom wait method
		    Thread.sleep(1000);
		    WebElement SeatInavailablityalertOkbtn = null;
		    try {
		        SeatInavailablityalertOkbtn = driver.findElement(By.xpath("//button[text()='Ok ']"));
		    } catch (Throwable e) {
		        // Optional: Log or handle exception
		    }

		    if (SeatInavailablityalertOkbtn != null && SeatInavailablityalertOkbtn.isDisplayed()) {
		        clicks(SeatInavailablityalertOkbtn);
		        Thread.sleep(500);
		    } else {
		        break;
		    }
		}
		mousecurserWait();
		Thread.sleep(1000);
		WebElement createList = driver.findElement(By.xpath("//input[@value='Create list']"));
		clicks(createList);
		mousecurserWait();
		try {
			serieschangeflightOW();serieschangeflightOW();serieschangeflightOW();serieschangeflightOW();serieschangeflightOW();
		} catch (Exception e1) {
			System.out.println("Flight not available");
		}
		Thread.sleep(1000);
		try {
			serieschangeflightRetrun();serieschangeflightRetrun();serieschangeflightRetrun();serieschangeflightRetrun();serieschangeflightRetrun();
		} catch (Exception e1) {
			System.out.println("Flight not available");
		}
		mousecurserWait();
		Thread.sleep(1000);
		WebElement submitbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='sendRequest']")));
		javascriptscrolldown(submitbtn);
		Thread.sleep(500);
		clicks(submitbtn);
		Thread.sleep(3000);
		webdriverwaitalert();
		try {
			// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait1 = new WebDriverWait(driver, 5);
			wait1.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Exception e) {

			System.out.println("Duplicate request not presented");
		}
		try {
			SeriesSeatNotavailableOW();
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println("Seat available");
		}
		
		
		try {
			// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait1 = new WebDriverWait(driver, 5);
			wait1.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Exception e) {

			System.out.println("Duplicate request not presented");
		}
		extractAndWriteRequestID(sheetnum, rownum, cellnum, "//p[@id='setInfoMessage']");

	}
	public static void SeriesMultiCity(int sheetnum, int rownum, int cellnum) throws Throwable {

		 

		implicitwaits();
		Login login = new Login();
		login.tc1();
		WebDriverWait wait = new WebDriverWait(driver, 60);
		mousecurserWait();
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		PojoRequest p = new PojoRequest();
		PojoSeriesRequest pj = new PojoSeriesRequest();
		wait.until(ExpectedConditions.elementToBeClickable(p.getNewbooking()));
		clicks(p.getNewbooking());
		Thread.sleep(1000);
		clicks(p.getSeries());
		Thread.sleep(1000);
		sendkey(p.getGrouppname(), "Script");
		Thread.sleep(1000);
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		//WebDriverWait wait = new WebDriverWait(driver, 60);
		WebElement groupcategory = driver.findElement(By.xpath("//select[@id='groupCategoryValue']"));
		Select select = new Select(groupcategory);
		select.selectByVisibleText("Sports");
		Thread.sleep(1000);
		WebElement multicity = driver.findElement(By.xpath("//span[contains(@class,'multicity')]"));
		clicks(multicity);
		Thread.sleep(1000);
		sendkey(p.getOrigin(), getdataxlsheet(0, 7, 0));
		Thread.sleep(3000);
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
		sendkey(p.getDesignation(), getdataxlsheet(0, 7, 1));
		Thread.sleep(3000);
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
		WebElement origin2 = driver.findElement(By.xpath("(//input[@placeholder='Enter origin city'])[2]"));
		sendkey(origin2, getdataxlsheet(0, 7, 9));
		Thread.sleep(3000);
		down();
		Thread.sleep(500);
		Enter();
		clicks(origin2);
		Thread.sleep(1000);
		WebElement destination2 = driver.findElement(By.xpath("(//input[@placeholder='Enter destination city'])[2]"));
		sendkey(destination2, getdataxlsheet(0, 7, 10));
		Thread.sleep(3000);
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
		PojoSeriesRequest ps = new PojoSeriesRequest();
		sendkey(ps.getNoofadult(), getdataxlsheet(0, 7, 4));
		Thread.sleep(1000);
		sendkey(ps.getNoOfChild(), getdataxlsheet(0, 7, 5));
		Thread.sleep(1000);
		sendkey(ps.getNoofinfant(), getdataxlsheet(0, 7, 6));
		Thread.sleep(1000);
		
		WebElement Currency = driver.findElement(By.xpath("//select[contains(@id,'currencyType')]"));
		Select select1 = new Select(Currency);
		select1.selectByVisibleText(getdataxlsheet(0, 1, 9));
		Thread.sleep(1000);
		
		if (ps.getExpectedfare().isDisplayed()) {
			sendkey(ps.getExpectedfare(), getdataxlsheet(0, 7, 7));
		}
		WebElement selectDate = driver.findElement(By.xpath("//input[@value='Select date']"));
		Thread.sleep(1000);
		clicks(selectDate);
		Thread.sleep(2000);
		javascriptscrolldown(pj.getDateroundtripstartdate());
		Thread.sleep(1000);
		clicks(pj.getDateroundtripstartdate());
		Thread.sleep(1000);
		datepicks(getdataxlsheet(0, 7, 2));
		Thread.sleep(1000);
		clicks(pj.getDateroundtripenddate());
		Thread.sleep(1000);
		datepicks2(getdataxlsheet(0, 7, 3));
		Thread.sleep(1000);
		WebElement proceed = driver.findElement(By.xpath("(//input[@aria-label='Proceed to flight selection'])[1]"));
		clicks(proceed);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div//input[@id='lagDaysContent']")).sendKeys("2");
		Thread.sleep(1000);
		Enter();
		Thread.sleep(1000);
		WebElement proceed2 = driver.findElement(By.xpath("(//input[@aria-label='Proceed to flight selection'])[2]"));
		javascriptscrolldown(proceed2);
		Thread.sleep(1000);
		clicks(proceed2);
		Thread.sleep(1000);
		// WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebDriverWait ws = new WebDriverWait(driver, 40);
		ws.until(ExpectedConditions.elementToBeClickable(pj.getSelectflight1()));
		List<WebElement> allflights = driver.findElements(By.xpath("//*[contains(@class,'searching-flights-panel')]"));
		for (int i = 0; i < allflights.size(); i++) {
			WebElement flight = allflights.get(i);
			Thread.sleep(300);
			clicks(flight);
			Thread.sleep(2000);
			try {
				WebElement SeatInavailablityalertOkbtn = driver.findElement(By.xpath("(//button[text()='Ok '])[1]"));
				if (SeatInavailablityalertOkbtn.isDisplayed()) {
					clicks(SeatInavailablityalertOkbtn);
					Thread.sleep(500);
				} else {
					break;
				}
			} catch (Throwable e) {
			
			}
		}
		Thread.sleep(1000);
		List<WebElement> allflights2 = driver
				.findElements(By.xpath("//div[@id='columnMainDivId1']//div[@class='searching-flights-panel ']"));
		for (int i = 0; i < allflights2.size(); i++) {
			WebElement flight = allflights2.get(i);
			Thread.sleep(300);
			clicks(flight);
			Thread.sleep(2000);
			try {
				WebElement SeatInavailablityalertOkbtn = driver.findElement(By.xpath("(//button[text()='Ok '])[1]"));
				if (SeatInavailablityalertOkbtn.isDisplayed()) {
					clicks(SeatInavailablityalertOkbtn);
					Thread.sleep(500);
				} else {
					break;
				}
			} catch (Throwable e) {
		
			}
		}
		mousecurserWait();
		Thread.sleep(1000);
		WebElement createList = driver.findElement(By.xpath("//input[@value='Create list']"));
		clicks(createList);
		mousecurserWait();
		try {
			serieschangeflightOW();serieschangeflightOW();serieschangeflightOW();serieschangeflightOW();serieschangeflightOW();
		} catch (Exception e1) {
			System.out.println("Flight is available");
		}
		try {
			serieschangeflightRetrun();serieschangeflightRetrun();serieschangeflightRetrun();serieschangeflightRetrun();serieschangeflightRetrun();
		} catch (Exception e1) {
			System.out.println("Flight is available");
		}
		seriesNoflightDelectio2();
		Thread.sleep(1000);
		WebElement submitbtn = driver.findElement(By.xpath("//input[@value='Submit']"));
		clicks(submitbtn);
		Thread.sleep(1000);
		webdriverwaitalert();
		try {
			// WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait1 = new WebDriverWait(driver, 5);
			wait1.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Exception e) {

			System.out.println("Duplicate request not presented");
		}
		extractAndWriteRequestID(sheetnum, rownum, cellnum, "//p[@id='setInfoMessage']");
	
	}

	public static void ConferenceOneWay(int sheetnum, int rownum, int cellnum) throws Throwable {

		 

		implicitwaits();
		Login login = new Login();
		login.tc1();
		mousecurserWait();
		PojoRequest p = new PojoRequest();
		PojoConferenceRequest pc = new PojoConferenceRequest();
		clicks(p.getNewbooking());
		Thread.sleep(1000);
		clicks(p.getConference());
		mousecurserWait();
		sendkey(p.getGrouppname(), "Script");
		Thread.sleep(1000);
//		WebElement groupcategory = driver.findElement(By.xpath("//select[@id='groupCategoryValue']"));
//		Select select = new Select(groupcategory);
//		select.selectByVisibleText("Deportivos / Sports");
		Thread.sleep(1000);
		javascriptclick(pc.getConferenceoneway());
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		sendkey(pc.getOrigin(), getdataxlsheet(0, 7, 0));
		Thread.sleep(3000);
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
		sendkey(pc.getDesignation(), getdataxlsheet(0, 7, 1));
		Thread.sleep(3000);
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
		clicks(pc.getDepatutrdate());
		Thread.sleep(1000);
		datepicks("0");
		Thread.sleep(1000);
		sendkey(pc.getAdult(), getdataxlsheet(0, 7, 4));
//		Thread.sleep(500);
//		sendkey(pc.getChild(), getdataxlsheet(2, 19, 9));
//		Thread.sleep(1000);
//		sendkey(pc.getInfant(), getdataxlsheet(2, 19, 10));
//		if (pc.getExpectedfare().isDisplayed()) {
//			sendkey(pc.getExpectedfare(), getdataxlsheet(2, 19, 11));
//		}
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 30);
		mousecurserWait();
		wait.until(ExpectedConditions.elementToBeClickable(p.getFlightselect()));
		Thread.sleep(1000);
		clicks(p.getFlightselect());
		wait.until(ExpectedConditions.elementToBeClickable(pc.getProceed1()));
		Thread.sleep(1000);
		String onwardflightcount = driver.findElement(By.xpath("(//span[@class='total_flights'])[1]")).getText().trim();
		int a = Integer.parseInt(onwardflightcount);
		int b = a + 2;
		String group2index = String.valueOf(b);
		Thread.sleep(2000);
		clicks(pc.getProceed1());
		Thread.sleep(2000);
		javascriptclick(pc.getOnewaygrp2());
		Thread.sleep(1000);
		sendkey(pc.getOrigingrp2(), getdataxlsheet(0, 10, 0));
		Thread.sleep(3000);
		down();
		Thread.sleep(1000);
		Enter();
		sendkey(pc.getDestinationgrp2(), getdataxlsheet(0, 10, 1));
		Thread.sleep(3000);
		down();
		Thread.sleep(1000);
		Enter();
		Thread.sleep(1000);
		javascriptclick(pc.getDepaturedategrp2());
		Thread.sleep(1000);
		ConferenceGrp2datepicks1();
		Thread.sleep(1000);
		sendkey(pc.getAdultgrp2(), getdataxlsheet(0, 10, 4));
		Thread.sleep(1000);
//		sendkey(pc.getChild2(), getdataxlsheet(2, 19, 18));
//		Thread.sleep(500);
//		sendkey(pc.getInfantgrp2(), getdataxlsheet(2, 19, 19));
	if (pc.getExpectedsparegrp2().isDisplayed()) {
			sendkey(pc.getExpectedsparegrp2(), "900");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='searching-flights '])[" + group2index + "]")));
		WebElement returnflights = driver.findElement(By.xpath("(//div[@class='searching-flights '])[" + group2index + "]"));
		Thread.sleep(1000);
		clicks(returnflights);
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(pc.getProceed2()));
		Thread.sleep(1000);
		javascriptclick(pc.getProceed2());
		wait.until(ExpectedConditions.elementToBeClickable(pc.getSubmitbtn()));
		Thread.sleep(1000);
		javascriptclick(pc.getSubmitbtn());
		Thread.sleep(1000);
		webdriverwaitalert();
		try {
			webdriverwaitalert();
		} catch (Exception e) {

			System.out.println("duplicate req alert not displaying");
		}
		extractAndWriteRequestID(sheetnum, rownum, cellnum, "//p[@id='setInfoMessage']");
	
	}

	public static void ConferenceRoundTrip(int sheetnum, int rownum, int cellnum) throws Throwable {

		 

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoRequest p = new PojoRequest();
		PojoConferenceRequest pc = new PojoConferenceRequest();
		clicks(p.getNewbooking());
		Thread.sleep(1000);
		clicks(p.getConference());
		sendkey(p.getGrouppname(), "Script");
		Thread.sleep(1000);
		WebElement groupcategory = driver.findElement(By.xpath("//select[@id='groupCategoryValue']"));
		Select select = new Select(groupcategory);
		select.selectByVisibleText("Deportivos / Sports");
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		sendkey(pc.getOrigin(), getdataxlsheet(0, 7, 0));
		Thread.sleep(2000);
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
		sendkey(pc.getDesignation(), getdataxlsheet(0, 7, 1));
		Thread.sleep(2000);
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
		clicks(pc.getReturndate());
		Thread.sleep(1000);
		datepicks("0");
		Thread.sleep(1000);
		clicks(pc.getDepatutrdate());
		Thread.sleep(2000);
		datepicks2("0");
		Thread.sleep(1000);
		sendkey(pc.getAdult(), getdataxlsheet(0, 7, 4));
//		Thread.sleep(500);
//		sendkey(pc.getChild(), getdataxlsheet(2, 22, 11));
//		Thread.sleep(1000);
//		sendkey(pc.getInfant(), getdataxlsheet(2, 22, 12));
//		if (pc.getExpectedfare().isDisplayed()) {
//			sendkey(pc.getExpectedfare(), getdataxlsheet(2, 22, 13));
//			Thread.sleep(1000);
//			javascriptscrolltop(pc.getExpectedfare());
//		}
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 60);
		wait.until(ExpectedConditions.elementToBeClickable(p.getFlightselect()));
		Thread.sleep(1000);
		clicks(p.getFlightselect());
		String onwardflightcount = driver.findElement(By.xpath("(//span[@class='total_flights'])[1]")).getText().trim();
		int a = Integer.parseInt(onwardflightcount);
		String onwardflightcount2 = driver.findElement(By.xpath("(//span[@class='total_flights'])[2]")).getText()
				.trim();
		int a2 = Integer.parseInt(onwardflightcount2);
		int Returnindex = a + a2 + 1;
		String returnindex2 = String.valueOf(Returnindex);
		int b = a + 1;
		String returnindex = String.valueOf(b);
		Thread.sleep(1000);
		WebElement returnflights = driver
				.findElement(By.xpath("(//div[@class='searching-flights '])[" + returnindex + "]"));
		clicks(returnflights);
		wait.until(ExpectedConditions.elementToBeClickable(pc.getProceed1()));
		Thread.sleep(1000);
		javascriptclick(pc.getProceed1());
		Thread.sleep(2000);
		sendkey(pc.getOrigingrp2(), getdataxlsheet(0, 10,0));
		Thread.sleep(3000);
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(500);
		sendkey(pc.getDestinationgrp2(), getdataxlsheet(0, 10, 1));
		Thread.sleep(3000);
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
		clicks(pc.getDepatutrdate());
		Thread.sleep(1000);
		ConferenceGrp2datepicks1();
		Thread.sleep(1000);
		javascriptclick(pc.getReturndate());
		Thread.sleep(1000);
		ConferenceGrp2datepicks2();
		Thread.sleep(1000);
		sendkey(pc.getAdultgrp2(), getdataxlsheet(0, 10, 4));
//		Thread.sleep(500);
//		sendkey(pc.getChild2(), getdataxlsheet(2, 22, 23));
//		Thread.sleep(500);
//		sendkey(pc.getInfantgrp2(), getdataxlsheet(2, 22, 24));
//		Thread.sleep(500);
//		try {
//			sendkey(pc.getExpectedsparegrp2(), getdataxlsheet(2, 22, 25));
//		} catch (Throwable e1) {
//		}
		Thread.sleep(1000);
		WebElement flight2 = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//div[@class='searching-flights '])[" + returnindex2 + "]")));
		Thread.sleep(1000);
		clicks(flight2);
		Thread.sleep(1000);
		String Group2flightcount = driver.findElement(By.xpath("(//span[@class='total_flights'])[3]")).getText().trim();
		int group2count = Integer.parseInt(Group2flightcount) + 1;
		int group2count2 = Returnindex + group2count;
		Thread.sleep(1000);
		WebElement flightreturn2 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='searching-flights '])[" + group2count2 + "]")));
		Thread.sleep(1000);
		clicks(flightreturn2);
		Thread.sleep(1000);
		javascriptclick(pc.getProceed2());
		mousecurserWait();
		wait.until(ExpectedConditions.elementToBeClickable(pc.getSubmitbtn()));
		Thread.sleep(1000);
		javascriptclick(pc.getSubmitbtn());
		webdriverwaitalert();
		try {
			webdriverwaitalert();
		} catch (Exception e) {

			System.out.println("duplicate req alert not displaying");
		}
		extractAndWriteRequestID(sheetnum, rownum, cellnum, "//p[@id='setInfoMessage']");
	
	}


	public static void ConferenceMultiCity(int sheetnum, int rownum, int cellnum) throws Throwable {

		 

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoRequest p = new PojoRequest();
		PojoConferenceRequest pc = new PojoConferenceRequest();
		clicks(p.getNewbooking());
		Thread.sleep(1000);
		clicks(p.getConference());
		mousecurserWait();
		Thread.sleep(1000);
		sendkey(p.getGrouppname(), "Script");
		Thread.sleep(1000);
		WebElement groupcategory = driver.findElement(By.xpath("//select[@id='groupCategoryValue']"));
		Select select = new Select(groupcategory);
		select.selectByVisibleText("Deportivos / Sports");
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		clicks(pc.getConferencemulticity());
		Thread.sleep(2000);
		javascriptclick(pc.getDepatutrdate());
		Thread.sleep(1000);
		datepicks("0");
		Thread.sleep(2000);
		javascriptclick(pc.getDepatutrdate());
		Thread.sleep(1000);
		datepicks2("0");
		Thread.sleep(1000);
		sendkey(pc.getGroup1OriginTrip1(), getdataxlsheet(0, 7, 0));
		Thread.sleep(3000);
		down();
		Thread.sleep(1000);
		Enter();
		Thread.sleep(1000);
		sendkey(pc.getGroup1DestinationTrip1(), getdataxlsheet(0, 7, 1));
		Thread.sleep(3000);
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebDriverWait w = new WebDriverWait(driver, 40);
		w.until(ExpectedConditions.elementToBeClickable(p.getFlightselect()));
		Thread.sleep(1000);
		javascriptclick(pc.getGroup1OriginTrip2());
		Thread.sleep(1000);
		sendkey(pc.getGroup1DestinationTrip2(), getdataxlsheet(0, 7, 5));
		Thread.sleep(3000);
		down();
		Thread.sleep(1000);
		Enter();
		sendkey(p.getNoofadults(), getdataxlsheet(0, 7, 4));
//		Thread.sleep(1000);
//		sendkey(pc.getChild(), getdataxlsheet(2, 25, 12));
//		Thread.sleep(1000);
//		sendkey(pc.getInfant(), getdataxlsheet(2, 25, 13));
//		try {
//			sendkey(pc.getExpectedfare(), getdataxlsheet(2, 25, 14));
//		} catch (Throwable e1) {
//		}
		w.until(ExpectedConditions.elementToBeClickable(p.getFlightselect()));
		Thread.sleep(1000);
		clicks(p.getFlightselect());
		String onwardflightcount = driver.findElement(By.xpath("(//span[@class='total_flights'])[1]")).getText().trim();
		int a = Integer.parseInt(onwardflightcount);
		String onwardflightcount2 = driver.findElement(By.xpath("(//span[@class='total_flights'])[2]")).getText()
				.trim();
		int a2 = Integer.parseInt(onwardflightcount2);
		int Returnindex = a + a2 + 1;
		String returnindex2 = String.valueOf(Returnindex);
		int b = a + 1;
		String returnindex = String.valueOf(b);
		Thread.sleep(1000);
		WebElement returnflights = driver
				.findElement(By.xpath("(//div[@class='searching-flights '])[" + returnindex + "]"));
		clicks(returnflights);
		Thread.sleep(1000);
		w.until(ExpectedConditions.elementToBeClickable(pc.getProceed1()));
		javascriptclick(pc.getProceed1());
		mousecurserWait();
		Thread.sleep(1000);
		// Group2
		javascriptclick(pc.getMulticitygrp2());
		Thread.sleep(1000);
		javascriptclick(pc.getDepaturedategrp2Trip1());
		Thread.sleep(1000);
		ConferenceGrp2datepicks1();
		Thread.sleep(1000);
		javascriptclick(pc.getDepaturedategrp2Trip2());
		Thread.sleep(1000);
		ConferenceGrp2datepicks2();
		Thread.sleep(2000);
		sendkey(pc.getGroup2OriginTrip1(), getdataxlsheet(0, 10, 0));
		Thread.sleep(3000);
		down();
		Thread.sleep(1000);
		Enter();
		Thread.sleep(1000);
		sendkey(pc.getGroup2DestinationTrip1(), getdataxlsheet(0, 10, 1));
		Thread.sleep(3000);
		down();
		Thread.sleep(1000);
		Enter();
		mousecurserWait();
		Thread.sleep(1000);
		javascriptclick(pc.getGroup2OriginTrip2());
		Thread.sleep(1000);
		sendkey(pc.getGroup2DestinationTrip2(), getdataxlsheet(0, 10, 5));
		Thread.sleep(3000);
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
		sendkey(pc.getAdultgrp2(), getdataxlsheet(0, 10, 4));
//		Thread.sleep(1000);
//		sendkey(pc.getChild2(), getdataxlsheet(2, 25, 25));
//		Thread.sleep(1000);
//		sendkey(pc.getInfant2(), getdataxlsheet(2, 25, 26));
//		Thread.sleep(500);
//		try {
//			sendkey(pc.getExpectedfare2(), getdataxlsheet(2, 25, 27));
//		} catch (Throwable e1) {
//		}
		WebElement flight2 = w.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//div[@class='searching-flights '])[" + returnindex2 + "]")));
		Thread.sleep(1000);
		javascriptclick(flight2);
		Thread.sleep(1000);
		String Group2flightcount = driver.findElement(By.xpath("(//span[@class='total_flights'])[3]")).getText().trim();
		int group2count = Integer.parseInt(Group2flightcount) + 1;
		int group2count2 = Returnindex + group2count;
		Thread.sleep(1000);
		WebElement flightreturn2 = w.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//div[@class='searching-flights '])[" + group2count2 + "]")));
		Thread.sleep(1000);
		javascriptclick(flightreturn2);
		javascriptscrolldown(pc.getProceed2());
		w.until(ExpectedConditions.elementToBeClickable(pc.getProceed2()));
		Thread.sleep(1000);
		javascriptclick(pc.getProceed2());
		Thread.sleep(5000);
		javascriptclick(pc.getSubmitbtn());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("Alert not displayed");
		}
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("Duplicate Alert not displayed");
		}
		WebDriverWait wait = new WebDriverWait(driver, 60);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		extractAndWriteRequestID(sheetnum, rownum, cellnum, "//p[@id='setInfoMessage']");
	
	}
}
