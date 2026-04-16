package org.classFiles;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoAirlinePolicy;
import org.pojoClass.PojoReqInfoModifyReq;
import org.utilities.BaseClass;

public class FareAccept extends BaseClass {
	
	
	
	public void conferenceFareAccept(String reqid) throws Throwable {
		
		
		implicitwaits();
		Login l = new Login();
		l.tc1();
		WebDriverWait ws = new WebDriverWait(driver, 100);
	//	WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(100));
		PojoAirlinePolicy pa = new PojoAirlinePolicy();
		PojoReqInfoModifyReq pr = new PojoReqInfoModifyReq();
		Thread.sleep(1000);
		clicks(pr.getRequestinfo());
		Thread.sleep(1000);
		clicks(pr.getViewrequest());
		Thread.sleep(3000);
		javascriptsendkeys(pr.getReqIdsearch(), reqid);
		javascriptclick(pr.getSearchbtn());
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it']"));
		javascriptclick(caches);
		Thread.sleep(2000);
		WebElement fareQuoteviewdetailsbtn = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@title='Click here to view the details of request "+reqid+"']")));
		javascriptclick(fareQuoteviewdetailsbtn);
		Thread.sleep(1000);
		WebElement fareQuoteicon = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()=' Fare Quoted  ']")));
		javascriptscrolltop(fareQuoteicon);
		Thread.sleep(1000);
		screenshots(reqid+"Conference__Fare_AcceptPage_Fare");
		Thread.sleep(500);
		WebElement morebtn = driver.findElement(By.xpath("//table//td//a[@id='paymentAndPassengerValidity']"));
		javascriptclick(morebtn);
		Thread.sleep(1000);
		screenshots(reqid+"Conference_Fare_AcceptPage_Validity");
		Thread.sleep(500);
		WebElement closebtn = driver.findElement(By.xpath("//div[@class='popup-header']//button[@class='close']"));
		javascriptclick(closebtn);
		System.out.println("Total fare+Tax+SSR=" + pr.getFarequotedonewaytotalfare().getText());
		Thread.sleep(1000);
		System.out.println("Adult fare per pax+Tax+SSR=" + pr.getFarequotedonewayperpaxfare().getText());
		Thread.sleep(1000);
		javascriptclick(pr.getSeriesfareacceptcheckbox());
		Thread.sleep(500);
		javascriptscrolldown(pr.getSeriesfareacceptsubmitbtn());
		Thread.sleep(1000);
		javascriptclick(pr.getSeriesfarequatedtermscheckbox());
		Thread.sleep(1000);
	   javascriptclick(pr.getSeriesfareacceptsubmitbtn());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("no alert found");
		}
		WebElement okAcceptAlert = driver.findElement(By.xpath("(//button[text()='Ok'])[1]"));
		// WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(40));
		ws.until(ExpectedConditions.elementToBeClickable(okAcceptAlert));

	}

}
