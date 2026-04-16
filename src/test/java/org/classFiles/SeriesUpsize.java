package org.classFiles;

import java.awt.AWTException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoReqInfoModifyReq;
import org.utilities.BaseClass;

public class SeriesUpsize extends BaseClass {

	public void upsizeGroup1(String ref, int sheetnum, int rownum, int cellnum) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getModifyrequest());
		Thread.sleep(1000);
		javascriptclick(pi.getUpsize());
		Thread.sleep(1000);
		sendkey(pi.getUpsizeReqIDtextBox(), ref);
		Thread.sleep(3000);
		javascriptclick(pi.getSearchbtn());
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(35));
		WebDriverWait w = new WebDriverWait(driver, 40);
		WebElement upsizebtn = w.until(ExpectedConditions.elementToBeClickable(By.xpath("//div//a[@title='Click here to Upsize the request "+ref+"']")));
		Thread.sleep(1000);
		javascriptclick(upsizebtn);
		w.until(ExpectedConditions.elementToBeClickable(pi.getSeriesupsizegroup1()));
		Thread.sleep(1000);
		javascriptclick(pi.getSeriesupsizegroup1());
	//	WebElement flightpreference = driver.findElement(By.xpath("(//div[contains(@id,'flightNumber')])[3]"));
		//w.until(ExpectedConditions.elementToBeClickable(flightpreference));
		//Thread.sleep(2000);
		//clicks(flightpreference);
	/*	Thread.sleep(1000);
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);*/
		WebElement expectedfare = driver.findElement(By.xpath("//input[@name='expectedFare']"));
		sendkey(expectedfare, "800");
		Thread.sleep(1000);
		WebElement Noofadults = driver.findElement(By.xpath("//input[@name='noOfAdult']"));
		w.until(ExpectedConditions.elementToBeClickable(Noofadults));
		clear(Noofadults);
		Thread.sleep(1000);
		sendkey(Noofadults, "2");
		Thread.sleep(500);
		sendkey(pi.getUpsizeRemarks(), "Nill");
		Thread.sleep(1000);
		clicks(pi.getUpsizeRaiseRequest());
		WebElement web = driver.findElement(By.xpath("//p[@id='setInfoMessage']"));
		w.until(ExpectedConditions.elementToBeClickable(web));
		String text1 = web.getText().trim();
		String[] split = text1.split(" ");
		for (int i = 0; i < split.length; i++) {
			String text = split[i];
			Thread.sleep(300);
			if (text.contains("GRP")) {
				System.out.println(text);
				Thread.sleep(1000);
				excellwrite(sheetnum, rownum, cellnum, text);
				break;
			}	
		
		}
		

	}

	public void upsizeGroup2(String ref, int sheetnum, int rownum, int cellnum) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getModifyrequest());
		Thread.sleep(1000);
		javascriptclick(pi.getUpsize());
		Thread.sleep(1000);
		sendkey(pi.getUpsizeReqIDtextBox(), ref);
		Thread.sleep(3000);
		javascriptclick(pi.getSearchbtn());
		driver.findElement(By.xpath("//div//button[text()='Got it']")).click();
		WebDriverWait w = new WebDriverWait(driver, 40);
		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(40));
		w.until(ExpectedConditions.elementToBeClickable(pi.getUpsizebtn()));
		Thread.sleep(1000);
		clicks(pi.getUpsizebtn());
		w.until(ExpectedConditions.elementToBeClickable(pi.getSeriesdividegroup2()));
		javascriptclick(pi.getSeriesdividegroup2());
		WebElement flightprefrence = driver.findElement(By.xpath(
				"//div//div//div[@class='x-trigger-index-0 x-form-trigger x-form-arrow-trigger x-form-trigger-last x-unselectable']"));
		w.until(ExpectedConditions.elementToBeClickable(flightprefrence));
		clicks(flightprefrence);
		Thread.sleep(500);
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
		javascriptclick(pi.getUpsizeExpectedfare());
		backspace();
		sendkey(pi.getUpsizeExpectedfare(), "800");
		sendkey(pi.getUpsizeRemarks(), "Nill");
		Thread.sleep(1000);
		clicks(pi.getUpsizeRaiseRequest());
		WebElement web = driver.findElement(By.xpath("//p[@id='setInfoMessage']"));
		w.until(ExpectedConditions.elementToBeClickable(web));
		String text1 = web.getText();
		String text = text1.substring(62, 70);
		System.out.println(text);
		Thread.sleep(1000);
		excellwrite(sheetnum, rownum, cellnum, text);

	}

	public void upsizeGroup3(String ref, int sheetnum, int rownum, int cellnum) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getModifyrequest());
		Thread.sleep(1000);
		javascriptclick(pi.getUpsize());
		Thread.sleep(1000);
		sendkey(pi.getUpsizeReqIDtextBox(), ref);
		Thread.sleep(3000);
		javascriptclick(pi.getSearchbtn());
		driver.findElement(By.xpath("//div//button[text()='Got it']")).click();
		WebDriverWait w = new WebDriverWait(driver, 40);
		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(40));
		w.until(ExpectedConditions.elementToBeClickable(pi.getUpsizebtn()));
		Thread.sleep(1000);
		clicks(pi.getUpsizebtn());
		Thread.sleep(5000);
		javascriptscrolldown(pi.getSeriesdividegroup3());
		w.until(ExpectedConditions.elementToBeClickable(pi.getSeriesdividegroup3()));
		javascriptclick(pi.getSeriesdividegroup3());
		WebElement flightprefrence = driver
				.findElement(By.xpath("//input[@class='x-form-field x-form-text x-form-invalid-field x-form-focus']"));
		w.until(ExpectedConditions.elementToBeClickable(flightprefrence));
		clicks(flightprefrence);
		Thread.sleep(500);
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
		javascriptclick(pi.getUpsizeExpectedfare());
		backspace();
		sendkey(pi.getUpsizeExpectedfare(), "800");
		sendkey(pi.getUpsizeRemarks(), "Nill");
		Thread.sleep(1000);
		clicks(pi.getUpsizeRaiseRequest());
		WebElement web = driver.findElement(By.xpath("//p[@id='setInfoMessage']"));
		w.until(ExpectedConditions.elementToBeClickable(web));
		String text1 = web.getText();
		String text = text1.substring(62, 70);
		System.out.println(text);
		Thread.sleep(1000);
		excellwrite(sheetnum, rownum, cellnum, text);

	}

}
