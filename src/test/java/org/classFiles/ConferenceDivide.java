package org.classFiles;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoReqInfoModifyReq;
import org.testng.Assert;
import org.utilities.BaseClass;

public class ConferenceDivide extends BaseClass {

	public void conferenceDividegroup1(String ref, int sheetnum, int rownum, int cellnum) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getModifyrequest());
		Thread.sleep(1000);
		javascriptclick(pi.getDivide());
		sendkey(pi.getUpsizeReqIDtextBox(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		Thread.sleep(1000);
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it']"));
		javascriptclick(caches);
		WebDriverWait w = new WebDriverWait(driver, 40);
		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebElement dividebtn = w.until(ExpectedConditions.elementToBeClickable(By.xpath("//div//a[@title='Click here to Divide the request "+ref+"']")));
		Thread.sleep(1000);
		javascriptclick(dividebtn);
		Thread.sleep(1000);
		w.until(ExpectedConditions.elementToBeClickable(pi.getConferenceDivideGroup1link()));
		Thread.sleep(1000);
		javascriptscrolldown(pi.getConferenceDivideGroup1link());
		Thread.sleep(1000);
		clicks(pi.getConferenceDivideGroup1link());
		w.until(ExpectedConditions.elementToBeClickable(pi.getDividenoofpax()));
		Thread.sleep(500);
		clicks(pi.getDividenoofpax());
		Thread.sleep(1000);
		sendkey(pi.getDivideRemarks(), "Nill");
		Thread.sleep(500);
		clicks(pi.getDivideReqbtn());
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No Alert presents");
		}
		Thread.sleep(3000);
		WebElement web = driver.findElement(By.xpath("(//p[@class='alert-msg pull-left'])[1]"));
		w.until(ExpectedConditions.elementToBeClickable(web));
		String text1 = web.getText();
		String text = text1.substring(72, 80);
		System.out.println(text);
		Thread.sleep(1000);
		excellwrite(sheetnum, rownum, cellnum, text);
		Thread.sleep(2000);

	}

	public void conferenceDividegroup2(String ref, int sheetnum, int rownum, int cellnum) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getModifyrequest());
		Thread.sleep(1000);
		javascriptclick(pi.getDivide());
		sendkey(pi.getUpsizeReqIDtextBox(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		Thread.sleep(1000);
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it']"));
		javascriptclick(caches);
		WebDriverWait w = new WebDriverWait(driver, 40);
		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebElement dividebtn = w.until(ExpectedConditions.elementToBeClickable(By.xpath("//div//a[@title='Click here to Divide the request "+ref+"']")));
		Thread.sleep(1000);
		javascriptclick(dividebtn);
		w.until(ExpectedConditions.elementToBeClickable(pi.getConferenceDivideGroup2link()));
		Thread.sleep(2000);
        clicks(pi.getConferenceDivideGroup2link());
		w.until(ExpectedConditions.elementToBeClickable(pi.getDividenoofpax()));
		Thread.sleep(500);
		clicks(pi.getDividenoofpax());
		Thread.sleep(1000);
		sendkey(pi.getDivideRemarks(), "Nill");
		Thread.sleep(500);
		clicks(pi.getDivideReqbtn());
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No Alert presents");
		}
		Thread.sleep(3000);
		WebElement web = driver.findElement(By.xpath("(//p[@class='alert-msg pull-left'])[1]"));
		w.until(ExpectedConditions.elementToBeClickable(web));
		String text1 = web.getText();
		String text = text1.substring(72, 80);
		System.out.println(text);
		Thread.sleep(1000);
		excellwrite(sheetnum, rownum, cellnum, text);
		Thread.sleep(2000);
//		try {
//			Thread.sleep(1000);
//			WebElement okbtn = driver.findElement(By.xpath("//div//button[text()='Ok ']"));
//			okbtn.click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[@class='close']")).click();
//			//Thread.sleep(1000);)
//			WebElement logout = driver.findElement(By.xpath("//a[@class='logout']"));
//			javascriptscrolltop(logout);
//			logout.click();
//			
//		} catch (Exception e) {
//	      System.out.println("Technical issue occurs");
//		}
//

	}

	
public void conferenceDivideAssert(String ref) throws Throwable {
	
	implicitwaits();
	Login login = new Login();
	login.tc1();
	PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
	javascriptclick(pi.getModifyrequest());
	Thread.sleep(1000);
	javascriptclick(pi.getDivide());
	sendkey(pi.getUpsizeReqIDtextBox(), ref);
	Thread.sleep(1000);
	javascriptclick(pi.getSearchbtn());
	Thread.sleep(1000);
	WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it']"));
	javascriptclick(caches);
	WebDriverWait w = new WebDriverWait(driver, 40);
	//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(40));
	Thread.sleep(3000);
	javascriptclick(pi.getDividebtn());
	WebElement grp1assert = driver.findElement(By.xpath("((//table[@class='table flight-details-view'])[2]//tr)[2]//td[4]//span//a[text()=' Max of 2 Divide request reached ']"));
	String text = grp1assert.getText();
	System.out.println(grp1assert.getText());
	Thread.sleep(1000);
	Assert.assertTrue(text.contains("Divide request reached"));
	WebElement grp2assert = driver.findElement(By.xpath("((//table[@class='table flight-details-view'])[2]//tr)[7]//td[4]//span//a[text()=' Max of 2 Divide request reached ']"));
	String text1 = grp2assert.getText();
	System.out.println(grp2assert.getText());
	Thread.sleep(1000);
	Assert.assertTrue(text1.contains("Divide request reached"));
//	try {
//		Thread.sleep(1000);
//		WebElement okbtn = driver.findElement(By.xpath("//div//button[text()='Ok ']"));
//		okbtn.click();
//		Thread.sleep(2000);
//		WebElement logout = driver.findElement(By.xpath("//a[@class='logout']"));
//		javascriptscrolltop(logout);
//		logout.click();
//		
//	} catch (Exception e) {
//      System.out.println("Technical issue occurs");
//	}

	
	}

}
