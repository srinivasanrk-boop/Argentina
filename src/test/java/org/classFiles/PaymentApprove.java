package org.classFiles;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoReqInfoModifyReq;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.utilities.BaseClass;

public class PaymentApprove extends BaseClass {

	public void paymentApprove(String ref) throws Throwable {
		
		implicitwaits();
		PojoReqInfoModifyReq pj = new PojoReqInfoModifyReq();
		Thread.sleep(1000);
		FinanceUserLogin fl = new FinanceUserLogin();
		fl.tc1();
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		WebDriverWait w = new WebDriverWait(driver,50);
		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(45));
		w.until(ExpectedConditions.elementToBeClickable(pj.getFinanceresetbtn()));
		clicks(pj.getFinanceresetbtn());
		Thread.sleep(5000);
		sendkey(pj.getFinancereqidsearch(), ref);
		Thread.sleep(1000);
		javascriptclick(pj.getFinancesearchbtn());
		mousecurserWait();
		Thread.sleep(1000);
		javascriptclick(pj.getFinancepaymentprocess());
		Thread.sleep(2500);
		try {
			//WebElement pnrcheckbox = driver.findElement(By.xpath("//div[contains(@class,'x-grid-row-checker')]"));
			//WebDriverWait ws = new WebDriverWait(driver, 20);
           // WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(45));
			//ws.until(ExpectedConditions.elementToBeClickable(pnrcheckbox));
			//Thread.sleep(2000);
			//clicks(pnrcheckbox);
		} catch (Exception e) {
			System.out.println("no checkbox clicked");
		}
		Thread.sleep(1000);
		WebElement totalfare = driver.findElement(By.xpath("(//div//div//div[@class='x-form-display-field'])[10]"));
		w.until(ExpectedConditions.visibilityOfAllElements(totalfare));
		System.out.println("Total fare="+totalfare.getText());
		String text = driver.findElement(By.xpath("(//div//div//div[@class='x-form-display-field'])[12]")).getText();
		System.out.println("Percentage paid="+ text);
		String text2 = driver.findElement(By.xpath("(//div//div//div[@class='x-form-display-field'])[14]")).getText();
		System.out.println("Requested Amount ="+ text2);
		String text3 = driver.findElement(By.xpath("(//div//div//div[@class='x-form-display-field'])[16]")).getText();
		System.out.println("Advance Paid = "+text3);
		String text4 = driver.findElement(By.xpath("(//div//div//div[@class='x-form-display-field'])[18]")).getText();
		System.out.println("Payable Amount = "+text4);
		Thread.sleep(3000);
		javascriptclick(pj.getFinanceapprovebtn());
		mousecurserWait();
		Thread.sleep(2000);
		try
		{
		WebElement Approve = w.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Approve')]")));
		clicks(Approve);
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println("Apprrove button is not visible");
		}
		w.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'OK')]")));
		

	}
	
	 public void PaymentReject(String ref) throws Throwable
	 {
		 
		 implicitwaits();
			PojoReqInfoModifyReq pj = new PojoReqInfoModifyReq();
			Thread.sleep(1000);
			FinanceUserLogin fl = new FinanceUserLogin();
			fl.tc1();
			mousecurserWait();
			WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
			javascriptclick(caches);
			WebDriverWait w = new WebDriverWait(driver,50);
			//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(45));
			w.until(ExpectedConditions.elementToBeClickable(pj.getFinanceresetbtn()));
			clicks(pj.getFinanceresetbtn());
			Thread.sleep(5000);
			sendkey(pj.getFinancereqidsearch(), ref);
			Thread.sleep(1000);
			javascriptclick(pj.getFinancesearchbtn());
			mousecurserWait();
			Thread.sleep(1000);
			javascriptclick(pj.getFinancepaymentprocess());
			Thread.sleep(2500);
			try {
				//WebElement pnrcheckbox = driver.findElement(By.xpath("//div[contains(@class,'x-grid-row-checker')]"));
				//WebDriverWait ws = new WebDriverWait(driver, 20);
	           // WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(45));
				//ws.until(ExpectedConditions.elementToBeClickable(pnrcheckbox));
				//Thread.sleep(2000);
				//clicks(pnrcheckbox);
			} catch (Exception e) {
				System.out.println("no checkbox clicked");
			}
			Thread.sleep(1000);
			WebElement totalfare = driver.findElement(By.xpath("(//div//div//div[@class='x-form-display-field'])[10]"));
			w.until(ExpectedConditions.visibilityOfAllElements(totalfare));
			System.out.println("Total fare="+totalfare.getText());
			String text = driver.findElement(By.xpath("(//div//div//div[@class='x-form-display-field'])[12]")).getText();
			System.out.println("Percentage paid="+ text);
			String text2 = driver.findElement(By.xpath("(//div//div//div[@class='x-form-display-field'])[14]")).getText();
			System.out.println("Requested Amount ="+ text2);
			String text3 = driver.findElement(By.xpath("(//div//div//div[@class='x-form-display-field'])[16]")).getText();
			System.out.println("Advance Paid = "+text3);
			String text4 = driver.findElement(By.xpath("(//div//div//div[@class='x-form-display-field'])[18]")).getText();
			System.out.println("Payable Amount = "+text4);
			Thread.sleep(3000);
			javascriptclick(pj.getFinanceapprovebtn());
			mousecurserWait();
			Thread.sleep(2000);
			try
			{
			WebElement Reject = w.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Reject')]")));
			clicks(Reject);
			mousecurserWait();
			Thread.sleep(1000);
			WebElement Remarks = driver.findElement(By.xpath("//textarea[contains(@id,'rejectText')]"));
			sendkey(Remarks, "Test");
			Thread.sleep(1000);
			WebElement Reject2 = w.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[contains(text(),'Reject')])[2]")));
			clicks(Reject2);
			}
			catch (Exception e) {
				// TODO: handle exception
				System.out.println("Apprrove button is not visible");
			}
			driver.quit();
			w.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'OK')]")));
			
		 
	 }

}
