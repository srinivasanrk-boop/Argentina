package org.classFiles;

import java.time.Duration;
import java.util.List;

import org.classFiles.AirlineLogin;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoAirlineUser;
import org.pojoClass.PojoReqInfoModifyReq;
import org.utilities.BaseClass;

public class ProcessRequest extends BaseClass {

	public static void AdhocOneWay(String reqid) throws Throwable {

		implicitwaits();
		AirlineLogin air = new AirlineLogin();
		air.tc1();
		mousecurserWait();
		WebDriverWait wait = new WebDriverWait(driver, 20);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		clicks(caches);
		Thread.sleep(1000);
		PojoAirlineUser pj = new PojoAirlineUser();
		clicks(pj.getResetbtn());
		Thread.sleep(8000);
		wait.until(ExpectedConditions.elementToBeClickable(pj.getReqidsearch()));
		sendkey(pj.getReqidsearch(), reqid);
		Thread.sleep(2000);
		clicks(pj.getSearchbtn());
		mousecurserWait();
		Thread.sleep(1000);
		System.out.println("[ProcessRequest] Clicking Process button for reqid: " + reqid);
		WebElement requestRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//tr[.//*[normalize-space()='" + reqid + "']]")));
		javascriptscrolltop(requestRow);
		clicks(requestRow);
		WebElement processRowBtn;
		try {
			processRowBtn = requestRow.findElement(By.xpath(".//img[contains(@data-qtip,'Process/View request')]") );
		} catch (Exception ex) {
			processRowBtn = requestRow.findElement(By.xpath(".//td[last()]//img"));
		}
		javascriptscrolltop(processRowBtn);
		movetoelements(processRowBtn);
		clicks(processRowBtn);
		Thread.sleep(1000);
		mousecurserWait();
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//WebDriverWait wait = new WebDriverWait(driver, 20);
		try {
			WebElement processalert = driver.findElement(By.xpath("//em//button//span[text()='Yes']"));
			WebDriverWait wait3 = new WebDriverWait(driver, 5);
			//WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(5));
			wait3.until(ExpectedConditions.elementToBeClickable(processalert));
			Thread.sleep(2000);
			clicks(processalert);
		} catch (Exception e) {
			System.out.println("No alert message displayed");
		}
		wait.until(ExpectedConditions.elementToBeClickable(pj.getApprovebtn()));
		Thread.sleep(2000);
		javascriptscrolltop(pj.getApprovebtn());
		// WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebDriverWait wait1 = new WebDriverWait(driver, 40);
		Thread.sleep(1000);
		mousecurserWait();
		String selectedflight = driver
				.findElement(By.xpath("((//table[@class='x-grid-table x-grid-table-resizer'])[2]//tr[2]//td//div)[4]"))
				.getText().trim();
		List<WebElement> allflightnumbers = driver
				.findElements(By.xpath("(//div[contains(@id,'flightDetails')])[2]//tr//td[2]//div"));
		int index = 0;
		for (int i = 0; i < allflightnumbers.size(); i++) {
			String flightnumber = allflightnumbers.get(i).getText().trim();
			if (flightnumber.equalsIgnoreCase(selectedflight)) {
				index = i + 2;
				System.out.println(index);
				break;
			}
		}
        String index1 = String.valueOf(index);
		//WebElement flight1tax = driver.findElement(By.xpath("((//div[contains(@id,'flightDetails')])[2]//tr[" + index1 + "]//td[14]//a)"));
		//movetoelements(flight1tax);
		Thread.sleep(1000);
		screenshots(reqid + "Adhoc_OW_ProcessPage_Fare and Tax");
		Thread.sleep(1000);
		WebElement flight1select = driver.findElement(By.xpath("((//div[contains(@id,'flightDetails')])[2]//tr[" + index1 + "]//td[last()]//div)[1]//img[1]"));
		clicks(flight1select);
		Thread.sleep(1000);
		//adhoconewayfare(getdataxlsheet(0, 1, 4), 1, 1, 2);
		Thread.sleep(1000);
		javascriptscrolldown(pj.getApprovebtn());
		Thread.sleep(1000);
		screenshots(reqid + "Adhoc_OW_ProcessPage_TotalFare_page");
		Thread.sleep(1000);
		/*WebElement contractdetails = driver.findElement(By.xpath("//div//u[text()='Contract details ']"));
		clicks(contractdetails);
		WebElement contractName = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='cls-group-parent']//a")));
		javascriptscrolltop(contractName);
		screenshots(reqid + "Adhoc_OW_ProcessPage_ContractDetails");
		Thread.sleep(1000);
		WebElement closebtn = driver.findElement(By.xpath("//span[contains(text(),'?')]"));
		clicks(closebtn);
		Thread.sleep(1000);*/
		clicks(pj.getApprovebtn());
		try {
			// WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait4 = new WebDriverWait(driver, 10);
			wait4.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			Thread.sleep(1000);
			alert.accept();

		} catch (Exception e) {
			System.out.println("NO alert message displayed");
		}
		try {
			WebDriverWait wait5 = new WebDriverWait(driver, 5);
			//WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(5));
			WebElement Nobtn = wait5
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='No']")));
			Thread.sleep(1000);
			clicks(Nobtn);

		} catch (Exception e) {
			// TODO: handle exception
		}
		try {
			// WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait6 = new WebDriverWait(driver, 10);
			wait6.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			Thread.sleep(1000);
			alert.accept();

		} catch (Exception e) {
			System.out.println("NO alert message displayed");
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
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='OK']")));
	}

	public static void AdhocOneChildRequest(String reqid) throws Throwable {

		implicitwaits();
		AirlineLogin air = new AirlineLogin();
		air.tc1();
		PojoAirlineUser pj = new PojoAirlineUser();
		clicks(pj.getResetbtn());
		Thread.sleep(3000);
		sendkey(pj.getReqidsearch(), reqid);
		Thread.sleep(2000);
		clicks(pj.getSearchbtn());
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		clicks(caches);
		Thread.sleep(1000);
		clicks(pj.getProcessbtn());
		mousecurserWait();
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 40);
		try {
			WebElement processalert = driver.findElement(By.xpath("//em//button//span[text()='Yes']"));
			WebDriverWait wait2 = new WebDriverWait(driver, 10);
			// WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait2.until(ExpectedConditions.elementToBeClickable(processalert));
			Thread.sleep(2000);
			clicks(processalert);
		} catch (Exception e) {
			System.out.println("No alert message displayed");
		}
		wait.until(ExpectedConditions.elementToBeClickable(pj.getApprovebtn()));
		Thread.sleep(2000);
		javascriptscrolltop(pj.getApprovebtn());
		// WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebDriverWait wait1 = new WebDriverWait(driver, 20);
		Thread.sleep(1000);
		mousecurserWait();
		wait.until(ExpectedConditions.elementToBeClickable(pj.getAdhocaddflight1()));
		Thread.sleep(1000);
		movetoelements(pj.getAdhocaddflight2taxclip());
		Thread.sleep(500);
		screenshots(reqid + "Adhoc_OW_ProcessPage_Fare and Tax");
		Thread.sleep(1000);
		movetoelements(pj.getApprovebtn());
		Thread.sleep(1000);
		clicks(pj.getAdhocaddflight1());
		Thread.sleep(1000);
		javascriptscrolldown(pj.getApprovebtn());
		Thread.sleep(1000);
		screenshots(reqid + "Adhoc_OW_ProcessPage_TotalFare_page");
		Thread.sleep(500);
		WebElement contractdetails = driver.findElement(By.xpath("//div//u[text()='Contract details ']"));
		clicks(contractdetails);
		WebElement contractName = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='cls-group-parent']//a")));
		javascriptscrolltop(contractName);
		screenshots(reqid + "Adhoc_OW_ProcessPage_ContractDetails");
		Thread.sleep(1000);
		WebElement closebtn = driver.findElement(By.xpath("//span[contains(text(),'?')]"));
		clicks(closebtn);
		Thread.sleep(1000);
		clicks(pj.getApprovebtn());
		try {
			// WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait2 = new WebDriverWait(driver, 60);
			wait2.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Exception e) {
			System.out.println("NO alert message displayed");
		}
		try {
			WebElement upsalealert = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='No']")));
			clicks(upsalealert);
		} catch (Exception e) {
			System.out.println("Alert does not displayed");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='OK']")));

	}

	public static void AdhocRoundTrip(String reqid) throws Throwable {

		implicitwaits();
		AirlineLogin air = new AirlineLogin();
		air.tc1();
		mousecurserWait();
		WebDriverWait wait = new WebDriverWait(driver, 60);
		PojoAirlineUser pj = new PojoAirlineUser();
		clicks(pj.getResetbtn());
		Thread.sleep(4000);
		wait.until(ExpectedConditions.elementToBeClickable(pj.getReqidsearch()));
		Thread.sleep(3000);
		sendkey(pj.getReqidsearch(), reqid);
		Thread.sleep(2000);
		clicks(pj.getSearchbtn());
		mousecurserWait();
		Thread.sleep(500);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		clicks(caches);
		Thread.sleep(1000);
		clicks(pj.getProcessbtn());
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//WebDriverWait wait = new WebDriverWait(driver, 20);
		try {
			WebElement processalert = driver.findElement(By.xpath("//em//button//span[text()='Yes']"));
			wait.until(ExpectedConditions.elementToBeClickable(processalert));
			Thread.sleep(2000);
			clicks(processalert);
		} catch (Exception e) {
			System.out.println("No alert message displayed");
		}
		mousecurserWait();
		wait.until(ExpectedConditions.elementToBeClickable(pj.getApprovebtn()));
		Thread.sleep(1000);
		javascriptscrolltop(pj.getApprovebtn());
		Thread.sleep(2000);
		// WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebDriverWait wait1 = new WebDriverWait(driver, 40);
		String selectedflight = driver
				.findElement(By.xpath("((//table[@class='x-grid-table x-grid-table-resizer'])[2]//tr[2]//td//div)[4]"))
				.getText().trim();
		List<WebElement> allflightnumbers = driver
				.findElements(By.xpath("(//div[contains(@id,'flightDetails')])[2]//tr//td[2]//div"));
		int index = 0;
		for (int i = 0; i < allflightnumbers.size(); i++) {
			String flightnumber = allflightnumbers.get(i).getText().trim();
			if (flightnumber.equalsIgnoreCase(selectedflight)) {
				index = i + 2;
				System.out.println(index);
				break;
			}
		}
		String index1 = String.valueOf(index);
		WebElement flight1tax = driver
				.findElement(By.xpath("((//div[contains(@id,'flightDetails')])[2]//tr[" + index1 + "]//td[14]//div)"));
		Thread.sleep(1000);
		movetoelements(flight1tax);
		Thread.sleep(1000);
		screenshots(reqid + "Adhoc_RT_ProcessPage_OnwardFare and Tax");
		Thread.sleep(500);
		WebElement flight1select = driver.findElement(By
				.xpath("((//div[contains(@id,'flightDetails')])[2]//tr[" + index1 + "]//td[last()]//div)[1]//img[1]"));
		clicks(flight1select);
		mousecurserWait();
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
		adhoconewayfare(getdataxlsheet(0, 1, 4), 1, 2, 2);
		Thread.sleep(500);
		javascriptscrolldown(pj.getApprovebtn());
		Thread.sleep(1000);
		screenshots(reqid + "Adhoc_RT_ProcessPage_TotalFare_page");
		Thread.sleep(500);
		WebElement contractdetails = driver.findElement(By.xpath("//div//u[text()='Contract details ']"));
		clicks(contractdetails);
		WebElement contractName = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='cls-group-parent']//a")));
		javascriptscrolltop(contractName);
		screenshots(reqid + "Adhoc_RT_ProcessPage_ContractDetails");
		Thread.sleep(1000);
		WebElement closebtn = driver.findElement(By.xpath("//span[contains(text(),'?')]"));
		clicks(closebtn);
		Thread.sleep(1000);
		clicks(pj.getApprovebtn());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
	
		}
		try {
			webdriverwaitalert();
		} catch (Throwable e) {

		}
		try {
			WebDriverWait wait2 = new WebDriverWait(driver, 10);
		//	 WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement upsalealert = wait2
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='No']")));
			clicks(upsalealert);
		} catch (Exception e) {
			System.out.println("Alert does not displayed");
		}
		//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='OK']")));

	}

	public static void AdhocMulticity(String reqid) throws Throwable {

		implicitwaits();
		AirlineLogin air = new AirlineLogin();
		air.tc1();
		mousecurserWait();
		mousecurserWait();
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		clicks(caches);
		Thread.sleep(1000);
		PojoAirlineUser pj = new PojoAirlineUser();
		clicks(pj.getResetbtn());
		sendkey(pj.getReqidsearch(), reqid);
		Thread.sleep(2000);
		clicks(pj.getSearchbtn());
		Thread.sleep(1000);
		clicks(pj.getProcessbtn());
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 80);
		try {
			WebElement processalert = driver.findElement(By.xpath("//em//button//span[text()='Yes']"));
			wait.until(ExpectedConditions.elementToBeClickable(processalert));
			clicks(processalert);
		} catch (Exception e) {
			System.out.println("No alert message displayed");
		}
		mousecurserWait();
		wait.until(ExpectedConditions.elementToBeClickable(pj.getApprovebtn()));
		Thread.sleep(1000);
		javascriptscrolltop(pj.getApprovebtn());
		// WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(50));
		WebDriverWait wait1 = new WebDriverWait(driver, 80);
		String selectedflight = driver
				.findElement(By.xpath("((//table[@class='x-grid-table x-grid-table-resizer'])[2]//tr[2]//td//div)[4]"))
				.getText().trim();
		List<WebElement> allflightnumbers = driver
				.findElements(By.xpath("(//div[contains(@id,'flightDetails')])[2]//tr//td[2]//div"));
		int index = 0;
		for (int i = 0; i < allflightnumbers.size(); i++) {
			String flightnumber = allflightnumbers.get(i).getText().trim();
			if (flightnumber.equalsIgnoreCase(selectedflight)) {
				index = i + 2;
				System.out.println(index);
				break;
			}
		}
		String index1 = String.valueOf(index);
		WebElement flight1tax = driver.findElement(By.xpath("((//div[contains(@id,'flightDetails')])[2]//tr[" + index1 + "]//td[14]//div)"));
		Thread.sleep(500);
		movetoelements(flight1tax);
		Thread.sleep(500);
		screenshots(reqid + "Adhoc_MC_ProcessPage_OnwardFare and Tax");
		Thread.sleep(500);
		Thread.sleep(500);
		WebElement flight1select = driver.findElement(By
				.xpath("((//div[contains(@id,'flightDetails')])[2]//tr[" + index1 + "]//td[last()]//div)[1]//img[1]"));
		clicks(flight1select);
		mousecurserWait();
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
			if (flightnumber.equalsIgnoreCase(selectedflightReturn)) {
				indexx = i + 2;
				System.out.println(indexx);
				break;
			}
		}
		String index2 = String.valueOf(indexx);
		WebElement flight2tax = driver
				.findElement(By.xpath("((//div[contains(@id,'flightGrid')])[4]//tr[" + index2 + "]//td[14]//div)"));
		Thread.sleep(500);
		movetoelements(flight2tax);
		Thread.sleep(500);
		screenshots(reqid + "Adhoc_MC_ProcessPage_ReturnFare and Tax");
		Thread.sleep(500);
		WebElement flight2select = driver.findElement(
				By.xpath("((//div[contains(@id,'flightGrid')])[4]//tr[" + index2 + "]//td[last()]//div)[1]//img[1]"));
		clicks(flight2select);
		mousecurserWait();
		adhoconewayfare(getdataxlsheet(0, 1, 4), 1, 3, 2);
		Thread.sleep(500);
		javascriptscrolldown(pj.getApprovebtn());
		Thread.sleep(1000);
		screenshots(reqid + "Adhoc_MC_ProcessPage_TotalFare_page");
		Thread.sleep(500);
		WebElement contractdetails = driver.findElement(By.xpath("//div//u[text()='Contract details ']"));
		clicks(contractdetails);
		WebElement contractName = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='cls-group-parent']//a")));
		javascriptscrolltop(contractName);
		screenshots(reqid + "Adhoc_MC_ProcessPage_ContractDetails");
		Thread.sleep(1000);
		WebElement closebtn = driver.findElement(By.xpath("//span[contains(text(),'?')]"));
		clicks(closebtn);
		Thread.sleep(1000);
		clicks(pj.getApprovebtn());
		try {
			webdriverwaitalert();
		} catch (Throwable e) {

		}
		try {
			WebDriverWait wait2 = new WebDriverWait(driver, 10);
			// WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement upsalealert = wait2
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='No']")));
			clicks(upsalealert);
		} catch (Exception e) {
			System.out.println("Alert does not displayed");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='OK']")));

	}

	public static void SeriesOneWay(String reqid) throws Throwable {

		implicitwaits();
		AirlineLogin air = new AirlineLogin();
		air.tc1();
		mousecurserWait();
		WebDriverWait ws = new WebDriverWait(driver, 60);
		PojoAirlineUser pj = new PojoAirlineUser();
		PojoReqInfoModifyReq pr = new PojoReqInfoModifyReq();
		ws.until(ExpectedConditions.elementToBeClickable(pj.getResetbtn()));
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
		//WebDriverWait ws = new WebDriverWait(driver, 60);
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

	public static void SeriesRoundTrip(String reqid) throws Throwable {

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
		WebDriverWait ws = new WebDriverWait(driver, 100);
		try {
			WebElement processalert = driver.findElement(By.xpath("//em//button//span[text()='Yes']"));
			// WebDriverWait ws1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait ws1 = new WebDriverWait(driver, 15);
			ws1.until(ExpectedConditions.elementToBeClickable(processalert));
			Thread.sleep(1000);
			clicks(processalert);
		} catch (Exception e) {
			System.out.println("Alert does not displayed");
		}
		mousecurserWait();
		try {
			// WebDriverWait wss = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wss = new WebDriverWait(driver, 10);
			clicks(pr.getBatchrun());
			mousecurserWait();
			WebElement batchrunalert = driver.findElement(By.xpath("//div//div//em//button//span[text()='OK']"));
			wss.until(ExpectedConditions.elementToBeClickable(batchrunalert));
			Thread.sleep(1000);
			clicks(batchrunalert);
			Thread.sleep(1000);
			WebElement close = driver.findElement(By.xpath("(//div//img[@class='x-tool-close'])[2]"));
			clicks(close);
			Thread.sleep(1000);
			clicks(pj.getProcessbtn());
		} catch (Exception e1) {
			System.out.println("Already batch runned");
		}
		mousecurserWait();
		
		mousecurserWait();
	    List<WebElement> Checkbox = driver.findElements(By.xpath("(//div[contains(@id,'flightGrid')])[1]//div[contains(@class,'x-grid-row-checker')]"));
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
		mousecurserWait();
		WebElement sectorTop = driver.findElement(By.xpath("(//span[@class='x-tab-inner'])[1]"));
		javascriptscrolltop(sectorTop);
		Thread.sleep(1000);
		screenshots(reqid + "Series_RT_ProcessPage_Fare and Tax");
		Thread.sleep(1000);
	    }
	    else
		{
		WebElement SecondFlightCheckbox = driver.findElement(By.xpath("((//div[contains(@id,'flightGrid')])[1]//span[@class='x-column-header-text'])[last()]"));
		clicks(SecondFlightCheckbox);
	    Thread.sleep(1000);
	    WebElement SelectallflightforSecond1 = driver.findElement(By.xpath("(//input[@type='checkbox'])[1]"));
	    clicks(SelectallflightforSecond1);
	    Thread.sleep(1000);
	    WebElement SelectallflightforSecond = driver.findElement(By.xpath("(//input[@type='checkbox'])[2]"));
	    clicks(SelectallflightforSecond);
		}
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


	public static void SeriesMultiCity(String reqid) throws Throwable {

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
		WebDriverWait ws = new WebDriverWait(driver, 100);
		try {
			WebElement processalert = driver.findElement(By.xpath("//em//button//span[text()='Yes']"));
			// WebDriverWait ws1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait ws1 = new WebDriverWait(driver, 15);
			ws1.until(ExpectedConditions.elementToBeClickable(processalert));
			Thread.sleep(1000);
			clicks(processalert);
		} catch (Exception e) {
			System.out.println("Alert does not displayed");
		}
		mousecurserWait();
		try {
			// WebDriverWait wss = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wss = new WebDriverWait(driver, 10);
			clicks(pr.getBatchrun());
			mousecurserWait();
			WebElement batchrunalert = driver.findElement(By.xpath("//div//div//em//button//span[text()='OK']"));
			wss.until(ExpectedConditions.elementToBeClickable(batchrunalert));
			Thread.sleep(1000);
			clicks(batchrunalert);
			Thread.sleep(1000);
			WebElement close = driver.findElement(By.xpath("(//div//img[@class='x-tool-close'])[2]"));
			clicks(close);
			Thread.sleep(1000);
			clicks(pj.getProcessbtn());
		} catch (Exception e1) {
			System.out.println("Already batch runned");
		}
		mousecurserWait();
		
		mousecurserWait();
	    List<WebElement> Checkbox = driver.findElements(By.xpath("(//div[contains(@id,'flightGrid')])[1]//div[contains(@class,'x-grid-row-checker')]"));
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
		mousecurserWait();
		WebElement sectorTop = driver.findElement(By.xpath("(//span[@class='x-tab-inner'])[1]"));
		javascriptscrolltop(sectorTop);
		Thread.sleep(1000);
		screenshots(reqid + "Series_RT_ProcessPage_Fare and Tax");
		Thread.sleep(1000);
	    }
	    else
		{
		WebElement SecondFlightCheckbox = driver.findElement(By.xpath("((//div[contains(@id,'flightGrid')])[1]//span[@class='x-column-header-text'])[last()]"));
		clicks(SecondFlightCheckbox);
	    Thread.sleep(1000);
	    WebElement SelectallflightforSecond1 = driver.findElement(By.xpath("(//input[@type='checkbox'])[1]"));
	    clicks(SelectallflightforSecond1);
	    Thread.sleep(1000);
	    WebElement SelectallflightforSecond = driver.findElement(By.xpath("(//input[@type='checkbox'])[2]"));
	    clicks(SelectallflightforSecond);
		}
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

	public static void ConferenceOneWay(String reqid) throws Throwable {

		implicitwaits();
		AirlineLogin air = new AirlineLogin();
		air.tc1();
		PojoAirlineUser pj = new PojoAirlineUser();
		clicks(pj.getResetbtn());
		sendkey(pj.getReqidsearch(), reqid);
		Thread.sleep(2000);
		clicks(pj.getSearchbtn());
		Thread.sleep(500);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		clicks(caches);
		Thread.sleep(1000);
		clicks(pj.getProcessbtn());
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			WebElement processalert = driver.findElement(By.xpath("//em//button//span[text()='Yes']"));
			wait.until(ExpectedConditions.elementToBeClickable(processalert));
			Thread.sleep(2000);
			clicks(processalert);
		} catch (Exception e) {
			System.out.println("No alert message displayed");
		}
		wait.until(ExpectedConditions.elementToBeClickable(pj.getApprovebtn()));
		Thread.sleep(1000);
		javascriptscrolltop(pj.getApprovebtn());
		mousecurserWait();
		Thread.sleep(2000);
		//WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(50));
		WebDriverWait wait1 = new WebDriverWait(driver, 40);
		wait1.until(ExpectedConditions
				.invisibilityOfElementLocated(By.xpath("//div//span[contains(text(), 'Please Wait')]")));
		Thread.sleep(2000);
		movetoelements(pj.getAdhocaddflight1taxclip());
		Thread.sleep(500);
		screenshots(reqid + "Conference_OW_ProcessPageGroup1_OnwardFare and Tax");
		Thread.sleep(500);
		clicks(pj.getAddflight1());
		Thread.sleep(1000);
		clicks(pj.getAdhocflightsector2());
		Thread.sleep(4000);
		movetoelements(pj.getAdhocaddflight2taxclip());
		Thread.sleep(500);
		screenshots(reqid + "Conference_OW_ProcessPageGroup2_OnwardFare and Tax");
		clicks(pj.getAdhocaddflight2());
		Thread.sleep(1000);
		javascriptscrolldown(pj.getApprovebtn());
		Thread.sleep(1000);
		screenshots(reqid + "Conference_OW_ProcessPage_TotalFare_page");
		Thread.sleep(500);
		WebElement contractdetails = driver.findElement(By.xpath("//div//u[text()='Contract details ']"));
		clicks(contractdetails);
		WebElement contractName = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='cls-group-parent']//a")));
		javascriptscrolltop(contractName);
		Thread.sleep(1000);
		screenshots(reqid + "Conference_OW_ProcessPage_ContractDetails");
		Thread.sleep(1000);
		WebElement closebtn = driver.findElement(By.xpath("//span[contains(text(),'?')]"));
		clicks(closebtn);
		Thread.sleep(1000);
		clicks(pj.getApprovebtn());
		try {
			Thread.sleep(1000);
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("NO alert message displayed");
		}
		try {
			WebElement upsalealert = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='No']")));
			clicks(upsalealert);
		} catch (Exception e) {
			System.out.println("Alert does not displayed");
		}

	}

	public static void ConferenceRoundTrip(String reqid) throws Throwable {

		implicitwaits();
		AirlineLogin air = new AirlineLogin();
		air.tc1();
		PojoAirlineUser pj = new PojoAirlineUser();
		PojoReqInfoModifyReq pr = new PojoReqInfoModifyReq();
		clicks(pj.getResetbtn());
		sendkey(pj.getReqidsearch(), reqid);
		Thread.sleep(1000);
		clicks(pj.getSearchbtn());
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		clicks(caches);
		Thread.sleep(1000);
		clicks(pj.getProcessbtn());
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			WebElement processalert = driver.findElement(By.xpath("//em//button//span[text()='Yes']"));
			wait.until(ExpectedConditions.elementToBeClickable(processalert));
			Thread.sleep(1000);
			clicks(processalert);
		} catch (Exception e) {
			System.out.println("Alert does not displayed");
		}
		wait.until(ExpectedConditions.elementToBeClickable(pj.getApprovebtn()));
		javascriptscrolltop(pj.getApprovebtn());
		//WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebDriverWait wait1 = new WebDriverWait(driver, 60);
		wait1.until(ExpectedConditions
				.invisibilityOfElementLocated(By.xpath("//div//span[text()='Loading data, please wait...']")));
		mousecurserWait();
		Thread.sleep(1000);
		movetoelements(pj.getAdhocaddflight1taxclip());
		Thread.sleep(500);
		screenshots(reqid + "ConferenceRTGroup1_OnwardTax");
		Thread.sleep(500);
		clicks(pj.getAddflight1());
		Thread.sleep(1000);
		clicks(pj.getConferenceroundtripgroup1returnsector());
		Thread.sleep(1000);
		movetoelements(pj.getAdhocaddflight2taxclip());
		Thread.sleep(500);
		screenshots(reqid + "ConferenceRTGroup1_ReturnTax");
		Thread.sleep(500);
		clicks(pj.getAddflightgrp1flight2());
		Thread.sleep(1000);
		clicks(pj.getFlightsector2());
		Thread.sleep(500);
		movetoelements(pj.getAddflight3taxclip());
		Thread.sleep(500);
		screenshots(reqid + "ConferenceRTGroup2_onwardTax");
		Thread.sleep(500);
		clicks(pj.getAddflight21());
		Thread.sleep(1000);
		clicks(pj.getConferenceroundtripgroup2returnsector());
		Thread.sleep(1000);
		movetoelements(pj.getAddflight4taxclip());
		Thread.sleep(500);
		screenshots(reqid + "ConferenceRTGroup2_ReturnTax");
		Thread.sleep(500);
		clicks(pj.getAddflight22());
		Thread.sleep(1000);
		javascriptscrolldown(pj.getApprovebtn());
		Thread.sleep(1000);
		screenshots(reqid + "Conference_RT_ProcessPage_TotalFare_page");
		Thread.sleep(500);
		WebElement contractdetails = driver.findElement(By.xpath("//div//u[text()='Contract details ']"));
		clicks(contractdetails);
		WebElement contractName = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='cls-group-parent']//a")));
		javascriptscrolltop(contractName);
		screenshots(reqid + "Conference_RT_ProcessPage_ContractDetails");
		Thread.sleep(1000);
		WebElement closebtn = driver.findElement(By.xpath("//span[contains(text(),'?')]"));
		clicks(closebtn);
		Thread.sleep(1000);
		clicks(pj.getApprovebtn());
		try {
			Thread.sleep(10000);
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("NO alert message displayed");
		}
		try {
			WebElement upsalealert = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='No']")));
			wait.until(ExpectedConditions.elementToBeClickable(upsalealert));
			clicks(upsalealert);
		} catch (Exception e) {
			System.out.println("Alert does not displayed");
		}
		mousecurserWait();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='OK']")));

	}

	public static void ConferenceMultiCity(String reqid) throws Throwable {

		implicitwaits();
		AirlineLogin air = new AirlineLogin();
		air.tc1();
		mousecurserWait();
		PojoAirlineUser pj = new PojoAirlineUser();
		PojoReqInfoModifyReq pr = new PojoReqInfoModifyReq();
		clicks(pj.getResetbtn());
		Thread.sleep(1000);
		sendkey(pj.getReqidsearch(), reqid);
		Thread.sleep(1000);
		clicks(pj.getSearchbtn());
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		clicks(caches);
		Thread.sleep(1000);
		clicks(pj.getProcessbtn());
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			WebElement processalert = driver.findElement(By.xpath("//em//button//span[text()='Yes']"));
			wait.until(ExpectedConditions.elementToBeClickable(processalert));
			Thread.sleep(1000);
			clicks(processalert);
		} catch (Exception e) {
			System.out.println("Alert does not displayed");
		}
		wait.until(ExpectedConditions.elementToBeClickable(pj.getApprovebtn()));
		javascriptscrolltop(pj.getApprovebtn());
		//WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebDriverWait wait1 = new WebDriverWait(driver, 40);
		wait1.until(ExpectedConditions
				.invisibilityOfElementLocated(By.xpath("//div//span[text()='Loading data, please wait...']")));
		mousecurserWait();
		Thread.sleep(1000);
		movetoelements(pj.getAdhocaddflight1taxclip());
		Thread.sleep(500);
		screenshots(reqid + "ConferenceMCGroup1_Trip1Tax");
		Thread.sleep(500);
		clicks(pj.getAddflight1());
		Thread.sleep(1000);
		clicks(pj.getConferenceroundtripgroup1returnsector());
		Thread.sleep(1000);
		movetoelements(pj.getAdhocaddflight2taxclip());
		Thread.sleep(500);
		screenshots(reqid + "ConferenceMCGroup1_Trip2Tax");
		Thread.sleep(500);
		clicks(pj.getAddflightgrp1flight2());
		Thread.sleep(1000);
		clicks(pj.getFlightsector2());
		Thread.sleep(500);
		movetoelements(pj.getAddflight3taxclip());
		Thread.sleep(500);
		screenshots(reqid + "ConferenceMCGroup2_Trip1Tax");
		Thread.sleep(500);
		clicks(pj.getAddflight21());
		Thread.sleep(1000);
		clicks(pj.getConferenceroundtripgroup2returnsector());
		Thread.sleep(1000);
		movetoelements(pj.getAddflight4taxclip());
		Thread.sleep(500);
		screenshots(reqid + "ConferenceMCGroup2_Trip2Tax");
		Thread.sleep(500);
		clicks(pj.getAddflight22());
		Thread.sleep(1000);
		javascriptscrolldown(pj.getApprovebtn());
		Thread.sleep(1000);
		screenshots(reqid + "Conference_MC_ProcessPage_TotalFare_page");
		Thread.sleep(500);
		WebElement contractdetails = driver.findElement(By.xpath("//div//u[text()='Contract details ']"));
		clicks(contractdetails);
		WebElement contractName = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='cls-group-parent']//a")));
		javascriptscrolltop(contractName);
		screenshots(reqid + "Conference_MC_ProcessPage_ContractDetails");
		Thread.sleep(1000);
		WebElement closebtn = driver.findElement(By.xpath("//span[contains(text(),'?')]"));
		clicks(closebtn);
		Thread.sleep(1000);
		clicks(pj.getApprovebtn());
		webdriverwaitalert();
		try {
			WebElement upsalealert = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='No']")));
			wait.until(ExpectedConditions.elementToBeClickable(upsalealert));
			clicks(upsalealert);
		} catch (Exception e) {
			System.out.println("Alert does not displayed");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='OK']")));

	}

	public static void AdhocOneWaySendForReview(String reqid) throws Throwable {

		implicitwaits();
		AirlineLogin air = new AirlineLogin();
		air.tc1();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		clicks(caches);
		Thread.sleep(1000);
		PojoAirlineUser pj = new PojoAirlineUser();
		clicks(pj.getResetbtn());
		Thread.sleep(1000);
		sendkey(pj.getReqidsearch(), reqid);
		Thread.sleep(2000);
		clicks(pj.getSearchbtn());
		mousecurserWait();
		Thread.sleep(1000);
		clicks(pj.getProcessbtn());
		mousecurserWait();
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 20);
		try {
			WebElement processalert = driver.findElement(By.xpath("//em//button//span[text()='Yes']"));
			WebDriverWait wait2 = new WebDriverWait(driver, 10);
			wait2.until(ExpectedConditions.elementToBeClickable(processalert));
			Thread.sleep(2000);
			clicks(processalert);
		} catch (Exception e) {
			System.out.println("No alert message displayed");
		}
		wait.until(ExpectedConditions.elementToBeClickable(pj.getApprovebtn()));
		Thread.sleep(2000);
		javascriptscrolltop(pj.getApprovebtn());
		// WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebDriverWait wait1 = new WebDriverWait(driver, 40);
		Thread.sleep(1000);
		mousecurserWait();
		String selectedflight = driver
				.findElement(By.xpath("((//table[@class='x-grid-table x-grid-table-resizer'])[2]//tr[2]//td//div)[4]"))
				.getText().trim();
		List<WebElement> allflightnumbers = driver
				.findElements(By.xpath("(//div[contains(@id,'flightDetails')])[2]//tr//td[2]//div"));
		int index = 0;
		for (int i = 0; i < allflightnumbers.size(); i++) {
			String flightnumber = allflightnumbers.get(i).getText().trim();
			if (flightnumber.equalsIgnoreCase(selectedflight)) {
				index = i + 2;
				System.out.println(index);
				break;
			}
		}
		String index1 = String.valueOf(index);
		WebElement flight1tax = driver
				.findElement(By.xpath("((//div[contains(@id,'flightDetails')])[2]//tr[" + index1 + "]//td[16]//a)"));
		movetoelements(flight1tax);
		Thread.sleep(1000);
		screenshots(reqid + "Adhoc_OW_ProcessPage_Fare and Tax");
		Thread.sleep(1000);
		WebElement flight1select = driver.findElement(By
				.xpath("((//div[contains(@id,'flightDetails')])[2]//tr[" + index1 + "]//td[last()]//div)[1]//img[1]"));
		clicks(flight1select);
		Thread.sleep(1000);
		adhoconewayfare(getdataxlsheet(0, 1, 4), 1, 1, 2);
		Thread.sleep(1000);
		javascriptscrolldown(pj.getApprovebtn());
		Thread.sleep(1000);
		screenshots(reqid + "Adhoc_OW_ProcessPage_TotalFare_page");
		Thread.sleep(500);
		WebElement contractdetails = driver.findElement(By.xpath("//div//u[text()='Contract details ']"));
		clicks(contractdetails);
		WebElement contractName = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='cls-group-parent']//a")));
		javascriptscrolltop(contractName);
		screenshots(reqid + "Adhoc_OW_ProcessPage_ContractDetails");
		Thread.sleep(1000);
		WebElement closebtn = driver.findElement(By.xpath("//span[contains(text(),'?')]"));
		clicks(closebtn);
		Thread.sleep(1000);
		//clicks(pj.getSendForReview());
		Thread.sleep(1000);
		webdriverwaitalert();
	}

	public static void SeriesRoundTripSendForReview(String reqid) throws Throwable {

		implicitwaits();
		AirlineLogin air = new AirlineLogin();
		air.tc1();
		PojoAirlineUser pj = new PojoAirlineUser();
		PojoReqInfoModifyReq pr = new PojoReqInfoModifyReq();
		clicks(pj.getResetbtn());
		sendkey(pj.getReqidsearch(), reqid);
		Thread.sleep(1000);
		clicks(pj.getSearchbtn());
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		clicks(caches);
		Thread.sleep(1000);
		clicks(pj.getProcessbtn());
		// WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebDriverWait ws = new WebDriverWait(driver, 100);
		try {
			WebElement processalert = driver.findElement(By.xpath("//em//button//span[text()='Yes']"));
			// WebDriverWait ws1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait ws1 = new WebDriverWait(driver, 15);
			ws1.until(ExpectedConditions.elementToBeClickable(processalert));
			Thread.sleep(1000);
			clicks(processalert);
		} catch (Exception e) {
			System.out.println("Alert does not displayed");
		}
		mousecurserWait();
		try {
			clicks(pr.getBatchrun());
			mousecurserWait();
			WebElement batchrunalert = driver.findElement(By.xpath("//div//div//em//button//span[text()='OK']"));
			ws.until(ExpectedConditions.elementToBeClickable(batchrunalert));
			Thread.sleep(1000);
			clicks(batchrunalert);
			Thread.sleep(1000);
			WebElement close = driver.findElement(By.xpath("(//div//img[@class='x-tool-close'])[2]"));
			clicks(close);
			Thread.sleep(1000);
			clicks(pj.getProcessbtn());
		} catch (Exception e1) {
			System.out.println("Already batch runned");
		}
		mousecurserWait();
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
		mousecurserWait();
		WebElement sectorTop = driver.findElement(By.xpath("(//span[@class='x-tab-inner'])[1]"));
		javascriptscrolltop(sectorTop);
		Thread.sleep(1000);
		screenshots(reqid + "Series_RT_ProcessPage_Fare and Tax");
		Thread.sleep(1000);
		clicks(pr.getSeriesSuperAdminflightselectsector2());
		mousecurserWait();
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
		WebElement web22 = driver.findElement(By.xpath("(//input[contains(@name,'flightCheckBox')])[2]"));
		clicks(web22);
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
		//clicks(pj.getSendForReview());
		Thread.sleep(2000);
		try {
			// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait = new WebDriverWait(driver, 20);
			wait.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	public static void ConferenceOneWaySendForReview(String reqid) throws Throwable {

		implicitwaits();
		AirlineLogin air = new AirlineLogin();
		air.tc1();
		PojoAirlineUser pj = new PojoAirlineUser();
		clicks(pj.getResetbtn());
		sendkey(pj.getReqidsearch(), reqid);
		Thread.sleep(2000);
		clicks(pj.getSearchbtn());
		Thread.sleep(500);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		clicks(caches);
		Thread.sleep(1000);
		clicks(pj.getProcessbtn());
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			WebElement processalert = driver.findElement(By.xpath("//em//button//span[text()='Yes']"));
			wait.until(ExpectedConditions.elementToBeClickable(processalert));
			Thread.sleep(2000);
			clicks(processalert);
		} catch (Exception e) {
			System.out.println("No alert message displayed");
		}
		wait.until(ExpectedConditions.elementToBeClickable(pj.getApprovebtn()));
		Thread.sleep(1000);
		javascriptscrolltop(pj.getApprovebtn());
		Thread.sleep(2000);
		// WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(50));
		WebDriverWait wait1 = new WebDriverWait(driver, 40);
		wait1.until(ExpectedConditions
				.invisibilityOfElementLocated(By.xpath("//div//span[contains(text(), 'Please Wait')]")));
		Thread.sleep(2000);
		movetoelements(pj.getAdhocaddflight1taxclip());
		Thread.sleep(500);
		screenshots(reqid + "Conference_OW_ProcessPageGroup1_OnwardFare and Tax");
		Thread.sleep(500);
		clicks(pj.getAddflight1());
		Thread.sleep(1000);
		clicks(pj.getAdhocflightsector2());
		mousecurserWait();
		Thread.sleep(2000);
		movetoelements(pj.getAdhocaddflight2taxclip());
		Thread.sleep(500);
		screenshots(reqid + "Conference_OW_ProcessPageGroup2_OnwardFare and Tax");
		clicks(pj.getAdhocaddflight2());
		Thread.sleep(1000);
		javascriptscrolldown(pj.getApprovebtn());
		Thread.sleep(1000);
		screenshots(reqid + "Conference_OW_ProcessPage_TotalFare_page");
		Thread.sleep(500);
		WebElement contractdetails = driver.findElement(By.xpath("//div//u[text()='Contract details ']"));
		clicks(contractdetails);
		WebElement contractName = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='cls-group-parent']//a")));
		javascriptscrolltop(contractName);
		screenshots(reqid + "Conference_OW_ProcessPage_ContractDetails");
		Thread.sleep(1000);
		WebElement closebtn = driver.findElement(By.xpath("//span[contains(text(),'?')]"));
		clicks(closebtn);
		Thread.sleep(1000);
		//clicks(pj.getSendForReview());
		try {
			Thread.sleep(1000);
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("NO alert message displayed");
		}
	}

	public static void adhocOneWayFareOverride(String reqid) throws Throwable {

		implicitwaits();
		AirlineLogin air = new AirlineLogin();
		air.tc1();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		clicks(caches);
		Thread.sleep(1000);
		PojoAirlineUser pj = new PojoAirlineUser();
		clicks(pj.getResetbtn());
		Thread.sleep(1000);
		sendkey(pj.getReqidsearch(), reqid);
		Thread.sleep(2000);
		clicks(pj.getSearchbtn());
		mousecurserWait();
		Thread.sleep(1000);
		clicks(pj.getProcessbtn());
		mousecurserWait();
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 20);
		try {
			WebElement processalert = driver.findElement(By.xpath("//em//button//span[text()='Yes']"));
			WebDriverWait wait2 = new WebDriverWait(driver, 10);
			wait2.until(ExpectedConditions.elementToBeClickable(processalert));
			Thread.sleep(2000);
			clicks(processalert);
		} catch (Exception e) {
			System.out.println("No alert message displayed");
		}
		wait.until(ExpectedConditions.elementToBeClickable(pj.getApprovebtn()));
		Thread.sleep(2000);
		javascriptscrolltop(pj.getApprovebtn());
		// WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebDriverWait wait1 = new WebDriverWait(driver, 40);
		Thread.sleep(1000);
		mousecurserWait();
		String selectedflight = driver
				.findElement(By.xpath("((//table[@class='x-grid-table x-grid-table-resizer'])[2]//tr[2]//td//div)[4]"))
				.getText().trim();
		List<WebElement> allflightnumbers = driver
				.findElements(By.xpath("(//div[contains(@id,'flightDetails')])[2]//tr//td[2]//div"));
		int index = 0;
		for (int i = 0; i < allflightnumbers.size(); i++) {
			String flightnumber = allflightnumbers.get(i).getText().trim();
			if (flightnumber.equalsIgnoreCase(selectedflight)) {
				index = i + 2;
				System.out.println(index);
				break;
			}
		}
		String index1 = String.valueOf(index);
		WebElement flight1tax = driver
				.findElement(By.xpath("((//div[contains(@id,'flightDetails')])[2]//tr[" + index1 + "]//td[16]//a)"));
		movetoelements(flight1tax);
		Thread.sleep(1000);
		screenshots(reqid + "Adhoc_OW_ProcessPage_Fare and Tax");
		Thread.sleep(1000);
		WebElement flight1select = driver.findElement(By
				.xpath("((//div[contains(@id,'flightDetails')])[2]//tr[" + index1 + "]//td[last()]//div)[1]//img[1]"));
		clicks(flight1select);
		Thread.sleep(1000);
		WebElement quickedit = driver.findElement(By.xpath("//div//button//span[text()='Quick edit']"));
		clicks(quickedit);
		mousecurserWait();
		Thread.sleep(3000);
		WebElement fare = wait1.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@id,'totalBaseFare-body')]//input")));
		sendkey(fare, "600");
		Thread.sleep(1000);
		WebElement apply = driver.findElement(By.xpath("(//div//button//span[text()='Apply'])"));
		clicks(apply);
		Thread.sleep(1000);
		WebElement submit = driver.findElement(By.xpath("(//div//button//span[text()='Submit'])"));
		clicks(submit);
		mousecurserWait();
		Thread.sleep(1000);
		clicks(pj.getApprovebtn());
		webdriverwaitalert();
		try {
			WebDriverWait wait2 = new WebDriverWait(driver, 5);
			WebElement Nobtn = wait2
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='No']")));
			Thread.sleep(1000);
			clicks(Nobtn);

		} catch (Exception e) {
			// TODO: handle exception
		}
		try {
			// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait2 = new WebDriverWait(driver, 10);
			wait2.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			Thread.sleep(1000);
			alert.accept();

		} catch (Exception e) {
			System.out.println("NO alert message displayed");
		}
		try {
			WebDriverWait wait2 = new WebDriverWait(driver, 10);
			WebElement upsalealert = wait2
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='No']")));
			clicks(upsalealert);
		} catch (Exception e) {
			System.out.println("Alert does not displayed");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='OK']")));
	}

	public static void SeriesOneWayFareOverride(String reqid) throws Throwable {

		implicitwaits();
		AirlineLogin air = new AirlineLogin();
		air.tc1();
		PojoAirlineUser pj = new PojoAirlineUser();
		PojoReqInfoModifyReq pr = new PojoReqInfoModifyReq();
		clicks(pj.getResetbtn());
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
			WebElement processalert = driver.findElement(By.xpath("//em//button//span[text()='Yes']"));
			// WebDriverWait ws1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait ws1 = new WebDriverWait(driver, 5);
			ws1.until(ExpectedConditions.elementToBeClickable(processalert));
			Thread.sleep(1000);
			clicks(processalert);
		} catch (Exception e) {
			System.out.println("Alert does not displayed");
		}
		try {
			clicks(pr.getBatchrun());
			mousecurserWait();
			WebElement batchrunalert = driver.findElement(By.xpath("//div//div//em//button//span[text()='OK']"));
			ws.until(ExpectedConditions.elementToBeClickable(batchrunalert));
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
		mousecurserWait();
		WebElement quickedit = driver.findElement(By.xpath("//div//button//span[text()='Quick edit']"));
		clicks(quickedit);
		mousecurserWait();
		Thread.sleep(3000);
		WebElement fare = ws.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@id,'totalBaseFare-body')]//input")));
		sendkey(fare, "600");
		Thread.sleep(1000);
		WebElement apply = driver.findElement(By.xpath("(//div//button//span[text()='Apply'])"));
		clicks(apply);
		Thread.sleep(1000);
		WebElement submit = driver.findElement(By.xpath("(//div//button//span[text()='Submit'])"));
		clicks(submit);
		mousecurserWait();
		Thread.sleep(1000);
		javascriptscrolltop(pj.getApprovebtn());
		Thread.sleep(500);
		clicks(pj.getApprovebtn());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			// TODO: handle exception
		}
		try {
			WebDriverWait wss = new WebDriverWait(driver, 10);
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

	public static void ConferenceOneWayFareOverride(String reqid) throws Throwable {

		implicitwaits();
		AirlineLogin air = new AirlineLogin();
		air.tc1();
		PojoAirlineUser pj = new PojoAirlineUser();
		clicks(pj.getResetbtn());
		sendkey(pj.getReqidsearch(), reqid);
		Thread.sleep(2000);
		clicks(pj.getSearchbtn());
		Thread.sleep(500);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		clicks(caches);
		Thread.sleep(1000);
		clicks(pj.getProcessbtn());
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			WebElement processalert = driver.findElement(By.xpath("//em//button//span[text()='Yes']"));
			wait.until(ExpectedConditions.elementToBeClickable(processalert));
			Thread.sleep(2000);
			clicks(processalert);
		} catch (Exception e) {
			System.out.println("No alert message displayed");
		}
		wait.until(ExpectedConditions.elementToBeClickable(pj.getApprovebtn()));
		Thread.sleep(1000);
		javascriptscrolltop(pj.getApprovebtn());
		Thread.sleep(2000);
		// WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(50));
		WebDriverWait wait1 = new WebDriverWait(driver, 40);
		wait1.until(ExpectedConditions
				.invisibilityOfElementLocated(By.xpath("//div//span[contains(text(), 'Please Wait')]")));
		Thread.sleep(2000);
		movetoelements(pj.getAdhocaddflight1taxclip());
		Thread.sleep(500);
		screenshots(reqid + "Conference_OW_ProcessPageGroup1_OnwardFare and Tax");
		Thread.sleep(500);
		clicks(pj.getAddflight1());
		Thread.sleep(1000);
		clicks(pj.getAdhocflightsector2());
		Thread.sleep(4000);
		movetoelements(pj.getAdhocaddflight2taxclip());
		Thread.sleep(500);
		screenshots(reqid + "Conference_OW_ProcessPageGroup2_OnwardFare and Tax");
		clicks(pj.getAdhocaddflight2());
		Thread.sleep(1000);
		WebElement quickedit = driver.findElement(By.xpath("//div//button//span[text()='Quick edit']"));
		clicks(quickedit);
		mousecurserWait();
		Thread.sleep(3000);
		WebElement fare = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@id,'totalBaseFare-body')]//input")));
		sendkey(fare, "600");
		Thread.sleep(1000);
		WebElement apply = driver.findElement(By.xpath("(//div//button//span[text()='Apply'])"));
		clicks(apply);
		Thread.sleep(1000);
		WebElement submit = driver.findElement(By.xpath("(//div//button//span[text()='Submit'])"));
		clicks(submit);
		mousecurserWait();
		Thread.sleep(1000);
		clicks(pj.getApprovebtn());
		try {
			Thread.sleep(1000);
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("NO alert message displayed");
		}
		try {
			WebElement upsalealert = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//em//button//span[text()='No']")));
			clicks(upsalealert);
		} catch (Exception e) {
			System.out.println("Alert does not displayed");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='OK']")));

	}

}

