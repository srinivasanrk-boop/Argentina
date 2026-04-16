package org.mofification;

import java.util.List;

import org.classFiles.AirlineLogin;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoAirlineUser;
import org.pojoClass.PojoReqInfoModifyReq;
import org.utilities.BaseClass;

public class ModifyApprove extends BaseClass {

	public  void SeriesOneWayModifyProcess(String reqid) throws Throwable {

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
			Thread.sleep(2000);
			clicks(pj.getProcessbtn());
		} catch (Exception e1) {
			WebElement Rerun = driver.findElement(By.xpath("//a[contains(text(),' Re-run batch ')]"));
			clicks(Rerun);
		}



		mousecurserWait();


		try
		{


			// TODO: handle exception
			WebElement SecondFlightCheckbox = driver.findElement(By.xpath("((//div[contains(@id,'flightGrid')])[1]//span[@class='x-column-header-text'])[last()]"));
			clicks(SecondFlightCheckbox);
			Thread.sleep(1000);
			WebElement SelectAll = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[contains(@id,'selectedFlightMatrixGrid')])[1]//div[contains(@id,'headercontainer')]//input[contains(@type,'checkbox')]")));
			clicks(SelectAll);
			Thread.sleep(1000);
			WebElement SelectallflightforSecond = driver.findElement(By.xpath("(//input[@type='checkbox'])[2]"));
			clicks(SelectallflightforSecond);
		}
		catch (Exception e) {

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
		mousecurserWait();
		WebElement sectorTop = driver.findElement(By.xpath("(//span[@class='x-tab-inner'])[1]"));
		javascriptscrolltop(sectorTop);
		Thread.sleep(1000);
		screenshots(reqid + "Series_RT_ProcessPage_Fare and Tax");
		Thread.sleep(1000);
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
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 240);
		wait.until(ExpectedConditions.alertIsPresent());
		Alert alert = driver.switchTo().alert();
		alert.accept();

		try {
			WebDriverWait wss = new WebDriverWait(driver, 5);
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
			Thread.sleep(2000);
			clicks(pj.getProcessbtn());
		} catch (Exception e1) {
			WebElement Rerun = driver.findElement(By.xpath("//a[contains(text(),' Re-run batch ')]"));
			clicks(Rerun);
		}
		
		mousecurserWait();
		
		
		
		
		try
		{


			// TODO: handle exception
			WebElement SecondFlightCheckbox = driver.findElement(By.xpath("((//div[contains(@id,'flightGrid')])[1]//span[@class='x-column-header-text'])[last()]"));
			clicks(SecondFlightCheckbox);
			Thread.sleep(1000);
			WebElement SelectAll = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[contains(@id,'selectedFlightMatrixGrid')])[1]//div[contains(@id,'headercontainer')]//input[contains(@type,'checkbox')]")));
			clicks(SelectAll);
			Thread.sleep(1000);
			WebElement SelectallflightforSecond = driver.findElement(By.xpath("(//input[@type='checkbox'])[2]"));
			clicks(SelectallflightforSecond);
		}
		catch (Exception e) {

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
		/*WebElement web22 = driver.findElement(By.xpath("(//input[contains(@name,'flightCheckBox')])[2]"));
		clicks(web22);
		mousecurserWait();*/
		
		try
		{
		WebElement SecondFlightCheckboxRT = driver.findElement(By.xpath("((//div[contains(@id,'flightGrid')])[3]//span[@class='x-column-header-text'])[last()]"));
		clicks(SecondFlightCheckboxRT);
		WebElement SelectAll = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[contains(@id,'selectedFlightMatrixGrid')])[3]//div[contains(@id,'headercontainer')]//input[contains(@type,'checkbox')]")));
		clicks(SelectAll);
	    Thread.sleep(1000);
	    WebElement SelectallflightforSecondRT = driver.findElement(By.xpath("(//input[@type='checkbox'])[9]"));
	    clicks(SelectallflightforSecondRT);
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println("The request doesn't have multiple flights");
		}
		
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
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 240);
		wait.until(ExpectedConditions.alertIsPresent());
		Alert alert = driver.switchTo().alert();
		alert.accept();

		try {
			WebDriverWait wss = new WebDriverWait(driver, 5);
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

}




