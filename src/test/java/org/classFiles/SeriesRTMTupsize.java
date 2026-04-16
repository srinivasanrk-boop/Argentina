package org.classFiles;
import java.time.Duration;

import org.classFiles.Login;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoReqInfoModifyReq;
import org.utilities.BaseClass;

public class SeriesRTMTupsize extends BaseClass {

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
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it']"));
		javascriptclick(caches);
		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(35));
		WebDriverWait w = new WebDriverWait(driver, 30);
		WebElement upsizebtn = w.until(ExpectedConditions.elementToBeClickable(By.xpath("//div//a[@title='Click here to Upsize the request "+ref+"']")));
		Thread.sleep(1000);
		javascriptclick(upsizebtn);
		w.until(ExpectedConditions.elementToBeClickable(pi.getSeriesupsizegroup1()));
		Thread.sleep(1000);
		javascriptclick(pi.getSeriesupsizegroup1());
		w.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='x-form-trigger-wrap']//div)[1]")));
		WebElement flightpreference = driver.findElement(By.xpath("(//div[@class='x-form-trigger-wrap']//div)[1]"));
		w.until(ExpectedConditions.elementToBeClickable(flightpreference));
		javascriptclick(flightpreference);
		Thread.sleep(1000);
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
		WebElement flightpreference2 = driver.findElement(By.xpath("(//div[@class='x-form-trigger-wrap']//div)[3]"));
		javascriptclick(flightpreference2);
		Thread.sleep(1000);
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
////		WebElement expectedfare = driver.findElement(By.xpath("//input[@name='expectedFare']"));
////		sendkey(expectedfare, "800");
//		Thread.sleep(1000);
		WebElement Noofadults = driver.findElement(By.xpath("//input[@name='noOfAdult']"));
		w.until(ExpectedConditions.elementToBeClickable(Noofadults));
		clear(Noofadults);
		Thread.sleep(1000);
		sendkey(Noofadults, "13");
		Thread.sleep(500);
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
