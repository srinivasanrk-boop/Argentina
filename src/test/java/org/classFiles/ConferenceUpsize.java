package org.classFiles;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoReqInfoModifyReq;
import org.utilities.BaseClass;

public class ConferenceUpsize extends BaseClass {

	
	
	public void upsizeGroup1(String ref, int sheetnum, int rownum, int cellnum) throws Throwable {
		
		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		Thread.sleep(1000);
		javascriptclick(pi.getModifyrequest());
		Thread.sleep(1000);
		javascriptclick(pi.getUpsize());
		Thread.sleep(1000);
		sendkey(pi.getUpsizeReqIDtextBox(), ref);
		Thread.sleep(3000);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it']"));
		javascriptclick(caches);
		WebDriverWait w = new WebDriverWait(driver, 40);
		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebElement upsizebtn = w.until(ExpectedConditions.elementToBeClickable(By.xpath("//div//a[contains(@title,'Upsize the request "+ref+"')]")));
		javascriptclick(upsizebtn);
		w.until(ExpectedConditions.elementToBeClickable(pi.getSeriesupsizegroup1()));
		javascriptclick(pi.getSeriesupsizegroup1());
		w.until(ExpectedConditions.elementToBeClickable(pi.getNoofadditionalAdults()));
		clear(pi.getNoofadditionalAdults());
		Thread.sleep(500);
		sendkey(pi.getNoofadditionalAdults(), "2");
		Thread.sleep(1000);
		javascriptclick(pi.getUpsizeExpectedfare());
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
	
	
        public void upsizeGroup2(String ref, int sheetnum, int rownum, int cellnum) throws Throwable {
		
        	implicitwaits();
    		Login login = new Login();
    		login.tc1();
    		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
    		Thread.sleep(1000);
    		javascriptclick(pi.getModifyrequest());
    		Thread.sleep(1000);
    		javascriptclick(pi.getUpsize());
    		Thread.sleep(1000);
    		sendkey(pi.getUpsizeReqIDtextBox(), ref);
    		Thread.sleep(3000);
    		javascriptclick(pi.getSearchbtn());
    		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it']"));
    		javascriptclick(caches);
    		WebDriverWait w = new WebDriverWait(driver, 40);
    		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(40));
    		WebElement upsizebtn = w.until(ExpectedConditions.elementToBeClickable(By.xpath("//div//a[contains(@title,'Upsize the request "+ref+"')]")));
    		javascriptclick(upsizebtn);
    		w.until(ExpectedConditions.elementToBeClickable(pi.getSeriesupsizegroup2()));
    		javascriptclick(pi.getSeriesupsizegroup2());
    		w.until(ExpectedConditions.elementToBeClickable(pi.getNoofadditionalAdults()));
    		clear(pi.getNoofadditionalAdults());
    		Thread.sleep(500);
    		sendkey(pi.getNoofadditionalAdults(), "2");
    		Thread.sleep(1000);
    		javascriptclick(pi.getUpsizeExpectedfare());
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
