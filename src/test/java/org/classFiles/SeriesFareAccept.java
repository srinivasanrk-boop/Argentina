package org.classFiles;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoAirlinePolicy;
import org.pojoClass.PojoReqInfoModifyReq;
import org.utilities.BaseClass;

public class SeriesFareAccept extends BaseClass {
	
	public static void seriesFareAccept(String reqid) throws  Throwable {


		implicitwaits();
		Login l = new Login();
		l.tc1();
		WebDriverWait ws = new WebDriverWait(driver, 110);
		PojoAirlinePolicy pa = new PojoAirlinePolicy();
		Thread.sleep(1000);
		PojoReqInfoModifyReq pr = new PojoReqInfoModifyReq();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		clicks(pr.getRequestinfo());
		Thread.sleep(1000);
		clicks(pr.getViewrequest());
		WebElement Clearbtn = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[contains(@value,'Clear')]")));
		clicks(Clearbtn);
		ws.until(ExpectedConditions.elementToBeClickable(pr.getReqIdsearch()));
		Thread.sleep(1000);
		javascriptsendkeys(pr.getReqIdsearch(), reqid);
		javascriptclick(pr.getSearchbtn());
		mousecurserWait();
		WebElement fareQuoteviewdetailsbtn = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='View details']")));
		javascriptclick(fareQuoteviewdetailsbtn);
		Thread.sleep(1000);
//		WebElement fareQuoteicon = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Fare quoted ']")));
//		javascriptscrolltop(fareQuoteicon);
		Thread.sleep(1000);
		screenshots(reqid+"Series__Fare_AcceptPage_Fare");
		Thread.sleep(500);
//		WebElement morebtn = driver.findElement(By.xpath("//table//td//a[@id='paymentAndPassengerValidity']"));
//		javascriptclick(morebtn);
//		Thread.sleep(1000);
//		screenshots(reqid+"Series_Fare_AcceptPage_Validity");
//		Thread.sleep(500);
//		WebElement closebtn = driver.findElement(By.xpath("//div[@class='popup-header']//button[@class='close']"));
//		javascriptclick(closebtn);
	//	System.out.println("Total fare+Tax+SSR=" + pr.getFarequotedonewaytotalfare().getText());
		Thread.sleep(1000);
		System.out.println("Adult fare per pax+Tax+SSR=" + pr.getFarequotedonewayperpaxfare().getText());
		Thread.sleep(2000);
		//Accepting only 3 groups
		List<WebElement> allgroupsaccept = driver.findElements(By.xpath("//p[contains(@id,'groupAccept')]//label[@class='radio-btn']//i[@class='fa fa-circle-thin']"));
		for (int i = 0; i <allgroupsaccept.size() ; i++) {
			WebElement group = allgroupsaccept.get(i);
			Thread.sleep(500);
			javascriptclick(group);
		}
//		//Declining remaining groups
//		List<WebElement> allgroupsdecline = driver.findElements(By.xpath("//p[contains(@id,'groupDecline')]//label[@class='radio-btn']//i[@class='fa fa-circle-thin']"));
//		for (int i = 2; i <allgroupsdecline.size() ; i++) {
//			WebElement group = allgroupsdecline.get(i);
//			clicks(group);
//			Thread.sleep(1000);
//			int j = i+1;
//			WebElement moreinfo = driver.findElement(By.xpath("(//a[text()='More info'])["+j+"]"));
//			clicks(moreinfo);
//			Thread.sleep(1500);
//			WebElement selectclassReason = driver.findElement(By.xpath("(//select[contains(@id,'declineRemar')])["+j+"]"));
//			javascriptscrolltop(selectclassReason);
//			Thread.sleep(1000);
//			Select select = new Select(selectclassReason);
//			select.selectByIndex(1);
//			Thread.sleep(1000);
//		}
		javascriptscrolldown(pr.getSeriesfareacceptsubmitbtn());
		Thread.sleep(1000);
		javascriptclick(pr.getSeriesfarequatedtermscheckbox());
		Thread.sleep(1000);
	    clicks(pr.getSeriesfareacceptsubmitbtn());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("no alert found");
		}
		WebElement okAcceptAlert = driver.findElement(By.xpath("(//button[text()='Ok'])[1]"));
		// WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(40));
		ws.until(ExpectedConditions.elementToBeClickable(okAcceptAlert));

	}
	
	public static void seriesNegotiate(String reqid) throws  Throwable {


		implicitwaits();
		Login l = new Login();
		l.tc1();
		WebDriverWait ws = new WebDriverWait(driver, 110);
		PojoAirlinePolicy pa = new PojoAirlinePolicy();
		Thread.sleep(1000);
		PojoReqInfoModifyReq pr = new PojoReqInfoModifyReq();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		clicks(pr.getRequestinfo());
		Thread.sleep(1000);
		clicks(pr.getViewrequest());
		WebElement Clearbtn = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[contains(@value,'Clear')]")));
		clicks(Clearbtn);
		ws.until(ExpectedConditions.elementToBeClickable(pr.getReqIdsearch()));
		Thread.sleep(1000);
		javascriptsendkeys(pr.getReqIdsearch(), reqid);
		javascriptclick(pr.getSearchbtn());
		mousecurserWait();
		WebElement fareQuoteviewdetailsbtn = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='View details']")));
		javascriptclick(fareQuoteviewdetailsbtn);
		Thread.sleep(1000);
//		WebElement fareQuoteicon = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Fare quoted ']")));
//		javascriptscrolltop(fareQuoteicon);
		Thread.sleep(1000);
		screenshots(reqid+"Series__Fare_AcceptPage_Fare");
		Thread.sleep(500);
//		WebElement morebtn = driver.findElement(By.xpath("//table//td//a[@id='paymentAndPassengerValidity']"));
//		javascriptclick(morebtn);
//		Thread.sleep(1000);
//		screenshots(reqid+"Series_Fare_AcceptPage_Validity");
//		Thread.sleep(500);
//		WebElement closebtn = driver.findElement(By.xpath("//div[@class='popup-header']//button[@class='close']"));
//		javascriptclick(closebtn);
		System.out.println("Total fare+Tax+SSR=" + pr.getFarequotedonewaytotalfare().getText());
		Thread.sleep(1000);
		System.out.println("Adult fare per pax+Tax+SSR=" + pr.getFarequotedonewayperpaxfare().getText());
		Thread.sleep(2000);
		
		WebElement Negotiate = driver.findElement(By.xpath("(//i[contains(@class,'fa fa-circle-thin')])[2]"));
		clicks(Negotiate);
		WebElement NegotiateFare = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[contains(@id,'negotiateFare')])[6]")));
		sendkey(NegotiateFare, getdataxlsheet(0, 1, 13));
		WebElement Remarks = ws.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='remarks']")));
		sendkey(Remarks, "Test");
		
		
		
		//Accepting only 3 groups
	/*	List<WebElement> allgroupsaccept = driver.findElements(By.xpath("//p[contains(@id,'groupAccept')]//label[@class='radio-btn']//i[@class='fa fa-circle-thin']"));
		for (int i = 0; i <allgroupsaccept.size() ; i++) {
			WebElement group = allgroupsaccept.get(i);
			Thread.sleep(500);
			javascriptclick(group);*/
		//}
//		//Declining remaining groups
//		List<WebElement> allgroupsdecline = driver.findElements(By.xpath("//p[contains(@id,'groupDecline')]//label[@class='radio-btn']//i[@class='fa fa-circle-thin']"));
//		for (int i = 2; i <allgroupsdecline.size() ; i++) {
//			WebElement group = allgroupsdecline.get(i);
//			clicks(group);
//			Thread.sleep(1000);
//			int j = i+1;
//			WebElement moreinfo = driver.findElement(By.xpath("(//a[text()='More info'])["+j+"]"));
//			clicks(moreinfo);
//			Thread.sleep(1500);
//			WebElement selectclassReason = driver.findElement(By.xpath("(//select[contains(@id,'declineRemar')])["+j+"]"));
//			javascriptscrolltop(selectclassReason);
//			Thread.sleep(1000);
//			Select select = new Select(selectclassReason);
//			select.selectByIndex(1);
//			Thread.sleep(1000);
//		}
		javascriptscrolldown(pr.getSeriesfareacceptsubmitbtn());
		Thread.sleep(1000);
		javascriptclick(pr.getSeriesfarequatedtermscheckbox());
		Thread.sleep(1000);
	    clicks(pr.getSeriesfareacceptsubmitbtn());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("no alert found");
		}
		/*WebElement okAcceptAlert = driver.findElement(By.xpath("(//button[text()='Ok'])[1]"));
		// WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(40));
		ws.until(ExpectedConditions.elementToBeClickable(okAcceptAlert));*/

	}
	
	
	

}
