package org.classFiles;

import java.awt.Dimension;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoAirlineUser;
import org.pojoClass.PojoReqInfoModifyReq;
import org.utilities.BaseClass;

public class FareOverride extends BaseClass {
	
	public static void AdhocOneWayOverride(String reqid) throws Throwable {

		implicitwaits();
		AirlineLogin air = new AirlineLogin();
		air.tc1();
		mousecurserWait();
		PojoAirlineUser pj = new PojoAirlineUser();
		clicks(pj.getResetbtn());
		Thread.sleep(3000);
		sendkey(pj.getReqidsearch(), reqid);
		Thread.sleep(1000);
		clicks(pj.getSearchbtn());
		mousecurserWait();
		// Thread.sleep(1000);
		WebElement gotit = driver.findElement(By.xpath("//button[text()='Got it ']"));
		clicks(gotit);
		Thread.sleep(1000);
		clicks(pj.getProcessbtn());
		mousecurserWait();
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 60);
		try {
			//WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait1 = new WebDriverWait(driver, 5);
			WebElement processalert = driver.findElement(By.xpath("//em//button//span[text()='Yes']"));
			wait1.until(ExpectedConditions.elementToBeClickable(processalert));
			Thread.sleep(1000);
			clicks(processalert);
		} catch (Exception e) {
			System.out.println("No alert message displayed");
		}
		mousecurserWait();
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(pj.getApprovebtn()));
		javascriptscrolltop(pj.getApprovebtn());
		/*
		 * Thread.sleep(1000); javascriptscrolltop(pj.getApprovebtn());
		 * Thread.sleep(2000); WebDriverWait wait1 = new WebDriverWait(driver,
		 * Duration.ofSeconds(50));
		 */
		//WebDriverWait wait1 = new WebDriverWait(driver, 40);
		// wait1.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div//span[contains(text(),
		// 'Please Wait')]")));
		// Thread.sleep(2000);
		//doubleclicks(pj.getAdhocaddflight1taxclip());
		//wait.until(ExpectedConditions.elementToBeClickable(pj.getGetAdultFareBox()));
		Thread.sleep(2000);
		WebElement basefare = driver.findElement(By.xpath("(//div[contains(@id,'flightGrid')]//table[@class='x-grid-table x-grid-table-resizer'])[1]//td[15]//div//a"));
		//javascriptscrolldown(basefare);
		//Thread.sleep(1000);
		String message = basefare.getText();
		System.out.println("Message after double click: " + message);
		javascriptscrolltop(basefare);
		Thread.sleep(1000);
		doubleclicks(basefare);
//		Actions actions = new Actions(driver);
//		actions.doubleClick(basefare).perform();
		//doubleclicks(basefare);
		System.out.println("DoubleClicked");
		mousecurserWait();
		Thread.sleep(1000);
		clear(pj.getAdultbasefare());
		sendkey(pj.getAdultbasefare(), getdataxlsheet(0, 1, 10));
		Thread.sleep(1000);
		clear(pj.getChildBasefare());
		sendkey(pj.getChildBasefare(), getdataxlsheet(0, 1, 11));
		Thread.sleep(1000);
		clear(pj.getInfantBasefare());
		sendkey(pj.getInfantBasefare(), getdataxlsheet(0, 1, 12));
		Thread.sleep(1000);
		Thread.sleep(1000);
		WebElement remarks = driver.findElement(By.xpath("//textarea[@name='displacementFareRemarks']"));
		sendkey(remarks, "fare");
		Thread.sleep(1000);
		/*
		 * WebElement fareOverrideoption = wait
		 * .until(ExpectedConditions.elementToBeClickable(By.
		 * xpath("//ul//li[text()='Fare override']"))); clicks(fareOverrideoption);
		 * Thread.sleep(1000);
		 */
		WebElement submitbtn = driver.findElement(By.xpath("//div[@id='fareEditSubmit']"));
		clicks(submitbtn);
		Thread.sleep(1000);
		mousecurserWait();
		WebElement yesbtn = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='Yes']")));
		clicks(yesbtn);
		mousecurserWait();
		WebElement OK = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='OK']")));
		clicks(OK);
		// screenshots(reqid + "Conference_OW_ProcessPageGroup1_OnwardFare and Tax");
		wait.until(ExpectedConditions.elementToBeClickable(pj.getAddflight1()));
		javascriptscrolldown(pj.getAddflight1());
		clicks(pj.getAddflight1());
		mousecurserWait();
		Thread.sleep(1000);
		clicks(pj.getApprovebtn());
		try {
			// WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait2 = new WebDriverWait(driver, 10);
			wait2.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			Thread.sleep(1000);
			alert.accept();

		} catch (Exception e) {
			System.out.println("NO alert message displayed");
		}
		try {
			WebDriverWait wait2 = new WebDriverWait(driver, 5);
			//WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(5));
			WebElement Nobtn = wait2
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='No']")));
			Thread.sleep(1000);
			clicks(Nobtn);

		} catch (Exception e) {
			// TODO: handle exception
		}
		try {
			// WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait2 = new WebDriverWait(driver, 10);
			wait2.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			Thread.sleep(1000);
			alert.accept();

		} catch (Exception e) {
			System.out.println("NO alert message displayed");
		}
		
		try {
			WebElement upsale = driver.findElement(By.xpath("//div[contains(@id,'messagebox')]//span[contains(text(),'No')]"));
			clicks(upsale);
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println("Upsale popup is not presented");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='OK']")));
	}
	public void AdhocRTOverride(String reqid) throws Throwable
	{
		implicitwaits();
		AirlineLogin air = new AirlineLogin();
		air.tc1();
		mousecurserWait();
		PojoAirlineUser pj = new PojoAirlineUser();
		clicks(pj.getResetbtn());
		Thread.sleep(3000);
		sendkey(pj.getReqidsearch(), reqid);
		Thread.sleep(1000);
		clicks(pj.getSearchbtn());
		mousecurserWait();
		// Thread.sleep(1000);
		WebElement gotit = driver.findElement(By.xpath("//button[text()='Got it ']"));
		clicks(gotit);
		Thread.sleep(1000);
		clicks(pj.getProcessbtn());
		mousecurserWait();
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 60);
		try {
			//WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait1 = new WebDriverWait(driver, 5);
			WebElement processalert = driver.findElement(By.xpath("//em//button//span[text()='Yes']"));
			wait1.until(ExpectedConditions.elementToBeClickable(processalert));
			Thread.sleep(1000);
			clicks(processalert);
		} catch (Exception e) {
			System.out.println("No alert message displayed");
		}
		mousecurserWait();
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(pj.getApprovebtn()));
		javascriptscrolltop(pj.getApprovebtn());
		/*
		 * Thread.sleep(1000); javascriptscrolltop(pj.getApprovebtn());
		 * Thread.sleep(2000); WebDriverWait wait1 = new WebDriverWait(driver,
		 * Duration.ofSeconds(50));
		 */
		//WebDriverWait wait1 = new WebDriverWait(driver, 40);
		// wait1.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div//span[contains(text(),
		// 'Please Wait')]")));
		// Thread.sleep(2000);
		//doubleclicks(pj.getAdhocaddflight1taxclip());
		//wait.until(ExpectedConditions.elementToBeClickable(pj.getGetAdultFareBox()));
		Thread.sleep(2000);
		WebElement basefare = driver.findElement(By.xpath("(//div[contains(@id,'flightGrid')]//table[@class='x-grid-table x-grid-table-resizer'])[1]//td[15]//div//a"));
		//javascriptscrolldown(basefare);
		//Thread.sleep(1000);
		String message = basefare.getText();
		System.out.println("Message after double click: " + message);
		javascriptscrolltop(basefare);
		Thread.sleep(1000);
		doubleclicks(basefare);
//		Actions actions = new Actions(driver);
//		actions.doubleClick(basefare).perform();
		//doubleclicks(basefare);
		System.out.println("DoubleClicked");
		mousecurserWait();
		Thread.sleep(1000);
		clear(pj.getAdultbasefare());
		sendkey(pj.getAdultbasefare(), getdataxlsheet(0, 1, 10));
		Thread.sleep(1000);
		clear(pj.getChildBasefare());
		sendkey(pj.getChildBasefare(), getdataxlsheet(0, 1, 11));
		Thread.sleep(1000);
		clear(pj.getInfantBasefare());
		sendkey(pj.getInfantBasefare(), getdataxlsheet(0, 1, 12));
		Thread.sleep(1000);
		Thread.sleep(1000);
		WebElement remarks = driver.findElement(By.xpath("//textarea[@name='displacementFareRemarks']"));
		sendkey(remarks, "fare");
		Thread.sleep(1000);
		/*
		 * WebElement fareOverrideoption = wait
		 * .until(ExpectedConditions.elementToBeClickable(By.
		 * xpath("//ul//li[text()='Fare override']"))); clicks(fareOverrideoption);
		 * Thread.sleep(1000);
		 */
		WebElement submitbtn = driver.findElement(By.xpath("//div[@id='fareEditSubmit']"));
		clicks(submitbtn);
		Thread.sleep(1000);
		mousecurserWait();
		WebElement yesbtn = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='Yes']")));
		clicks(yesbtn);
		mousecurserWait();
		WebElement OK = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='OK']")));
		clicks(OK);
		// screenshots(reqid + "Conference_OW_ProcessPageGroup1_OnwardFare and Tax");
		wait.until(ExpectedConditions.elementToBeClickable(pj.getAddflight1()));
		javascriptscrolldown(pj.getAddflight1());
		clicks(pj.getAddflight1());
		Thread.sleep(1000);
		clicks(pj.getAdhocflightsector2());
		mousecurserWait();
		Thread.sleep(1000);
		String selectedflightReturn = driver
				.findElement(By.xpath("((//table[@class='x-grid-table x-grid-table-resizer'])[2]//tr[3]//td//div)[4]"))
				.getText().trim();
		List<WebElement> allflightnumbersreturn = driver
				.findElements(By.xpath("(//div[contains(@id,'flightGrid')])[4]//tr//td[2]//div"));
		int indexx = 0;
		for (int i = 0; i < allflightnumbersreturn.size(); i++) {
			String flightnumber = allflightnumbersreturn.get(i).getText().trim();
			System.out.println(flightnumber);
			if (flightnumber.equalsIgnoreCase(selectedflightReturn)) {
				indexx = i + 2;
				System.out.println(indexx);
				break;
			}
		}
		String index2 = String.valueOf(indexx);
		WebElement flight2tax = driver
				.findElement(By.xpath("((//div[contains(@id,'flightGrid')])[4]//tr[" + index2 + "]//td[14]//div)"));
		Thread.sleep(1000);
		movetoelements(flight2tax);
		Thread.sleep(1000);
		screenshots(reqid + "Adhoc_RT_ProcessPage_ReturnFare and Tax");
		Thread.sleep(500);
		WebElement flight2select = driver.findElement(
				By.xpath("((//div[contains(@id,'flightGrid')])[4]//tr[" + index2 + "]//td[last()]//div)[1]//img[1]"));
		clicks(flight2select);
		mousecurserWait();
		Thread.sleep(1000);
		clicks(pj.getApprovebtn());
		try {
			// WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait2 = new WebDriverWait(driver, 10);
			wait2.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			Thread.sleep(1000);
			alert.accept();

		} catch (Exception e) {
			System.out.println("NO alert message displayed");
		}
		try {
			WebDriverWait wait2 = new WebDriverWait(driver, 5);
			//WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(5));
			WebElement Nobtn = wait2
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='No']")));
			Thread.sleep(1000);
			clicks(Nobtn);

		} catch (Exception e) {
			// TODO: handle exception
		}
		try {
			// WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait2 = new WebDriverWait(driver, 10);
			wait2.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			Thread.sleep(1000);
			alert.accept();

		} catch (Exception e) {
			System.out.println("NO alert message displayed");
		}
		try {
			WebElement upsale = driver.findElement(By.xpath("//div[contains(@id,'messagebox')]//span[contains(text(),'No')]"));
			clicks(upsale);
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println("Upsale popup is not presented");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='OK']")));
	}
	


public void AdhoMCOverrideTrip1(String reqid) throws Throwable
{
	implicitwaits();
	AirlineLogin air = new AirlineLogin();
	air.tc1();
	mousecurserWait();
	PojoAirlineUser pj = new PojoAirlineUser();
	clicks(pj.getResetbtn());
	Thread.sleep(3000);
	sendkey(pj.getReqidsearch(), reqid);
	Thread.sleep(1000);
	clicks(pj.getSearchbtn());
	mousecurserWait();
	// Thread.sleep(1000);
	WebElement gotit = driver.findElement(By.xpath("//button[text()='Got it ']"));
	clicks(gotit);
	Thread.sleep(1000);
	clicks(pj.getProcessbtn());
	mousecurserWait();
	// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	WebDriverWait wait = new WebDriverWait(driver, 60);
	try {
		//WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait1 = new WebDriverWait(driver, 5);
		WebElement processalert = driver.findElement(By.xpath("//em//button//span[text()='Yes']"));
		wait1.until(ExpectedConditions.elementToBeClickable(processalert));
		Thread.sleep(1000);
		clicks(processalert);
	} catch (Exception e) {
		System.out.println("No alert message displayed");
	}
	mousecurserWait();
	Thread.sleep(1000);
	wait.until(ExpectedConditions.elementToBeClickable(pj.getApprovebtn()));
	javascriptscrolltop(pj.getApprovebtn());
	/*
	 * Thread.sleep(1000); javascriptscrolltop(pj.getApprovebtn());
	 * Thread.sleep(2000); WebDriverWait wait1 = new WebDriverWait(driver,
	 * Duration.ofSeconds(50));
	 */
	//WebDriverWait wait1 = new WebDriverWait(driver, 40);
	// wait1.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div//span[contains(text(),
	// 'Please Wait')]")));
	// Thread.sleep(2000);
	//doubleclicks(pj.getAdhocaddflight1taxclip());
	//wait.until(ExpectedConditions.elementToBeClickable(pj.getGetAdultFareBox()));
	Thread.sleep(2000);
	WebElement basefare = driver.findElement(By.xpath("(//div[contains(@id,'flightGrid')]//table[@class='x-grid-table x-grid-table-resizer'])[1]//td[15]//div//a"));
	//javascriptscrolldown(basefare);
	//Thread.sleep(1000);
	String message = basefare.getText();
	System.out.println("Message after double click: " + message);
	javascriptscrolltop(basefare);
	Thread.sleep(1000);
	doubleclicks(basefare);
//	Actions actions = new Actions(driver);
//	actions.doubleClick(basefare).perform();
	//doubleclicks(basefare);
	System.out.println("DoubleClicked");
	mousecurserWait();
	Thread.sleep(1000);
	clear(pj.getAdultbasefare());
	sendkey(pj.getAdultbasefare(), getdataxlsheet(0, 1, 10));
	Thread.sleep(1000);
	clear(pj.getChildBasefare());
	sendkey(pj.getChildBasefare(), getdataxlsheet(0, 1, 11));
	Thread.sleep(1000);
	clear(pj.getInfantBasefare());
	sendkey(pj.getInfantBasefare(), getdataxlsheet(0, 1, 12));
	Thread.sleep(1000);
	Thread.sleep(1000);
	Thread.sleep(1000);
	clear(pj.getChildBasefare());
	sendkey(pj.getChildBasefare(), getdataxlsheet(0, 1, 11));
	Thread.sleep(1000);
	clear(pj.getInfantBasefare());
	sendkey(pj.getInfantBasefare(), getdataxlsheet(0, 1, 12));
	Thread.sleep(1000);
	
	WebElement remarks = driver.findElement(By.xpath("//textarea[@name='displacementFareRemarks']"));
	sendkey(remarks, "fare");
	Thread.sleep(1000);
	/*
	 * WebElement fareOverrideoption = wait
	 * .until(ExpectedConditions.elementToBeClickable(By.
	 * xpath("//ul//li[text()='Fare override']"))); clicks(fareOverrideoption);
	 * Thread.sleep(1000);
	 */
	WebElement submitbtn = driver.findElement(By.xpath("//div[@id='fareEditSubmit']"));
	clicks(submitbtn);
	Thread.sleep(1000);
	mousecurserWait();
	WebElement yesbtn = wait
			.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='Yes']")));
	clicks(yesbtn);
	mousecurserWait();
	WebElement OK = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='OK']")));
	clicks(OK);
	// screenshots(reqid + "Conference_OW_ProcessPageGroup1_OnwardFare and Tax");
	wait.until(ExpectedConditions.elementToBeClickable(pj.getAddflight1()));
	javascriptscrolldown(pj.getAddflight1());
	clicks(pj.getAddflight1());
	Thread.sleep(1000);
	clicks(pj.getAdhocflightsector2());
	mousecurserWait();
	Thread.sleep(1000);
	String selectedflightReturn = driver
			.findElement(By.xpath("((//table[@class='x-grid-table x-grid-table-resizer'])[2]//tr[3]//td//div)[4]"))
			.getText().trim();
	List<WebElement> allflightnumbersreturn = driver
			.findElements(By.xpath("(//div[contains(@id,'flightGrid')])[4]//tr//td[2]//div"));
	int indexx = 0;
	for (int i = 0; i < allflightnumbersreturn.size(); i++) {
		String flightnumber = allflightnumbersreturn.get(i).getText().trim();
		System.out.println(flightnumber);
		if (flightnumber.equalsIgnoreCase(selectedflightReturn)) {
			indexx = i + 2;
			System.out.println(indexx);
			break;
		}
	}
	String index2 = String.valueOf(indexx);
	WebElement flight2tax = driver
			.findElement(By.xpath("((//div[contains(@id,'flightGrid')])[4]//tr[" + index2 + "]//td[14]//div)"));
	Thread.sleep(1000);
	movetoelements(flight2tax);
	Thread.sleep(1000);
	screenshots(reqid + "Adhoc_RT_ProcessPage_ReturnFare and Tax");
	Thread.sleep(500);
	WebElement flight2select = driver.findElement(
			By.xpath("((//div[contains(@id,'flightGrid')])[4]//tr[" + index2 + "]//td[last()]//div)[1]//img[1]"));
	clicks(flight2select);
	mousecurserWait();
	Thread.sleep(1000);
	clicks(pj.getApprovebtn());
	try {
		// WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait2 = new WebDriverWait(driver, 10);
		wait2.until(ExpectedConditions.alertIsPresent());
		Alert alert = driver.switchTo().alert();
		Thread.sleep(1000);
		alert.accept();

	} catch (Exception e) {
		System.out.println("NO alert message displayed");
	}
	try {
		WebDriverWait wait2 = new WebDriverWait(driver, 5);
		//WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement Nobtn = wait2
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='No']")));
		Thread.sleep(1000);
		clicks(Nobtn);

	} catch (Exception e) {
		// TODO: handle exception
	}
	try {
		// WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait2 = new WebDriverWait(driver, 10);
		wait2.until(ExpectedConditions.alertIsPresent());
		Alert alert = driver.switchTo().alert();
		Thread.sleep(1000);
		alert.accept();

	} catch (Exception e) {
		System.out.println("NO alert message displayed");
	}
	
	try {
		WebElement upsale = driver.findElement(By.xpath("//div[contains(@id,'messagebox')]//span[contains(text(),'No')]"));
		clicks(upsale);
	}
	catch (Exception e) {
		// TODO: handle exception
		System.out.println("Upsale popup is not presented");
	}
	
	
	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='OK']")));
}

public static void OverrideSeriesOneWayGroup1(String reqid) throws Throwable {

	implicitwaits();
	AirlineLogin air = new AirlineLogin();
	air.tc1();
	mousecurserWait();
	PojoAirlineUser pj = new PojoAirlineUser();
	PojoReqInfoModifyReq pr = new PojoReqInfoModifyReq();
	clicks(pj.getResetbtn());
	Thread.sleep(5000);
	sendkey(pj.getReqidsearch(), reqid);
	Thread.sleep(1000);
	clicks(pj.getSearchbtn());
	mousecurserWait();
	WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
	clicks(caches);
	Thread.sleep(1000);
	clicks(pj.getProcessbtn());
	// WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(40));
	WebDriverWait ws = new WebDriverWait(driver, 60);
	try {
		WebElement processalert = driver.findElement(By.xpath("//span[contains(text(),'Yes')]"));
		// WebDriverWait ws1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait ws1 = new WebDriverWait(driver, 5);
		ws1.until(ExpectedConditions.elementToBeClickable(processalert));
		Thread.sleep(1000);
		clicks(processalert);
	} catch (Exception e) {
		System.out.println("Alert does not displayed");
	}
	mousecurserWait();
	try {
		WebDriverWait wss = new WebDriverWait(driver, 10);
		// WebDriverWait wss = new WebDriverWait(driver, Duration.ofSeconds(10));
		clicks(pr.getBatchrun());
		mousecurserWait();
		WebElement batchrunalert = driver.findElement(By.xpath("//div//div//em//button//span[text()='OK']"));
		wss.until(ExpectedConditions.elementToBeClickable(batchrunalert));
		Thread.sleep(1000);
		clicks(batchrunalert);
		Thread.sleep(1000);
		WebElement close = driver.findElement(By.xpath("(//div//img[@class='x-tool-close'])[1]"));
		clicks(close);
		Thread.sleep(1000);
		clicks(pj.getProcessbtn());
	} catch (Exception e1) {
		System.out.println("Already batch runned");
	}
	mousecurserWait();
    List<WebElement> Checkbox = driver.findElements(By.xpath("//div[contains(@class,'x-grid-row-checker')]"));
    int Count = Checkbox.size();
    
	if(Count<=1)
	{
		String selectedflight = driver
				.findElement(By.xpath("((//table[@class='x-grid-table x-grid-table-resizer'])[2]//tr[2]//td//div)[3]"))
				.getText().trim();
		List<WebElement> allflightnumbers = driver
				.findElements(By.xpath("(//div[contains(@id,'flightDetails')])[2]//tr//td[2]//div"));
		int index = 0;
		for (int i = 0; i < allflightnumbers.size(); i++) {
			String flightnumber = allflightnumbers.get(i).getText().trim();
			if (flightnumber.equalsIgnoreCase(selectedflight)) {
				index = i + 1;
				break;
			}
		}
		String index1 = String.valueOf(index);
		WebElement flight1 = driver.findElement(By.xpath("(//div//div[@class='x-grid-row-checker'])[" + index1 + "]"));
		Thread.sleep(1000);
		clicks(flight1);
		Thread.sleep(1000);
		WebElement web2 = driver.findElement(By.xpath("(//input[contains(@name,'flightCheckBox')])[1]"));
		clicks(web2);
		
	
	}
	else
	{
		// TODO: handle exception
		WebElement SecondFlightCheckbox = driver.findElement(By.xpath("((//div[contains(@id,'flightGrid')])[1]//span[@class='x-column-header-text'])[last()]"));
		clicks(SecondFlightCheckbox);
	    Thread.sleep(1000);
	    WebElement SelectallflightforSecond = driver.findElement(By.xpath("(//input[@type='checkbox'])[1]"));
	    clicks(SelectallflightforSecond);
	    Thread.sleep(1000);
	    WebElement SelectallflightforSecond1 = driver.findElement(By.xpath("(//input[@type='checkbox'])[2]"));
	    clicks(SelectallflightforSecond1);
	}
	
	
	WebElement Group1 = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[contains(@id,'flightScheduleMatrixPanel')]//span[contains(@id,'selectedFlightMatrixText')])[1]")));
    clicks(Group1);
	mousecurserWait();
	Thread.sleep(1000);
	clear(pj.getAdultbasefare());
	sendkey(pj.getAdultbasefare(), getdataxlsheet(0, 1, 10));
	Thread.sleep(1000);
	clear(pj.getChildBasefare());
	sendkey(pj.getChildBasefare(), getdataxlsheet(0, 1, 11));
	Thread.sleep(1000);
	clear(pj.getInfantBasefare());
	sendkey(pj.getInfantBasefare(), getdataxlsheet(0, 1, 12));
	Thread.sleep(1000);
	WebElement remarks = driver.findElement(By.xpath("//textarea[@name='displacementFareRemarks']"));
	sendkey(remarks, "fare");
	Thread.sleep(1000);
	WebElement submitbtn = driver.findElement(By.xpath("//span[contains(text(),'Submit')]"));
	clicks(submitbtn);
	Thread.sleep(1000);
	mousecurserWait();
	WebElement yesbtn = ws
			.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='Yes']")));
	clicks(yesbtn);
	mousecurserWait();
	WebElement OK = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='OK']")));
	clicks(OK);
	
	
	mousecurserWait();
	WebElement sectorTop = driver.findElement(By.xpath("(//span[@class='x-tab-inner'])[1]"));
	javascriptscrolltop(sectorTop);
	Thread.sleep(1000);
	screenshots(reqid + "Series_OW_ProcessPage_Fare and Tax");
	javascriptscrolldown(pj.getApprovebtn());
	Thread.sleep(1000);
	screenshots(reqid + "Series_OW_ProcessPage_TotalFare_page");
	Thread.sleep(500);
	WebElement contractdetails = driver.findElement(By.xpath("//div//u[text()='Contract details ']"));
	clicks(contractdetails);
	WebElement contractName = ws
			.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='cls-group-parent']//a")));
	javascriptscrolltop(contractName);
	screenshots(reqid + "Series_OW_ProcessPage_ContractDetails");
	Thread.sleep(1000);
	WebElement closebtn = driver.findElement(By.xpath("//span[contains(text(),'?')]"));
	clicks(closebtn);
	Thread.sleep(1000);
	javascriptscrolltop(pj.getApprovebtn());
	Thread.sleep(500);
	clicks(pj.getApprovebtn());
	Thread.sleep(2000);
	try {
		webdriverwaitalert();
	} catch (Exception e) {
		// TODO: handle exception
	}
	try {
		WebDriverWait wss = new WebDriverWait(driver, 10);
		// WebDriverWait wss = new WebDriverWait(driver, Duration.ofSeconds(10));
		wss.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='No']")));
		WebElement upsalealert = wss
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='No']")));
		Thread.sleep(1000);
		clicks(upsalealert);
	} catch (Exception e) {
		System.out.println("Alert does not displayed");
	}
	try {
		WebElement upsale = driver.findElement(By.xpath("//div[contains(@id,'messagebox')]//span[contains(text(),'No')]"));
		clicks(upsale);
	}
	catch (Exception e) {
		// TODO: handle exception
		System.out.println("Upsale popup is not presented");
	}
	ws.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='OK']")));
}


public static void OverrideSeriesOneWayGroup2(String reqid) throws Throwable {

	implicitwaits();
	AirlineLogin air = new AirlineLogin();
	air.tc1();
	mousecurserWait();
	PojoAirlineUser pj = new PojoAirlineUser();
	PojoReqInfoModifyReq pr = new PojoReqInfoModifyReq();
	clicks(pj.getResetbtn());
	Thread.sleep(5000);
	sendkey(pj.getReqidsearch(), reqid);
	Thread.sleep(1000);
	clicks(pj.getSearchbtn());
	mousecurserWait();
	WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
	clicks(caches);
	Thread.sleep(1000);
	clicks(pj.getProcessbtn());
	// WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(40));
	WebDriverWait ws = new WebDriverWait(driver, 60);
	try {
		WebElement processalert = driver.findElement(By.xpath("//span[contains(text(),'Yes')]"));
		// WebDriverWait ws1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait ws1 = new WebDriverWait(driver, 5);
		ws1.until(ExpectedConditions.elementToBeClickable(processalert));
		Thread.sleep(1000);
		clicks(processalert);
	} catch (Exception e) {
		System.out.println("Alert does not displayed");
	}
	mousecurserWait();
	try {
		WebDriverWait wss = new WebDriverWait(driver, 10);
		// WebDriverWait wss = new WebDriverWait(driver, Duration.ofSeconds(10));
		clicks(pr.getBatchrun());
		mousecurserWait();
		WebElement batchrunalert = driver.findElement(By.xpath("//div//div//em//button//span[text()='OK']"));
		wss.until(ExpectedConditions.elementToBeClickable(batchrunalert));
		Thread.sleep(1000);
		clicks(batchrunalert);
		Thread.sleep(1000);
		WebElement close = driver.findElement(By.xpath("(//div//img[@class='x-tool-close'])[1]"));
		clicks(close);
		Thread.sleep(1000);
		clicks(pj.getProcessbtn());
	} catch (Exception e1) {
		System.out.println("Already batch runned");
	}
	mousecurserWait();
    List<WebElement> Checkbox = driver.findElements(By.xpath("//div[contains(@class,'x-grid-row-checker')]"));
    int Count = Checkbox.size();
    
	/*if(Count<=1)
	{
		String selectedflight = driver
				.findElement(By.xpath("((//table[@class='x-grid-table x-grid-table-resizer'])[2]//tr[2]//td//div)[3]"))
				.getText().trim();
		List<WebElement> allflightnumbers = driver
				.findElements(By.xpath("(//div[contains(@id,'flightDetails')])[2]//tr//td[2]//div"));
		int index = 0;
		for (int i = 0; i < allflightnumbers.size(); i++) {
			String flightnumber = allflightnumbers.get(i).getText().trim();
			if (flightnumber.equalsIgnoreCase(selectedflight)) {
				index = i + 1;
				break;
			}
		}
		String index1 = String.valueOf(index);
		WebElement flight1 = driver.findElement(By.xpath("(//div//div[@class='x-grid-row-checker'])[" + index1 + "]"));
		Thread.sleep(1000);
		clicks(flight1);
		Thread.sleep(1000);
		WebElement web2 = driver.findElement(By.xpath("(//input[contains(@name,'flightCheckBox')])[1]"));
		clicks(web2);
		
	
	}
	else
	{
		// TODO: handle exception
		WebElement SecondFlightCheckbox = driver.findElement(By.xpath("((//div[contains(@id,'flightGrid')])[1]//span[@class='x-column-header-text'])[last()]"));
		clicks(SecondFlightCheckbox);
	    Thread.sleep(1000);
	    WebElement SelectallflightforSecond = driver.findElement(By.xpath("(//input[@type='checkbox'])[1]"));
	    clicks(SelectallflightforSecond);
	    Thread.sleep(1000);
	    WebElement SelectallflightforSecond1 = driver.findElement(By.xpath("(//input[@type='checkbox'])[2]"));
	    clicks(SelectallflightforSecond1);
	}
	*/
	
	WebElement Group2 = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[contains(@id,'flightScheduleMatrixPanel')]//span[contains(@id,'selectedFlightMatrixText')])[2]")));
    clicks(Group2);
	mousecurserWait();
	Thread.sleep(1000);
	clear(pj.getAdultbasefare());
	sendkey(pj.getAdultbasefare(), getdataxlsheet(0, 1, 10));
	Thread.sleep(1000);
	clear(pj.getChildBasefare());
	sendkey(pj.getChildBasefare(), getdataxlsheet(0, 1, 11));
	Thread.sleep(1000);
	clear(pj.getInfantBasefare());
	sendkey(pj.getInfantBasefare(), getdataxlsheet(0, 1, 12));
	Thread.sleep(1000);
	WebElement remarks = driver.findElement(By.xpath("//textarea[@name='displacementFareRemarks']"));
	sendkey(remarks, "fare");
	Thread.sleep(1000);
	WebElement submitbtn = driver.findElement(By.xpath("//span[contains(text(),'Submit')]"));
	clicks(submitbtn);
	Thread.sleep(1000);
	mousecurserWait();
	WebElement yesbtn = ws
			.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='Yes']")));
	clicks(yesbtn);
	mousecurserWait();
	WebElement OK = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='OK']")));
	clicks(OK);
	
	
	mousecurserWait();
	WebElement sectorTop = driver.findElement(By.xpath("(//span[@class='x-tab-inner'])[1]"));
	javascriptscrolltop(sectorTop);
	Thread.sleep(1000);
	screenshots(reqid + "Series_OW_ProcessPage_Fare and Tax");
	javascriptscrolldown(pj.getApprovebtn());
	Thread.sleep(1000);
	screenshots(reqid + "Series_OW_ProcessPage_TotalFare_page");
	Thread.sleep(500);
	WebElement contractdetails = driver.findElement(By.xpath("//div//u[text()='Contract details ']"));
	clicks(contractdetails);
	WebElement contractName = ws
			.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='cls-group-parent']//a")));
	javascriptscrolltop(contractName);
	screenshots(reqid + "Series_OW_ProcessPage_ContractDetails");
	Thread.sleep(1000);
	WebElement closebtn = driver.findElement(By.xpath("//span[contains(text(),'?')]"));
	clicks(closebtn);
	Thread.sleep(1000);
	javascriptscrolltop(pj.getApprovebtn());
	Thread.sleep(500);
	clicks(pj.getApprovebtn());
	Thread.sleep(2000);
	try {
		webdriverwaitalert();
	} catch (Exception e) {
		// TODO: handle exception
	}
	try {
		WebDriverWait wss = new WebDriverWait(driver, 10);
		// WebDriverWait wss = new WebDriverWait(driver, Duration.ofSeconds(10));
		wss.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='No']")));
		WebElement upsalealert = wss
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='No']")));
		Thread.sleep(1000);
		clicks(upsalealert);
	} catch (Exception e) {
		System.out.println("Alert does not displayed");
	}
	try {
		WebElement upsale = driver.findElement(By.xpath("//div[contains(@id,'messagebox')]//span[contains(text(),'No')]"));
		clicks(upsale);
	}
	catch (Exception e) {
		// TODO: handle exception
		System.out.println("Upsale popup is not presented");
	}
	ws.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='OK']")));
}


public static void OverrideSeriesRountTripGroup1(String reqid) throws Throwable {

	implicitwaits();
	AirlineLogin air = new AirlineLogin();
	air.tc1();
	mousecurserWait();
	PojoAirlineUser pj = new PojoAirlineUser();
	PojoReqInfoModifyReq pr = new PojoReqInfoModifyReq();
	clicks(pj.getResetbtn());
	Thread.sleep(5000);
	sendkey(pj.getReqidsearch(), reqid);
	Thread.sleep(1000);
	clicks(pj.getSearchbtn());
	mousecurserWait();
	WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
	clicks(caches);
	Thread.sleep(1000);
	clicks(pj.getProcessbtn());
	// WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(40));
	WebDriverWait ws = new WebDriverWait(driver, 60);
	try {
		WebElement processalert = driver.findElement(By.xpath("//span[contains(text(),'Yes')]"));
		// WebDriverWait ws1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait ws1 = new WebDriverWait(driver, 5);
		ws1.until(ExpectedConditions.elementToBeClickable(processalert));
		Thread.sleep(1000);
		clicks(processalert);
	} catch (Exception e) {
		System.out.println("Alert does not displayed");
	}
	mousecurserWait();
	try {
		WebDriverWait wss = new WebDriverWait(driver, 10);
		// WebDriverWait wss = new WebDriverWait(driver, Duration.ofSeconds(10));
		clicks(pr.getBatchrun());
		mousecurserWait();
		WebElement batchrunalert = driver.findElement(By.xpath("//div//div//em//button//span[text()='OK']"));
		wss.until(ExpectedConditions.elementToBeClickable(batchrunalert));
		Thread.sleep(1000);
		clicks(batchrunalert);
		Thread.sleep(1000);
		WebElement close = driver.findElement(By.xpath("(//div//img[@class='x-tool-close'])[1]"));
		clicks(close);
		Thread.sleep(1000);
		clicks(pj.getProcessbtn());
	} catch (Exception e1) {
		System.out.println("Already batch runned");
	}
	mousecurserWait();
    List<WebElement> Checkbox = driver.findElements(By.xpath("//div[contains(@class,'x-grid-row-checker')]"));
    int Count = Checkbox.size();
    
	if(Count<=1)
	{
		String selectedflight = driver
				.findElement(By.xpath("((//table[@class='x-grid-table x-grid-table-resizer'])[2]//tr[2]//td//div)[3]"))
				.getText().trim();
		List<WebElement> allflightnumbers = driver
				.findElements(By.xpath("(//div[contains(@id,'flightDetails')])[2]//tr//td[2]//div"));
		int index = 0;
		for (int i = 0; i < allflightnumbers.size(); i++) {
			String flightnumber = allflightnumbers.get(i).getText().trim();
			if (flightnumber.equalsIgnoreCase(selectedflight)) {
				index = i + 1;
				break;
			}
		}
		String index1 = String.valueOf(index);
		WebElement flight1 = driver.findElement(By.xpath("(//div//div[@class='x-grid-row-checker'])[" + index1 + "]"));
		Thread.sleep(1000);
		clicks(flight1);
		Thread.sleep(1000);
		WebElement web2 = driver.findElement(By.xpath("(//input[contains(@name,'flightCheckBox')])[1]"));
		clicks(web2);
		
	
	}
	else
	{
		// TODO: handle exception
		WebElement SecondFlightCheckbox = driver.findElement(By.xpath("((//div[contains(@id,'flightGrid')])[1]//span[@class='x-column-header-text'])[last()]"));
		clicks(SecondFlightCheckbox);
	    Thread.sleep(1000);
	    WebElement SelectallflightforSecond = driver.findElement(By.xpath("(//input[@type='checkbox'])[1]"));
	    clicks(SelectallflightforSecond);
	    Thread.sleep(1000);
	    WebElement SelectallflightforSecond1 = driver.findElement(By.xpath("(//input[@type='checkbox'])[2]"));
	    clicks(SelectallflightforSecond1);
	}
	
	
	WebElement Group1 = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[contains(@id,'flightScheduleMatrixPanel')]//span[contains(@id,'selectedFlightMatrixText')])[1]")));
    clicks(Group1);
	mousecurserWait();
	Thread.sleep(1000);
	clear(pj.getAdultbasefare());
	sendkey(pj.getAdultbasefare(), getdataxlsheet(0, 1, 10));
	Thread.sleep(1000);
	clear(pj.getChildBasefare());
	sendkey(pj.getChildBasefare(), getdataxlsheet(0, 1, 11));
	Thread.sleep(1000);
	clear(pj.getInfantBasefare());
	sendkey(pj.getInfantBasefare(), getdataxlsheet(0, 1, 12));
	Thread.sleep(1000);
	WebElement remarks = driver.findElement(By.xpath("//textarea[@name='displacementFareRemarks']"));
	sendkey(remarks, "fare");
	Thread.sleep(1000);
	WebElement submitbtn = driver.findElement(By.xpath("//span[contains(text(),'Submit')]"));
	clicks(submitbtn);
	Thread.sleep(1000);
	mousecurserWait();
	WebElement yesbtn = ws
			.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='Yes']")));
	clicks(yesbtn);
	mousecurserWait();
	WebElement OK = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='OK']")));
	clicks(OK);
	
	mousecurserWait();
	Thread.sleep(1000);
	
	clicks(pr.getSeriesSuperAdminflightselectsector2());
	mousecurserWait();
	
	 List<WebElement> Checkbox2 = driver.findElements(By.xpath("(//div[contains(@id,'flightGrid')])[3]//div[contains(@class,'x-grid-row-checker')]"));
	    int Count2 = Checkbox2.size();
	    System.out.println("Checkbox count is " + Count2);
	    if(Count2<=1)
	    {
		String selectedflightreturn = driver
				.findElement(By.xpath("((//table[@class='x-grid-table x-grid-table-resizer'])[2]//tr[3]//td//div)[3]"))
				.getText().trim();
		List<WebElement> allflightnumbersreturn = driver
				.findElements(By.xpath("(//div[contains(@id,'flightGrid')])[4]//tr//td[2]//div"));
		int index2 = 0;
		for (int i = 0; i < allflightnumbersreturn.size(); i++) {
			String flightnumber = allflightnumbersreturn.get(i).getText().trim();
			if (flightnumber.equalsIgnoreCase(selectedflightreturn)) {
				index2 = i + 1;
				break;
			}
		}
		String index3 = String.valueOf(index2);
		WebElement flight2 = driver.findElement(By.xpath(
				"((//div[contains(@id,'flightGrid')])[4]//tr//td[last()]//div//div[@class='x-grid-row-checker'])["
						+ index3 + "]"));
		Thread.sleep(500);
		clicks(flight2);
		Thread.sleep(1000);
		WebElement web22 = driver.findElement(By.xpath("((//div[contains(@id,'flightScheduleMatrixPanel')])[3]//input[contains(@name,'flightCheckBox')])[1]"));
		clicks(web22);
	    }
	
		else
		{
		WebElement SecondFlightCheckboxRT = driver.findElement(By.xpath("((//div[contains(@id,'flightGrid')])[3]//span[@class='x-column-header-text'])[last()]"));
		clicks(SecondFlightCheckboxRT);
	    Thread.sleep(1000);
	    WebElement SelectallflightforSecond = driver.findElement(By.xpath("((//div[contains(@id,'flightScheduleMatrixPanel')])[3]//input[contains(@id,'flightCheckBox')])[1]"));
	    clicks(SelectallflightforSecond);
	    Thread.sleep(1000);
	    WebElement SelectallflightforSecondRT = driver.findElement(By.xpath("((//div[contains(@id,'flightScheduleMatrixPanel')])[3]//input[contains(@id,'flightCheckBox')])[2]"));
	    clicks(SelectallflightforSecondRT);
	    try
	    {
	    	 WebElement SelectallflightforSecondRT3 = driver.findElement(By.xpath("((//div[contains(@id,'flightScheduleMatrixPanel')])[3]//input[contains(@id,'flightCheckBox')])[3]"));
	 	    clicks(SelectallflightforSecondRT3);
	    }
	    catch (Exception e) {
			// TODO: handle exception
		}
		}
	    mousecurserWait();
		WebElement sectorTop = driver.findElement(By.xpath("(//span[@class='x-tab-inner'])[1]"));
		javascriptscrolltop(sectorTop);
		Thread.sleep(1000);
		screenshots(reqid + "Series_OW_ProcessPage_Fare and Tax");
		javascriptscrolldown(pj.getApprovebtn());
		Thread.sleep(1000);
		screenshots(reqid + "Series_OW_ProcessPage_TotalFare_page");
		Thread.sleep(500);
		WebElement contractdetails = driver.findElement(By.xpath("//div//u[text()='Contract details ']"));
		clicks(contractdetails);
		WebElement contractName = ws
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='cls-group-parent']//a")));
		javascriptscrolltop(contractName);
		screenshots(reqid + "Series_OW_ProcessPage_ContractDetails");
		Thread.sleep(1000);
		WebElement closebtn = driver.findElement(By.xpath("//span[contains(text(),'?')]"));
		clicks(closebtn);
		Thread.sleep(1000);
		javascriptscrolltop(pj.getApprovebtn());
		Thread.sleep(500);
		clicks(pj.getApprovebtn());
		Thread.sleep(2000);
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			// TODO: handle exception
		}
		try {
			WebDriverWait wss = new WebDriverWait(driver, 10);
			// WebDriverWait wss = new WebDriverWait(driver, Duration.ofSeconds(10));
			wss.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='No']")));
			WebElement upsalealert = wss
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='No']")));
			Thread.sleep(1000);
			clicks(upsalealert);
		} catch (Exception e) {
			System.out.println("Alert does not displayed");
		}
		ws.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='OK']")));
	
	
}
public static void OverrideSeriesRountTripGroup2(String reqid) throws Throwable {

	implicitwaits();
	AirlineLogin air = new AirlineLogin();
	air.tc1();
	mousecurserWait();
	PojoAirlineUser pj = new PojoAirlineUser();
	PojoReqInfoModifyReq pr = new PojoReqInfoModifyReq();
	clicks(pj.getResetbtn());
	Thread.sleep(5000);
	sendkey(pj.getReqidsearch(), reqid);
	Thread.sleep(1000);
	clicks(pj.getSearchbtn());
	mousecurserWait();
	WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
	clicks(caches);
	Thread.sleep(1000);
	clicks(pj.getProcessbtn());
	// WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(40));
	WebDriverWait ws = new WebDriverWait(driver, 60);
	try {
		WebElement processalert = driver.findElement(By.xpath("//span[contains(text(),'Yes')]"));
		// WebDriverWait ws1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait ws1 = new WebDriverWait(driver, 5);
		ws1.until(ExpectedConditions.elementToBeClickable(processalert));
		Thread.sleep(1000);
		clicks(processalert);
	} catch (Exception e) {
		System.out.println("Alert does not displayed");
	}
	mousecurserWait();
	try {
		WebDriverWait wss = new WebDriverWait(driver, 10);
		// WebDriverWait wss = new WebDriverWait(driver, Duration.ofSeconds(10));
		clicks(pr.getBatchrun());
		mousecurserWait();
		WebElement batchrunalert = driver.findElement(By.xpath("//div//div//em//button//span[text()='OK']"));
		wss.until(ExpectedConditions.elementToBeClickable(batchrunalert));
		Thread.sleep(1000);
		clicks(batchrunalert);
		Thread.sleep(1000);
		WebElement close = driver.findElement(By.xpath("(//div//img[@class='x-tool-close'])[1]"));
		clicks(close);
		Thread.sleep(1000);
		clicks(pj.getProcessbtn());
	} catch (Exception e1) {
		System.out.println("Already batch runned");
	}
	mousecurserWait();
    List<WebElement> Checkbox = driver.findElements(By.xpath("//div[contains(@class,'x-grid-row-checker')]"));
    int Count = Checkbox.size();
    
	if(Count<=1)
	{
		String selectedflight = driver
				.findElement(By.xpath("((//table[@class='x-grid-table x-grid-table-resizer'])[2]//tr[2]//td//div)[3]"))
				.getText().trim();
		List<WebElement> allflightnumbers = driver
				.findElements(By.xpath("(//div[contains(@id,'flightDetails')])[2]//tr//td[2]//div"));
		int index = 0;
		for (int i = 0; i < allflightnumbers.size(); i++) {
			String flightnumber = allflightnumbers.get(i).getText().trim();
			if (flightnumber.equalsIgnoreCase(selectedflight)) {
				index = i + 1;
				break;
			}
		}
		String index1 = String.valueOf(index);
		WebElement flight1 = driver.findElement(By.xpath("(//div//div[@class='x-grid-row-checker'])[" + index1 + "]"));
		Thread.sleep(1000);
		clicks(flight1);
		Thread.sleep(1000);
		WebElement web2 = driver.findElement(By.xpath("(//input[contains(@name,'flightCheckBox')])[1]"));
		clicks(web2);
		
	
	}
	else
	{
		// TODO: handle exception
		WebElement SecondFlightCheckbox = driver.findElement(By.xpath("((//div[contains(@id,'flightGrid')])[1]//span[@class='x-column-header-text'])[last()]"));
		clicks(SecondFlightCheckbox);
	    Thread.sleep(1000);
	    WebElement SelectallflightforSecond = driver.findElement(By.xpath("(//input[@type='checkbox'])[1]"));
	    clicks(SelectallflightforSecond);
	    Thread.sleep(1000);
	    WebElement SelectallflightforSecond1 = driver.findElement(By.xpath("(//input[@type='checkbox'])[2]"));
	    clicks(SelectallflightforSecond1);
	}
	
	
	WebElement Group1 = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[contains(@id,'flightScheduleMatrixPanel')]//span[contains(@id,'selectedFlightMatrixText')])[2]")));
    clicks(Group1);
	mousecurserWait();
	Thread.sleep(1000);
	clear(pj.getAdultbasefare());
	sendkey(pj.getAdultbasefare(), getdataxlsheet(0, 1, 10));
	Thread.sleep(1000);
	clear(pj.getChildBasefare());
	sendkey(pj.getChildBasefare(), getdataxlsheet(0, 1, 11));
	Thread.sleep(1000);
	clear(pj.getInfantBasefare());
	sendkey(pj.getInfantBasefare(), getdataxlsheet(0, 1, 12));
	Thread.sleep(1000);
	WebElement remarks = driver.findElement(By.xpath("//textarea[@name='displacementFareRemarks']"));
	sendkey(remarks, "fare");
	Thread.sleep(1000);
	WebElement submitbtn = driver.findElement(By.xpath("//span[contains(text(),'Submit')]"));
	clicks(submitbtn);
	Thread.sleep(1000);
	mousecurserWait();
	WebElement yesbtn = ws
			.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='Yes']")));
	clicks(yesbtn);
	mousecurserWait();
	WebElement OK = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='OK']")));
	clicks(OK);
	
	mousecurserWait();
	Thread.sleep(1000);
	
	clicks(pr.getSeriesSuperAdminflightselectsector2());
	mousecurserWait();
	
    List<WebElement> Checkbox2 = driver.findElements(By.xpath("//div[contains(@id,'sectorTabId5209-body')]//div[contains(@class,'x-grid-row-checker')]"));
    int Count2 = Checkbox.size();
    if(Count2<=1)
    {
	String selectedflightreturn = driver
			.findElement(By.xpath("((//table[@class='x-grid-table x-grid-table-resizer'])[2]//tr[3]//td//div)[3]"))
			.getText().trim();
	List<WebElement> allflightnumbersreturn = driver
			.findElements(By.xpath("(//div[contains(@id,'flightGrid')])[4]//tr//td[2]//div"));
	int index2 = 0;
	for (int i = 0; i < allflightnumbersreturn.size(); i++) {
		String flightnumber = allflightnumbersreturn.get(i).getText().trim();
		if (flightnumber.equalsIgnoreCase(selectedflightreturn)) {
			index2 = i + 1;
			break;
		}
	}
	String index3 = String.valueOf(index2);
	WebElement flight2 = driver.findElement(By.xpath(
			"((//div[contains(@id,'flightGrid')])[4]//tr//td[last()]//div//div[@class='x-grid-row-checker'])["
					+ index3 + "]"));
	Thread.sleep(500);
	clicks(flight2);
	Thread.sleep(1000);
	WebElement web22 = driver.findElement(By.xpath("((//div[contains(@id,'flightScheduleMatrixPanel')])[3]//input[contains(@name,'flightCheckBox')])[1]"));
	clicks(web22);
    }
	else
	{
	WebElement SecondFlightCheckboxRT = driver.findElement(By.xpath("((//div[contains(@id,'flightGrid')])[3]//span[@class='x-column-header-text'])[last()]"));
	clicks(SecondFlightCheckboxRT);
    Thread.sleep(1000);
    WebElement SelectallflightforSecond = driver.findElement(By.xpath("((//div[contains(@id,'flightScheduleMatrixPanel')])[3]//input[contains(@id,'flightCheckBox')])[1]"));
    clicks(SelectallflightforSecond);
    Thread.sleep(1000);
    WebElement SelectallflightforSecondRT = driver.findElement(By.xpath("((//div[contains(@id,'flightScheduleMatrixPanel')])[3]//input[contains(@id,'flightCheckBox')])[2]"));
    clicks(SelectallflightforSecondRT);
	}
    mousecurserWait();
	WebElement sectorTop2 = driver.findElement(By.xpath("(//span[@class='x-tab-inner'])[2]"));
	javascriptscrolltop(sectorTop2);
	Thread.sleep(1000);
	screenshots(reqid + "Series_RT_ProcessPage_Fare and Tax");
	Thread.sleep(1000);
	javascriptscrolldown(pj.getApprovebtn());
	Thread.sleep(1000);
	screenshots(reqid + "Series_RT_ProcessPage_TotalFare_page");
	Thread.sleep(500);
	WebElement contractdetails = driver.findElement(By.xpath("//div//u[text()='Contract details ']"));
	clicks(contractdetails);
	WebElement contractName = ws
			.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='cls-group-parent']//a")));
	javascriptscrolltop(contractName);
	screenshots(reqid + "Series_RT_ProcessPage_ContractDetails");
	Thread.sleep(1000);
	WebElement closebtn = driver.findElement(By.xpath("//span[contains(text(),'?')]"));
	clicks(closebtn);
	Thread.sleep(1000);
	clicks(pj.getApprovebtn());
	Thread.sleep(2000);
	try {
		webdriverwaitalert();
	} catch (Exception e) {
		// TODO: handle exception
	}
	try {
		WebDriverWait wss = new WebDriverWait(driver, 10);
		// WebDriverWait wss = new WebDriverWait(driver, Duration.ofSeconds(10));
		wss.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='No']")));
		WebElement upsalealert = wss
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='No']")));
		Thread.sleep(1000);
		clicks(upsalealert);
	} catch (Exception e) {
		System.out.println("Alert does not displayed");
	}
}
}

