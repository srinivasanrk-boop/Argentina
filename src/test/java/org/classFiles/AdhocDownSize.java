package org.classFiles;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoReqInfoModifyReq;
import org.testng.Assert;
import org.utilities.BaseClass;

public class AdhocDownSize extends BaseClass {

	public void adhocDownsize(String ref,int sheetnum, int rownum, int cellnum) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getModifyrequest());
		Thread.sleep(1000);
		javascriptclick(pi.getDownsize());
		Thread.sleep(1000);
		sendkey(pi.getUpsizeReqIDtextBox(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it']"));
		javascriptclick(caches);
		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebDriverWait w = new WebDriverWait(driver, 40);
		WebElement downsizebtn = w.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div//a[contains(@title,'Downsize the request " + ref + "')]")));
		javascriptclick(downsizebtn);
		Thread.sleep(500);
		mousecurserWait();
		WebElement NoofAdults = w.until(
				ExpectedConditions.elementToBeClickable(By.xpath("(//div//div[@class='x-form-display-field'])[9]")));
		String Noofcurrentadults = NoofAdults.getText();
		int a = Integer.parseInt(Noofcurrentadults);
		int b = 1;
		System.out.println(Noofcurrentadults);
		Thread.sleep(500);
		WebElement NewAdult = driver.findElement(By.xpath("//input[@name='newAdultCount']"));
		Thread.sleep(1000);
		clear(NewAdult);
		Thread.sleep(500);
		String downsizeAdult = Integer.toString(a - b);
		Thread.sleep(1000);
		//sendkey(NewAdult, downsizeAdult);
		sendkey(NewAdult, "3");
		Thread.sleep(500);
		sendkey(pi.getDownsizeRemarks(), "Nill");
		Thread.sleep(500);
		javascriptclick(pi.getDownsizeReqBtn());
		try {
			// WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(30));
			WebDriverWait ws = new WebDriverWait(driver, 5);
			ws.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Throwable e) {
		}
		try {
			WebElement web = w.until(ExpectedConditions.elementToBeClickable(By.xpath("(//p[contains(@id,'setInfoMessage')])[2]")));
			String text = web.getText();
			Thread.sleep(1000);
			excellwrite(sheetnum, rownum, cellnum, "Downsize Sucessfully");
		} catch (Throwable e) {
			excellwrite(sheetnum, rownum, cellnum, "Downsize Failed");
			
		}
		
	}

	public void adhocDownsizeFareAccept(String ref,int sheetnum, int rownum, int cellnum) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		mousecurserWait();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getModifyrequest());
		Thread.sleep(1000);
		javascriptclick(pi.getDownsize());
		Thread.sleep(1000);
		sendkey(pi.getUpsizeReqIDtextBox(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it']"));
		javascriptclick(caches);
		// WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebDriverWait w = new WebDriverWait(driver, 40);
		WebElement downsizebtn = w.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div//a[contains(@title,'Downsize the request " + ref + "')]")));
		javascriptclick(downsizebtn);
		mousecurserWait();
		WebElement NoofAdults = w.until(
				ExpectedConditions.elementToBeClickable(By.xpath("(//div//div[@class='x-form-display-field'])[10]")));
		String Noofcurrentadults = NoofAdults.getText();
		int a = Integer.parseInt(Noofcurrentadults);
		int b = 1;
		System.out.println(Noofcurrentadults);
		Thread.sleep(500);
		WebElement NewAdult = driver.findElement(By.xpath("//input[@name='newAdultCount']"));
		Thread.sleep(1000);
		clear(NewAdult);
		Thread.sleep(500);
		String downsizeAdult = Integer.toString(a - b);
		Thread.sleep(1000);
		sendkey(NewAdult, downsizeAdult);
		Thread.sleep(500);
		sendkey(pi.getDownsizeRemarks(), "Nill");
		Thread.sleep(500);
		javascriptclick(pi.getDownsizeReqBtn());
		try {
			//WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(30));
			WebDriverWait ws = new WebDriverWait(driver, 5);
			ws.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Throwable e) {
		}
		try {
			WebElement web = w.until(ExpectedConditions.elementToBeClickable(By.xpath("(//p[contains(@id,'setInfoMessage')])[2]")));
			String text = web.getText();
			Thread.sleep(1000);
			excellwrite(sheetnum, rownum, cellnum, "Downsize Sucessfully");
		} catch (Throwable e) {
			excellwrite(sheetnum, rownum, cellnum, "Downsize Failed");
			
		}

		
	}

	
	public void adhocDownsizeAssert(String ref) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getModifyrequest());
		javascriptclick(pi.getDownsize());
		sendkey(pi.getUpsizeReqIDtextBox(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='GOT IT']"));
		javascriptclick(caches);
		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(25));
		WebDriverWait w = new WebDriverWait(driver, 25);
		w.until(ExpectedConditions.elementToBeClickable(By.xpath("((//table)[2]//td[5]//a)[1]")));
		WebElement alertmsg = driver.findElement(By.xpath(
				"(//table[@class='slide-parent table view-request-table relative text-center status-AN table-responsive-sm'])[1]//td[5]//a[1]"));
		String text = alertmsg.getText();
		System.out.println(text);
		Assert.assertTrue(text.contains("downsize request reached"));

	}

}
