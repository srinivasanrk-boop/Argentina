package org.classFiles;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoReqInfoModifyReq;
import org.testng.Assert;
import org.utilities.BaseClass;

public class AdhocDivide extends BaseClass {

	public void adhocDivide(String ref, int sheetnum, int rownum, int cellnum) throws Throwable{

		implicitwaits();
		Login login = new Login();
		login.tc1();
		WebDriverWait w = new WebDriverWait(driver, 70);
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		mousecurserWait();
		Thread.sleep(1000);
		w.until(ExpectedConditions.elementToBeClickable((pi.getModifyrequest())));
		javascriptclick(pi.getModifyrequest());
		Thread.sleep(1000);
		javascriptclick(pi.getDivide());
		sendkey(pi.getUpsizeReqIDtextBox(), ref);
		Thread.sleep(500);
		javascriptclick(pi.getSearchbtn());
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		mousecurserWait();
		Thread.sleep(1000);
		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(45));
		w.until(ExpectedConditions.elementToBeClickable(pi.getDividebtn()));
		Thread.sleep(1000);
		javascriptclick(pi.getDividebtn());
		w.until(ExpectedConditions.elementToBeClickable(pi.getDividenoofpax()));
		Thread.sleep(1000);
		clicks(pi.getDividenoofpax());
		Thread.sleep(1000);
		sendkey(pi.getDivideRemarks(),"Nill");
		Thread.sleep(500);
		clicks(pi.getDivideReqbtn());
		try {
			//WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(30));
			WebDriverWait ws = new WebDriverWait(driver, 20);
			ws.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Throwable e) {
			System.out.println("No Alert presents");
		}
		Thread.sleep(1000);
		WebElement web = driver.findElement(By.xpath("(//p[@class='alert-msg pull-left'])[1]"));
		w.until(ExpectedConditions.elementToBeClickable(web));
		String text1 = web.getText().trim();
		String[] split = text1.split(" ");
		String text = split[split.length-1];
		System.out.println(text);
		Thread.sleep(2000);
		excellwrite(sheetnum,rownum,cellnum,text);

	}


	public void adhocDivideAssert(String ref) throws Throwable, Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getModifyrequest());
		javascriptclick(pi.getDivide());
		sendkey(pi.getUpsizeReqIDtextBox(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='GOT IT ']"));
		javascriptclick(caches);
		//WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebDriverWait w = new WebDriverWait(driver, 40);
		w.until(ExpectedConditions.elementToBeClickable(By.xpath("((//table)[2]//td[5]//a)[1]")));
		//WebElement alertmsg = driver.findElement(By.xpath("(//table[@class='slide-parent table view-request-table relative text-center status-AR table-responsive-sm'])[1]//td[5]//a[1]"));
		WebElement  alertmsg= pi.getAdhocDivideAlertmsg();
		String text = alertmsg.getText();
		System.out.println(text);
		Assert.assertTrue(text.contains("Divide request reached"));




	}






}



