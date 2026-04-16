package org.classFiles;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoReqInfoModifyReq;
import org.utilities.BaseClass;

public class ConferenceAddPassenger extends BaseClass {

	public static void addpassengerGroup1(String ref) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		Thread.sleep(1000);
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getAddpassenger());
		Thread.sleep(1000);
		javascriptsendkeys(pi.getReqIdsearch(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it']"));
		javascriptclick(caches);
		Thread.sleep(2000);
		javascriptclick(pi.getPassengerdetails());
		Thread.sleep(4000);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 20);
		WebElement group1 = driver
				.findElement(By.xpath("((//table[contains(@class,'table flight-details-view')])[2]//tr//td[5]//a[@class='link pnr-detail-show'])[1]"));
		javascriptclick(group1);
		Thread.sleep(3000);
		WebElement selectFile = driver.findElement(By.xpath("//a[@id='addPassengerUploadLink']"));
		Thread.sleep(1000);
		javascriptscrolldown(selectFile);
		Thread.sleep(1000);
		clicks(selectFile);
		Thread.sleep(1000);
		Robot r = new Robot();
		StringSelection stringSelection = new StringSelection("D:\\A.xls");
		Thread.sleep(1000);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
		r.setAutoDelay(2000);
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		Thread.sleep(1000);
		Enter();
		Thread.sleep(1000);
		WebElement continuebtn = driver.findElement(By.xpath("//input[@name='submitAddPassengerUpload']"));
		javascriptclick(continuebtn);
		//WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait1 = new WebDriverWait(driver, 20);
		wait1.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			//WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait2 = new WebDriverWait(driver, 8);
			wait2.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));

	}

	public static void addpassengerGroup2(String ref) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it']"));
		javascriptclick(caches);
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getAddpassenger());
		Thread.sleep(1000);
		javascriptsendkeys(pi.getReqIdsearch(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		mousecurserWait();
		javascriptclick(pi.getPassengerdetails());
		Thread.sleep(4000);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 20);
		WebElement group2 = driver
				.findElement(By.xpath("((//table[contains(@class,'table flight-details-view')])[2]//tr//td[5]//a[@class='link pnr-detail-show'])[2]"));
		javascriptscrolldown(group2);
		Thread.sleep(1000);
		javascriptclick(group2);
		Thread.sleep(3000);
		WebElement selectFile = driver.findElement(By.xpath("//a[@id='addPassengerUploadLink']"));
		Thread.sleep(1000);
		javascriptscrolldown(selectFile);
		Thread.sleep(1000);
		clicks(selectFile);
		Thread.sleep(1000);
		Robot r = new Robot();
		StringSelection stringSelection = new StringSelection("D:\\A.xls");
		Thread.sleep(1000);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
		r.setAutoDelay(2000);
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		Thread.sleep(1000);
		Enter();
		Thread.sleep(1000);
		WebElement continuebtn = driver.findElement(By.xpath("//input[@name='submitAddPassengerUpload']"));
		javascriptclick(continuebtn);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			//WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait2 = new WebDriverWait(driver, 8);
			wait2.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));
	}

}