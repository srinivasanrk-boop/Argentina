package org.classFiles;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoReqInfoModifyReq;
import org.testng.Assert;
import org.utilities.BaseClass;

public class AdhocUpsize extends BaseClass {

	public void adhocUpsize(String ref, int sheetnum, int rownum, int cellnum) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getModifyrequest());
		Thread.sleep(1000);
		javascriptclick(pi.getUpsize());
		Thread.sleep(1000);
		sendkey(pi.getUpsizeReqIDtextBox(), ref);
		Thread.sleep(2000);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(20));
	    WebDriverWait w = new WebDriverWait(driver, 20);
		Thread.sleep(2000);
		WebElement upsizebtn = w.until(ExpectedConditions.elementToBeClickable(By.xpath("//div//a[contains(@title,'Upsize the request "+ref+"')]")));
		javascriptclick(upsizebtn);
		w.until(ExpectedConditions.elementToBeClickable(pi.getNoofadditionalAdults()));
		clear(pi.getNoofadditionalAdults());
		Thread.sleep(500);
		sendkey(pi.getNoofadditionalAdults(), "2");
		Thread.sleep(1000);
		try {
			WebElement expextedfare = driver.findElement(By.xpath("//input[@name='expectedFare']"));
			sendkey(expextedfare, "1000");
		} catch (Exception e) {
			
		}
		Thread.sleep(1000);
		sendkey(pi.getUpsizeRemarks(), "Nill");
		Thread.sleep(1000);
		javascriptclick(pi.getUpsizeRaiseRequest());
		WebElement web = driver.findElement(By.xpath("//p[@id='setInfoMessage']"));
		w.until(ExpectedConditions.elementToBeClickable(web));
		String text1 = web.getText().trim();
		String[] split = text1.split(" ");
		String text = split[split.length-1];
		System.out.println(text);
		Thread.sleep(1000);
		excellwrite(sheetnum, rownum, cellnum, text);

		

	}

}
