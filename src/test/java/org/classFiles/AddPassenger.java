
package org.classFiles;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoReqInfoModifyReq;
import org.utilities.BaseClass;

public class AddPassenger extends BaseClass {

	public static void addpassenger(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		mousecurserWait();
		Thread.sleep(1000);
		WebDriverWait wait = new WebDriverWait(driver, 80);
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		mousecurserWait();
		Thread.sleep(2000);
		javascriptclick(pi.getAddpassenger());
		mousecurserWait();
		Thread.sleep(1000);
		sendkey(pi.getReqIdsearch(), ref);
		Thread.sleep(500);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement passengerdetails = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//a[@title='Click here to view the pnr passegner details of request " + ref + "']")));
		javascriptclick(passengerdetails);

		wait.until(ExpectedConditions.elementToBeClickable(pi.getUpdatenamelist()));
		Thread.sleep(1000);
		javascriptclick(pi.getUpdatenamelist());
		Thread.sleep(1000);
		WebElement selectFile = driver.findElement(By.xpath("//a[@id='addPassengerUploadLink']"));
		Thread.sleep(1000);
		javascriptscrolldown(selectFile);
		Thread.sleep(1000);
		clicks(selectFile);
		Thread.sleep(1000);
		Robot r = new Robot();
		StringSelection stringSelection = new StringSelection("A");
		Thread.sleep(1000);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
		waitForClipboardText("A", 5);
		r.setAutoDelay(1000);
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		Thread.sleep(1000);
		RobotEnter();
		Thread.sleep(1000);
		WebElement continuebtn = driver.findElement(By.xpath("//input[@name='submitAddPassengerUpload']"));
		javascriptclick(continuebtn);
		mousecurserWait();
		// WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait1 = new WebDriverWait(driver, 20);
		wait1.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			// TODO: handle exception
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));

	}

	public static void addpassengerChildReq(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		mousecurserWait();
		Thread.sleep(1000);
		WebDriverWait wait = new WebDriverWait(driver, 80);
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		mousecurserWait();
		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(2000);
		javascriptclick(pi.getAddpassenger());
		mousecurserWait();
		Thread.sleep(1000);
		sendkey(pi.getReqIdsearch(), ref);
		Thread.sleep(500);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(80));
		WebElement ViewChildRequest = driver.findElement(By.xpath("(//a[contains(text(),'View child request ')])"));
		wait.until(ExpectedConditions.elementToBeClickable(ViewChildRequest));
		clicks(ViewChildRequest);
		Thread.sleep(1000);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement passengerdetails = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//a[@title='Click here to view the pnr passegner details of request " + ref + "']")));
		javascriptclick(passengerdetails);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getUpdatenamelist()));
		Thread.sleep(1000);
		javascriptclick(pi.getUpdatenamelist());
		Thread.sleep(1000);
		WebElement selectFile = driver.findElement(By.xpath("//a[@id='addPassengerUploadLink']"));
		Thread.sleep(1000);
		javascriptscrolldown(selectFile);
		Thread.sleep(1000);
		clicks(selectFile);
		Thread.sleep(1000);
		Robot r = new Robot();
		StringSelection stringSelection = new StringSelection("A");
		Thread.sleep(1000);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
		waitForClipboardText("A", 10);
		r.setAutoDelay(3000);
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		Thread.sleep(1000);
		RobotEnter();
		Thread.sleep(1000);
		WebElement continuebtn = driver.findElement(By.xpath("//input[@name='submitAddPassengerUpload']"));
		javascriptclick(continuebtn);
		mousecurserWait();
		// WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait1 = new WebDriverWait(driver, 20);
		wait1.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			// TODO: handle exception
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));


	}
	private static void waitForClipboardText(String string, int i) {
		// TODO Auto-generated method stub
		
	}

	public static void addpartialpassenger(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		mousecurserWait();
		Thread.sleep(1000);
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(2000);
		javascriptclick(pi.getAddpassenger());
		mousecurserWait();
		Thread.sleep(1000);
		sendkey(pi.getReqIdsearch(), ref);
		Thread.sleep(500);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		WebDriverWait wait = new WebDriverWait(driver, 80);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement passengerdetails = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//a[@title='Click here to view the pnr passegner details of request " + ref + "']")));
		javascriptclick(passengerdetails);

		wait.until(ExpectedConditions.elementToBeClickable(pi.getUpdatenamelist()));
		Thread.sleep(1000);
		javascriptclick(pi.getUpdatenamelist());
		Thread.sleep(1000);
		WebElement selectFile = driver.findElement(By.xpath("//a[@id='addPassengerUploadLink']"));
		Thread.sleep(1000);
		javascriptscrolldown(selectFile);
		Thread.sleep(1000);
		clicks(selectFile);
		Thread.sleep(1000);
		Robot r = new Robot();
		StringSelection stringSelection = new StringSelection("Partial Passenger");
		Thread.sleep(1000);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
		r.setAutoDelay(1000);
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		Thread.sleep(1000);
		RobotEnter();
		Thread.sleep(1000);
		WebElement continuebtn = driver.findElement(By.xpath("//input[@name='submitAddPassengerUpload']"));
		javascriptclick(continuebtn);
		mousecurserWait();
		// WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait1 = new WebDriverWait(driver, 20);
		wait1.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			// TODO: handle exception
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));

	}
	
	
	public static void addpassengersecondPNR(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		mousecurserWait();
		Thread.sleep(1000);
		WebDriverWait wait = new WebDriverWait(driver, 80);
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		wait.until(ExpectedConditions.elementToBeClickable(pi.getRequestinfo()));
		javascriptclick(pi.getRequestinfo());
		mousecurserWait();
		Thread.sleep(2000);
		javascriptclick(pi.getAddpassenger());
		mousecurserWait();
		Thread.sleep(1000);
		sendkey(pi.getReqIdsearch(), ref);
		Thread.sleep(500);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(1000);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement passengerdetails = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//a[@title='Click here to view the pnr passegner details of request " + ref + "']")));
		javascriptclick(passengerdetails);

		wait.until(ExpectedConditions.elementToBeClickable(pi.getUpdatenamelist()));
		Thread.sleep(1000);
		javascriptclick(pi.getUpdatenamelistSecondPNR());
		Thread.sleep(1000);
		WebElement selectFile = driver.findElement(By.xpath("//a[@id='addPassengerUploadLink']"));
		Thread.sleep(1000);
		javascriptscrolldown(selectFile);
		Thread.sleep(1000);
		clicks(selectFile);
		Thread.sleep(1000);
		Robot r = new Robot();
		StringSelection stringSelection = new StringSelection("A");
		Thread.sleep(1000);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
		waitForClipboardText("A", 5);
		r.setAutoDelay(1000);
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		Thread.sleep(1000);
		RobotEnter();
		Thread.sleep(1000);
		WebElement continuebtn = driver.findElement(By.xpath("//input[@name='submitAddPassengerUpload']"));
		javascriptclick(continuebtn);
		mousecurserWait();
		// WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait1 = new WebDriverWait(driver, 20);
		wait1.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			// TODO: handle exception
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));

	}

}
