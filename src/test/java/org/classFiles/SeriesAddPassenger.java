package org.classFiles;

import java.awt.AWTException;
import java.awt.HeadlessException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoReqInfoModifyReq;
import org.utilities.BaseClass;

public class SeriesAddPassenger extends BaseClass {

	public static void addpassengergroup1(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getAddpassenger());
		Thread.sleep(1000);
		javascriptsendkeys(pi.getReqIdsearch(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 50);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(2000);
		WebElement passengerdetails = wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//*[contains(@title,'Click here to view the pnr passegner details of request " + ref + "')]")));
		javascriptclick(passengerdetails);
		mousecurserWait();
		//WebDriverWait wait = new WebDriverWait(driver, 50);
		WebElement group1 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"((//table[contains(@class,'table flight-details-view')])[2]//tr//td[5]//a)[1]")));
		javascriptclick(group1);
		Thread.sleep(3000);
		WebElement selectFile = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='addPassengerUploadLink']")));
		Thread.sleep(1000);
		javascriptscrolldown(selectFile);
		Thread.sleep(1000);
		clicks(selectFile);
		Thread.sleep(1000);
		Robot r = new Robot();
		StringSelection stringSelection = new StringSelection("A");
		Thread.sleep(1000);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
		r.setAutoDelay(4000);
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
		// WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait1 = new WebDriverWait(driver, 20);
		wait1.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
//		Thread.sleep(1000);

	}

	public static void addpassengergroup2(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getAddpassenger());
		Thread.sleep(1000);
		javascriptsendkeys(pi.getReqIdsearch(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 50);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(2000);
		WebElement passengerdetails = wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//*[contains(@title,'Click here to view the pnr passegner details of request " + ref + "')]")));
		javascriptclick(passengerdetails);
		mousecurserWait();
		WebDriverWait wait1 = new WebDriverWait(driver, 50);
		WebElement group2 = wait1.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"((//table[contains(@class,'table flight-details-view')])[2]//tr//td[5]//a)[2]")));
		javascriptscrolldown(group2);
		Thread.sleep(1000);
		javascriptclick(group2);
		Thread.sleep(3000);
		WebElement selectFile = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='addPassengerUploadLink']")));
		Thread.sleep(1000);
		javascriptscrolldown(selectFile);
		Thread.sleep(1000);
		clicks(selectFile);
		Thread.sleep(1000);
		Robot r = new Robot();
		StringSelection stringSelection = new StringSelection("A");
		Thread.sleep(1000);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
		r.setAutoDelay(4000);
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
		wait.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
//		Thread.sleep(1000);

	}

	public static void addpassengergroup3(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		Thread.sleep(1000);
		javascriptclick(pi.getAddpassenger());
		Thread.sleep(1000);
		javascriptsendkeys(pi.getReqIdsearch(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 50);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(2000);
		WebElement passengerdetails = wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//*[contains(@title,'Click here to view the pnr passegner details of request " + ref + "')]")));
		javascriptclick(passengerdetails);
		mousecurserWait();
		WebDriverWait wait1 = new WebDriverWait(driver, 50);
		WebElement group3 = wait1.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"((//table[contains(@class,'table flight-details-view')])[2]//tr//td[5]//a)[3]")));
		javascriptclick(group3);
		Thread.sleep(3000);
		WebElement selectFile = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='addPassengerUploadLink']")));
		Thread.sleep(1000);
		javascriptscrolldown(selectFile);
		Thread.sleep(1000);
		clicks(selectFile);
		Thread.sleep(1000);
		Robot r = new Robot();
		StringSelection stringSelection = new StringSelection("A");
		Thread.sleep(1000);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
		r.setAutoDelay(4000);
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
		// WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		//WebDriverWait wait1 = new WebDriverWait(driver, 20);
		wait1.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
		/*wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
		Thread.sleep(1000);*/

	}

	public static void addpassengergroup4(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		javascriptclick(pi.getAddpassenger());
		sendkey(pi.getReqIdsearch(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 50);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(2000);
		WebElement passengerdetails = wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//*[contains(@title,'Click here to view the pnr passegner details of request " + ref + "')]")));
		javascriptclick(passengerdetails);
		mousecurserWait();
		WebDriverWait wait1 = new WebDriverWait(driver, 50);
		WebElement group4 = wait1.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"((//table[contains(@class,'table flight-details-view')])[2]//tr//td[5]//a)[4]")));
		javascriptscrolldown(group4);
		Thread.sleep(1000);
		javascriptclick(group4);
		Thread.sleep(3000);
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
		r.setAutoDelay(4000);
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
		wait.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
//		Thread.sleep(1000);

	}

	public static void addpassengergroup5(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		javascriptclick(pi.getAddpassenger());
		sendkey(pi.getReqIdsearch(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 50);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(2000);
		WebElement passengerdetails = wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//*[contains(@title,'Click here to view the pnr passegner details of request " + ref + "')]")));
		javascriptclick(passengerdetails);
		mousecurserWait();
		WebDriverWait wait1 = new WebDriverWait(driver, 50);
		WebElement group5 = wait1.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"((//table[contains(@class,'table flight-details-view')])[2]//tr//td[5]//a)[5]")));
		javascriptscrolldown(group5);
		Thread.sleep(1000);
		javascriptclick(group5);
		Thread.sleep(3000);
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
		r.setAutoDelay(4000);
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
		wait.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
//		Thread.sleep(1000);

	}

	public static void addpassengergroup6(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		javascriptclick(pi.getAddpassenger());
		sendkey(pi.getReqIdsearch(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 50);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(2000);
		WebElement passengerdetails = wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//*[contains(@title,'Click here to view the pnr passegner details of request " + ref + "')]")));
		javascriptclick(passengerdetails);
		mousecurserWait();
		WebElement group6 = driver.findElement(By.xpath(
				"((//table[contains(@class,'table flight-details-view')])[2]//tr//td[5]//a)[6]"));
		javascriptscrolldown(group6);
		Thread.sleep(1000);
		javascriptclick(group6);
		Thread.sleep(3000);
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
		r.setAutoDelay(4000);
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
		wait.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
		Thread.sleep(1000);

	}

	public static void addpassengergroup7(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		javascriptclick(pi.getAddpassenger());
		sendkey(pi.getReqIdsearch(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(2000);
		javascriptclick(pi.getPassengerdetails());
		Thread.sleep(4000);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 50);
		WebElement group6 = driver.findElement(By.xpath(
				"((//table[contains(@class,'table flight-details-view')])[2]//tr//td[5]//a)[7]"));
		javascriptscrolldown(group6);
		Thread.sleep(1000);
		javascriptclick(group6);
		Thread.sleep(3000);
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
		r.setAutoDelay(4000);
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
		wait.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
		Thread.sleep(1000);

	}
	
	public static void addpassengergroup8(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		Thread.sleep(1000);
		javascriptclick(pi.getRequestinfo());
		javascriptclick(pi.getAddpassenger());
		sendkey(pi.getReqIdsearch(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(2000);
		javascriptclick(pi.getPassengerdetails());
		Thread.sleep(4000);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 50);
		WebElement group6 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"((//table[contains(@class,'table flight-details-view')])[2]//tr//td[5]//a)[8]")));
		javascriptscrolldown(group6);
		Thread.sleep(1000);
		javascriptclick(group6);
		Thread.sleep(3000);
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
		r.setAutoDelay(4000);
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
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
		Thread.sleep(1000);

	}
	
	public static void addpassengergroup9(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		javascriptclick(pi.getAddpassenger());
		sendkey(pi.getReqIdsearch(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(2000);
		javascriptclick(pi.getPassengerdetails());
		Thread.sleep(4000);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 50);
		WebElement group6 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"((//table[contains(@class,'table flight-details-view')])[2]//tr//td[5]//a)[9]")));
		javascriptscrolldown(group6);
		Thread.sleep(1000);
		javascriptclick(group6);
		Thread.sleep(3000);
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
		r.setAutoDelay(4000);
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
		wait.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
		Thread.sleep(1000);

	}
	public static void addpassengergroup10(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		javascriptclick(pi.getAddpassenger());
		sendkey(pi.getReqIdsearch(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(2000);
		javascriptclick(pi.getPassengerdetails());
		Thread.sleep(4000);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 50);
		WebElement group6 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"((//table[contains(@class,'table flight-details-view')])[2]//tr//td[5]//a)[10]")));
		javascriptscrolldown(group6);
		Thread.sleep(1000);
		javascriptclick(group6);
		Thread.sleep(3000);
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
		r.setAutoDelay(4000);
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
		wait.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
		Thread.sleep(1000);

	}
	
	public static void addpassengergroup11(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		javascriptclick(pi.getAddpassenger());
		sendkey(pi.getReqIdsearch(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(2000);
		javascriptclick(pi.getPassengerdetails());
		Thread.sleep(4000);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 50);
		WebElement group6 = driver.findElement(By.xpath(
				"((//table[contains(@class,'table flight-details-view')])[2]//tr//td[5]//a)[11]"));
		javascriptscrolldown(group6);
		Thread.sleep(1000);
		javascriptclick(group6);
		Thread.sleep(3000);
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
		r.setAutoDelay(4000);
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
		wait.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
		Thread.sleep(1000);

	}
	
	public static void addpassengergroup12(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		javascriptclick(pi.getAddpassenger());
		sendkey(pi.getReqIdsearch(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(2000);
		javascriptclick(pi.getPassengerdetails());
		Thread.sleep(4000);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 50);
		WebElement group6 = driver.findElement(By.xpath(
				"((//table[contains(@class,'table flight-details-view')])[2]//tr//td[5]//a)[12]"));
		javascriptscrolldown(group6);
		Thread.sleep(1000);
		javascriptclick(group6);
		Thread.sleep(3000);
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
		r.setAutoDelay(4000);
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
		wait.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
		Thread.sleep(1000);

	}
	
	public static void addpassengergroup13(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		javascriptclick(pi.getAddpassenger());
		sendkey(pi.getReqIdsearch(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(2000);
		javascriptclick(pi.getPassengerdetails());
		Thread.sleep(4000);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 50);
		WebElement group6 = driver.findElement(By.xpath(
				"((//table[contains(@class,'table flight-details-view')])[2]//tr//td[5]//a)[13]"));
		javascriptscrolldown(group6);
		Thread.sleep(1000);
		javascriptclick(group6);
		Thread.sleep(3000);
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
		r.setAutoDelay(4000);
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
		wait.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
		Thread.sleep(1000);

	}
	
	public static void addpassengergroup14(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		javascriptclick(pi.getAddpassenger());
		sendkey(pi.getReqIdsearch(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(2000);
		javascriptclick(pi.getPassengerdetails());
		Thread.sleep(4000);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 50);
		WebElement group6 = driver.findElement(By.xpath(
				"((//table[contains(@class,'table flight-details-view')])[2]//tr//td[5]//a)[14]"));
		javascriptscrolldown(group6);
		Thread.sleep(1000);
		javascriptclick(group6);
		Thread.sleep(3000);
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
		r.setAutoDelay(4000);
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
		wait.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
		Thread.sleep(1000);

	}
	
	public static void addpassengergroup15(String ref) throws Throwable, AWTException {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getRequestinfo());
		javascriptclick(pi.getAddpassenger());
		sendkey(pi.getReqIdsearch(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		Thread.sleep(2000);
		javascriptclick(pi.getPassengerdetails());
		Thread.sleep(4000);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 50);
		WebElement group6 = driver.findElement(By.xpath(
				"((//table[contains(@class,'table flight-details-view')])[2]//tr//td[5]//a)[15]"));
		javascriptscrolldown(group6);
		Thread.sleep(1000);
		javascriptclick(group6);
		Thread.sleep(3000);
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
		r.setAutoDelay(4000);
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
		wait.until(ExpectedConditions.elementToBeClickable(pi.getSavebtnnamelist()));
		javascriptscrolldown(pi.getSavebtnnamelist());
		Thread.sleep(1000);
		clicks(pi.getSavebtnnamelist());
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			System.out.println("No alert presents");
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='Ok'])[1]")));
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
		Thread.sleep(1000);

	}
}
