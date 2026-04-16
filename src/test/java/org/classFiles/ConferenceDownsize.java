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

public class ConferenceDownsize extends BaseClass {

	public void conferenceDownsizeGroup1(String ref,int sheetnum, int rownum, int cellnum) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getModifyrequest());
		Thread.sleep(1000);
		javascriptclick(pi.getDownsize());
		Thread.sleep(1000);
		sendkey(pi.getUpsizeReqIDtextBox(), ref);
		Thread.sleep(1200);
		javascriptclick(pi.getSearchbtn());
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it']"));
		Thread.sleep(1000);
		javascriptclick(caches);
	    WebDriverWait w = new WebDriverWait(driver, 40);
	//	WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(40));
	    WebElement downsizebtn = w.until(ExpectedConditions.elementToBeClickable(By.xpath("//div//a[@title='Click here to Downsize the request "+ref+"']")));
		Thread.sleep(1000);
		clicks(downsizebtn);
		w.until(ExpectedConditions.elementToBeClickable(pi.getConferenceDownsizeGroup1link()));
		Thread.sleep(1000);
		javascriptclick(pi.getConferenceDownsizeGroup1link());
		WebElement NoofAdults = driver.findElement(By.xpath("(//div//div[@class='x-form-display-field'])[9]"));
		String Noofcurrentadults = NoofAdults.getText();
		int a = Integer.parseInt(Noofcurrentadults);
		int b = 1;
		System.out.println(Noofcurrentadults);
		Thread.sleep(500);
		WebElement NewAdult = driver.findElement(By.xpath("//input[@name='newAdultCount']"));
		Thread.sleep(1000);
		clear(NewAdult);
		Thread.sleep(1000);
		String downsizeAdult = Integer.toString(a-b);
		Thread.sleep(1000);
		sendkey(NewAdult, downsizeAdult);
		Thread.sleep(500);
		sendkey(pi.getDownsizeRemarks(), "Nill");
		Thread.sleep(500);
		clicks(pi.getDownsizeReqBtn());
		try {
		//	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait = new WebDriverWait(driver, 10);
			wait.until(ExpectedConditions.alertIsPresent());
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

	public void conferenceDownsizeGroup2(String ref,int sheetnum, int rownum, int cellnum) throws Throwable {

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
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it']"));
		Thread.sleep(1000);
		javascriptclick(caches);
		WebDriverWait w = new WebDriverWait(driver, 40);
		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebElement downsizebtn = w.until(ExpectedConditions.elementToBeClickable(By.xpath("//div//a[@title='Click here to Downsize the request "+ref+"']")));
		Thread.sleep(1000);
		clicks(downsizebtn);
		w.until(ExpectedConditions.elementToBeClickable(pi.getConferenceDownsizeGroup2link()));
		javascriptclick(pi.getConferenceDownsizeGroup2link());
		WebElement NoofAdults = driver.findElement(By.xpath("(//div//div[@class='x-form-display-field'])[9]"));
		String Noofcurrentadults = NoofAdults.getText();
		int a = Integer.parseInt(Noofcurrentadults);
		int b = 1;
		System.out.println(Noofcurrentadults);
		Thread.sleep(500);
		WebElement NewAdult = driver.findElement(By.xpath("//input[@name='newAdultCount']"));
		Thread.sleep(1000);
		clear(NewAdult);
		Thread.sleep(1000);
		String downsizeAdult = Integer.toString(a-b);
		Thread.sleep(1000);
		sendkey(NewAdult, downsizeAdult);
		Thread.sleep(500);
		sendkey(pi.getDownsizeRemarks(), "Nill");
		Thread.sleep(500);
		clicks(pi.getDownsizeReqBtn());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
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
	
	public void conferenceAssert(String ref) throws Throwable {
		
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
		Thread.sleep(1000);
		javascriptclick(caches);
		WebDriverWait w = new WebDriverWait(driver, 40);
		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(45));
		w.until(ExpectedConditions.elementToBeClickable(pi.getDownsizeReqBtn()));
		javascriptclick(pi.getDownsizeReqBtn());
		Thread.sleep(1000);
		WebElement group1Msg = driver.findElement(By.xpath("((//table[@class='table flight-details-view'])[2]//tr)[2]//td[4]//span//a"));
		String text = group1Msg.getText();
		System.out.println(text);
		Assert.assertTrue(text.contains("downsize request reached"));
		WebElement group2Msg = driver.findElement(By.xpath("((//table[@class='table flight-details-view'])[2]//tr)[7]//td[4]//span//a"));
		String text2 = group2Msg.getText();
		System.out.println(text2);
		Assert.assertTrue(text2.contains("downsize request reached"));
		 try {
				Thread.sleep(1000);
				WebElement okbtn = driver.findElement(By.xpath("//button[@class='btn btnbgthemecolor onClickExtCloseFocus']"));
				okbtn.click();
				Thread.sleep(2000);
				WebElement logout = driver.findElement(By.xpath("//a[@class='logout']"));
				javascriptscrolltop(logout);
				logout.click();
				
			} catch (Exception e) {
		      System.out.println("Technical issue occurs");
			}
		
	}

}
