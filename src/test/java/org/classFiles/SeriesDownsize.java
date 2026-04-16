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

public class SeriesDownsize extends BaseClass {

	public void downsizeGroup1(String ref,int sheetnum, int rownum, int cellnum) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getModifyrequest());
		Thread.sleep(1000);
		javascriptclick(pi.getDownsize());
		Thread.sleep(4000);
		sendkey(pi.getUpsizeReqIDtextBox(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		Thread.sleep(1000);
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it']"));
		javascriptclick(caches);
		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebDriverWait w = new WebDriverWait(driver, 40);
		WebElement downsizebtn = w.until(ExpectedConditions.elementToBeClickable(By.xpath("//div//a[@title='Click here to Downsize the request "+ref+"']")));
		Thread.sleep(1000);
		clicks(downsizebtn);
		w.until(ExpectedConditions.elementToBeClickable(pi.getSeriesdownsizegroup1()));
		Thread.sleep(3000);
		javascriptclick(pi.getSeriesdownsizegroup1());
		Thread.sleep(1000);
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
		//sendkey(NewAdult, downsizeAdult);
		sendkey(NewAdult, "4");
		Thread.sleep(500);
		sendkey(pi.getDownsizeRemarks(), "Nill");
		Thread.sleep(500);
		clicks(pi.getDownsizeReqBtn());
		try {
			//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait = new WebDriverWait(driver, 10);
			wait.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Throwable e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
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

	

}
