package org.mofification;

import java.io.IOException;
import java.util.List;

import org.classFiles.Login;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoAirlinePolicy;
import org.pojoClass.PojoReqInfoModifyReq;
import org.pojoClass.PojoRequest;
import org.pojoClass.PojoSeriesRequest;
import org.utilities.BaseClass;

public class ModifyScenarios extends BaseClass {

	public void SeriesSectorChangeOW(String reqID) throws Throwable
	{
			implicitwaits();
			Login l = new Login();
			l.tc1();
			PojoAirlinePolicy pa = new PojoAirlinePolicy();
			PojoRequest pj = new PojoRequest();
			PojoSeriesRequest pjs = new PojoSeriesRequest();
			Thread.sleep(1000);
			PojoReqInfoModifyReq pr = new PojoReqInfoModifyReq();
			clicks(pr.getModifyrequest());
			WebElement ChangeItenarary = driver.findElement(By.xpath("//a[text()=' Change itinerary ']"));
			clicks(ChangeItenarary);
			mousecurserWait();
			Thread.sleep(1000);
			sendkey(driver.findElement(By.xpath("//input[@id='queryBoxRequestMasterId']")), reqID);
			Thread.sleep(1000);
			clicks(pr.getSearchbtn());
			mousecurserWait();
			WebDriverWait ws = new WebDriverWait(driver, 120);
			WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
			clicks(caches);
			Thread.sleep(1000);
			WebElement ClickChangeItenarary = driver.findElement(By.xpath("//a[text()='Change itinerary ']"));
			clicks(ClickChangeItenarary);
			mousecurserWait();
			Thread.sleep(1000);
			WebElement ModifyTrip = driver.findElement(By.xpath("//a[@title='Modify Request']"));
			clicks(ModifyTrip);
			mousecurserWait();
			clicks(pj.getViewandedit());

			mousecurserWait();
			WebElement Origin = driver.findElement(By.xpath("(//input[@placeholder='Please enter the origin city'])[1]"));
			clear(Origin);
			Thread.sleep(1000);
			sendkey(Origin, "SCL");
			mousecurserWait();
			Thread.sleep(1000);
			down();
			Thread.sleep(1000);
			Enter();
			mousecurserWait();
			WebElement destination = driver.findElement(By.xpath("(//input[contains(@id,'destinationVal')])[1]"));
			clear(destination);
			Thread.sleep(1000);
			sendkey(destination, "BUE");
			mousecurserWait();
			down();
			Thread.sleep(1000);
			Enter();
			mousecurserWait();

			clicks(pj.getSelectdate());
			javascriptscrolldown(pjs.getDateroundtripstartdate());
			Thread.sleep(1000);
			clicks(pjs.getDateroundtripstartdate());
			datepicks("0");
			Thread.sleep(500);
			clicks(pjs.getDateroundtripenddate());
			Thread.sleep(500);
			datepicks2("0");
			mousecurserWait();
			Thread.sleep(1000);
			WebElement proceed = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[contains(@value,'Proceed')])[1]"))); 
			clicks(proceed);
			Thread.sleep(500);
			WebElement proceed2 = driver.findElement(By.xpath("(//input[contains(@value,'Proceed')])[2]"));
			javascriptscrolldown(proceed2);
			Thread.sleep(500);
			clicks(proceed2);
			mousecurserWait();
			Thread.sleep(500);
			// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait = new WebDriverWait(driver, 60);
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
			Thread.sleep(500);
			List<WebElement> allflights2 = driver
					.findElements(By.xpath("//div[@id='columnMainDivId1']//*[contains(@class,'searching-flights-panel')]"));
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


			WebElement createList = driver.findElement(By.xpath("//input[@value='Create list']"));
			clicks(createList);
			WebElement updatebtn = driver.findElement(By.xpath("//input[@id='sendRequest']"));
			mousecurserWait();
			try {
				serieschangeflightOW();serieschangeflightOW();serieschangeflightOW();serieschangeflightOW();serieschangeflightOW();
			} catch (Exception e1) {
				
			}
			clicks(updatebtn);
			try {
				webdriverwaitalert();
			} catch (Exception e) {
				System.out.println("No alert presents");
			}
		
	}
	
	public void seriesDDChangeRT(String reqid) throws IOException, Throwable
	{
		implicitwaits();
		Login l = new Login();
		l.tc1();
		PojoAirlinePolicy pa = new PojoAirlinePolicy();
		PojoRequest pj = new PojoRequest();
		PojoSeriesRequest pjs = new PojoSeriesRequest();
		Thread.sleep(1000);
		PojoReqInfoModifyReq pr = new PojoReqInfoModifyReq();
		clicks(pr.getModifyrequest());
		WebElement ChangeItenarary = driver.findElement(By.xpath("//a[text()=' Change itinerary ']"));
		clicks(ChangeItenarary);
		mousecurserWait();
		Thread.sleep(1000);
		sendkey(driver.findElement(By.xpath("//input[@id='queryBoxRequestMasterId']")), reqid);
		Thread.sleep(1000);
		clicks(pr.getSearchbtn());
		mousecurserWait();
		WebDriverWait ws = new WebDriverWait(driver, 120);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		clicks(caches);
		Thread.sleep(1000);
		WebElement ClickChangeItenarary = driver.findElement(By.xpath("//a[text()='Change itinerary ']"));
		clicks(ClickChangeItenarary);
		mousecurserWait();
		Thread.sleep(1000);
		WebElement ModifyTrip = driver.findElement(By.xpath("//a[@title='Modify Request']"));
		clicks(ModifyTrip);
		mousecurserWait();
		clicks(pj.getViewandedit());
		mousecurserWait();
		clicks(pj.getSelectdate());
		javascriptscrolldown(pjs.getDateroundtripstartdate());
		Thread.sleep(500);
		clicks(pjs.getDateroundtripstartdate());
		datepicksmodify(getdataxlsheet(0, 2, 2));
		Thread.sleep(500);
		clicks(pjs.getDateroundtripenddate());
		Thread.sleep(500);
		datepicks2Modify(getdataxlsheet(0, 2, 3));
		Thread.sleep(500);
		WebElement proceed = driver.findElement(By.xpath("(//input[@aria-label='Proceed to flight selection'])[1]"));
		clicks(proceed);
		Thread.sleep(500);
		driver.findElement(By.xpath("//div//input[@id='lagDaysContent']")).sendKeys("2");
		Thread.sleep(500);
		Enter();
		Thread.sleep(500);
		WebElement proceed2 = driver.findElement(By.xpath("(//input[@aria-label='Proceed to flight selection'])[2]"));
		javascriptscrolldown(proceed2);
		Thread.sleep(500);
		clicks(proceed2);
		mousecurserWait();
		Thread.sleep(500);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 60);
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
		Thread.sleep(500);
		List<WebElement> allflights2 = driver
				.findElements(By.xpath("//div[@id='columnMainDivId1']//*[contains(@class,'searching-flights-panel')]"));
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


		WebElement createList = driver.findElement(By.xpath("//input[@value='Create list']"));
		clicks(createList);
		mousecurserWait();
		Thread.sleep(1000);
		try
		{
			WebElement OK = driver.findElement(By.xpath("//button[contains(text(),'Ok ')]"));
			clicks(OK);
			mousecurserWait();
			Thread.sleep(1000);
			WebElement ViewandClick = driver.findElement(By.xpath("(//a[contains(@id,'seriesListAccordId')])[1]"));
			clicks(ViewandClick);
		}
		catch (Exception e) {
			// TODO: handle exception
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
		
		WebElement updatebtn = driver.findElement(By.xpath("//input[@id='sendRequest']"));

		/*mousecurserWait();
		seriesNoflightDelection();
		seriesNoflightDelection();
		seriesNoflightDelectio2();
		seriesNoflightDelectio2();
*/
		clicks(updatebtn);
		try {
			webdriverwaitalert();
		} catch (Exception eee) {
			System.out.println("No alert presents");
		}


	}

	
}
	
	public void AdhocModifyDateChange(String reqid) throws Throwable
	
	{

		implicitwaits();
		Login login = new Login();
		login.tc1();
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		PojoReqInfoModifyReq pj = new PojoReqInfoModifyReq();
		clicks(pj.getModifyrequest());
		Thread.sleep(1000);
		clicks(pj.getChangeitenery());
		Thread.sleep(5000);
		sendkey(pj.getUpsizeReqIDtextBox(), reqid);
		Thread.sleep(1000);
		clicks(pj.getSearchbtn());
		mousecurserWait();
		WebElement Changeitnerybtn = driver
				.findElement(By.xpath("//div//a[contains(@title,'Click here to change the itinerary of request')]"));
		Thread.sleep(1000);
		javascriptclick(Changeitnerybtn);
		mousecurserWait();
		WebElement trip1date = driver.findElement(By.xpath("//input[@placeholder='Select departure date']"));
		javascriptclick(trip1date);
		datepicksmodify("53");
		mousecurserWait();
		List<WebElement> allflights = driver.findElements(By.xpath("//*[contains(@class,'searching-flights-panel')]"));
		for (int i = 0; i < allflights.size(); i++) {
			WebElement flight = allflights.get(i);
			Thread.sleep(310);
			clicks(flight);
			mousecurserWait();
			Thread.sleep(1000);
			WebElement SeatInavailablityalertOkbtn = driver.findElement(By.xpath("//button[text()='Ok ']"));
			if (SeatInavailablityalertOkbtn.isDisplayed()) {
				clicks(SeatInavailablityalertOkbtn);
				Thread.sleep(500);
			} else {
				break;
			}
		}
		WebElement updatebtn = driver.findElement(By.xpath("//input[@id='sendRequest']"));
		clicks(updatebtn);
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
	}
	
	public void AdhocModifySectorChange(String reqid) throws Throwable
	{

		implicitwaits();
		Login login = new Login();
		login.tc1();
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		PojoReqInfoModifyReq pj = new PojoReqInfoModifyReq();
		clicks(pj.getModifyrequest());
		Thread.sleep(1000);
		clicks(pj.getChangeitenery());
		Thread.sleep(5000);
		sendkey(pj.getUpsizeReqIDtextBox(), reqid);
		Thread.sleep(1000);
		clicks(pj.getSearchbtn());
		mousecurserWait();
		WebElement Changeitnerybtn = driver
				.findElement(By.xpath("//div//a[contains(@title,'Click here to change the itinerary of request')]"));
		Thread.sleep(1000);
		javascriptclick(Changeitnerybtn);
		mousecurserWait();
		WebElement destination = driver.findElement(By.xpath("(//input[contains(@id,'destinationVal')])[1]"));
		clear(destination);
		Thread.sleep(500);
		sendkey(destination, getdataxlsheet(0, 2, 0));
		mousecurserWait();
		down();
		Thread.sleep(1000);
		Enter();
		mousecurserWait();
		Thread.sleep(1000);
		try
		{
			System.out.println("The Flight has been already selected");
		}
		catch (Exception e) {
			// TODO: handle exception
			
			List<WebElement> allflights = driver.findElements(By.xpath("//*[contains(@class,'searching-flights-panel')]"));
			for (int i = 0; i < allflights.size(); i++) {
				WebElement flight = allflights.get(i);
				Thread.sleep(300);
				clicks(flight);
				mousecurserWait();
				Thread.sleep(1000);
				WebElement SeatInavailablityalertOkbtn = driver.findElement(By.xpath("//button[text()='Ok ']"));
				if (SeatInavailablityalertOkbtn.isDisplayed()) {
					clicks(SeatInavailablityalertOkbtn);
					Thread.sleep(500);
				} else {
					break;
				}
			}
		}
		WebElement updatebtn = driver.findElement(By.xpath("//input[@id='sendRequest']"));
		clicks(updatebtn);
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
	}
	
	public void AdhocModifyTripTypeChange(String reqid) throws Throwable
	{
		

		implicitwaits();
		Login login = new Login();
		login.tc1();
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		PojoReqInfoModifyReq pj = new PojoReqInfoModifyReq();
		clicks(pj.getModifyrequest());
		Thread.sleep(1000);
		clicks(pj.getChangeitenery());
		Thread.sleep(5000);
		sendkey(pj.getUpsizeReqIDtextBox(), reqid);
		Thread.sleep(1000);
		clicks(pj.getSearchbtn());
		mousecurserWait();
		WebElement Changeitnerybtn = driver
				.findElement(By.xpath("//div//a[contains(@title,'Click here to change the itinerary of request')]"));
		Thread.sleep(1000);
		javascriptclick(Changeitnerybtn);
		mousecurserWait();
		WebElement oneway = driver.findElement(By.xpath("//label//a//span[text()=' One-way ']"));
		javascriptscrolltop(oneway);
		Thread.sleep(1000);
		javascriptclick(oneway);
		mousecurserWait();
		Thread.sleep(1000);
		/*WebElement destination = driver.findElement(By.xpath("(//input[contains(@id,'destinationVal')])[1]"));
		clear(destination);
		Thread.sleep(500);
		sendkey(destination, "AEP");
		mousecurserWait();
		down();
		Thread.sleep(1000);
		Enter();*/
	    try
	    {
	    	System.out.println("The flight has been selected already");
	    }
	    catch (Exception e) {
			// TODO: handle exception
	
		mousecurserWait();
		List<WebElement> allflights = driver.findElements(By.xpath("//*[contains(@class,'searching-flights-panel')]"));
		for (int i = 0; i < allflights.size(); i++) {
			WebElement flight = allflights.get(i);
			Thread.sleep(300);
			clicks(flight);
			mousecurserWait();
			Thread.sleep(1000);
			WebElement SeatInavailablityalertOkbtn = driver.findElement(By.xpath("//button[text()='Ok ']"));
			if (SeatInavailablityalertOkbtn.isDisplayed()) {
				clicks(SeatInavailablityalertOkbtn);
				Thread.sleep(500);
			} else {
				break;
			}
		}
	    }
		WebElement updatebtn = driver.findElement(By.xpath("//input[@id='sendRequest']"));
		clicks(updatebtn);
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
	}
	
	
}