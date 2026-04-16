package org.classFiles;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoReqInfoModifyReq;
import org.testng.Assert;
import org.utilities.BaseClass;

public class SeriesDivide extends BaseClass {

	public void seriesDivideGroup1(String ref, int sheetnum, int rownum, int cellnum) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getModifyrequest());
		Thread.sleep(1000);
		javascriptclick(pi.getDivide());
		sendkey(pi.getUpsizeReqIDtextBox(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		Thread.sleep(1000);
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it ']"));
		javascriptclick(caches);
		// WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebDriverWait w = new WebDriverWait(driver, 40);
		WebElement dividebtn = w.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div//a[@title='Click here to Divide the request " + ref + "']")));
		Thread.sleep(1000);
		javascriptclick(dividebtn);
		w.until(ExpectedConditions.elementToBeClickable(pi.getSeriesdividegroup1()));
		Thread.sleep(1000);
	    clicks(pi.getSeriesdividegroup1());
		Thread.sleep(1000);
		WebElement noofnewpax = driver.findElement(By.xpath("//input[@name='newAdultCount']"));
		sendkey(noofnewpax, "2");
		Thread.sleep(500);
		sendkey(pi.getDivideRemarks(), "Nill");
		Thread.sleep(500);
		clicks(pi.getDivideReqbtn());
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No Alert presents");
		}
		Thread.sleep(3000);
		WebElement web = driver.findElement(By.xpath("//p[@id='setInfoMessage']"));
		w.until(ExpectedConditions.elementToBeClickable(web));
		String text1 = web.getText().trim();
		String[] split = text1.split(" ");
		for (int i = 0; i < split.length; i++) {
			String text = split[i];
			Thread.sleep(300);
			if (text.contains("GRP")) {
				System.out.println(text);
				Thread.sleep(1000);
				excellwrite(sheetnum, rownum, cellnum, text);
				break;
			}	
		
		}
		

	}

	public void seriesFareAcceptDivideGroup1(String ref, int sheetnum, int rownum, int cellnum) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getModifyrequest());
		Thread.sleep(1000);
		javascriptclick(pi.getDivide());
		sendkey(pi.getUpsizeReqIDtextBox(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		Thread.sleep(1000);
		mousecurserWait();
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='Got it']"));
		javascriptclick(caches);
		// WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebDriverWait w = new WebDriverWait(driver, 40);
		WebElement dividebtn = w.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div//a[@title='Click here to Divide the request " + ref + "']")));
		Thread.sleep(1000);
		javascriptclick(dividebtn);
		w.until(ExpectedConditions.elementToBeClickable(pi.getSeriesdividegroup1()));
		javascriptclick(pi.getSeriesdividegroup1());
		Thread.sleep(1000);
		WebElement dividepax = w.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='x-grid-row-checker'])[2]")));
		Thread.sleep(1000);
		clicks(dividepax);
		Thread.sleep(1000);
		sendkey(pi.getDivideRemarks(), "Nill");
		Thread.sleep(500);
		clicks(pi.getDivideReqbtn());
		try {
			webdriverwaitalert();
		} catch (Throwable e) {
			System.out.println("No Alert presents");
		}
		Thread.sleep(3000);
		WebElement web = driver.findElement(By.xpath("//p[@id='setInfoMessage']"));
		w.until(ExpectedConditions.elementToBeClickable(web));
		String text1 = web.getText().trim();
		String[] split = text1.split(" ");
		for (int i = 0; i < split.length; i++) {
			String text = split[i];
			Thread.sleep(300);
			if (text.contains("GRP")) {
				System.out.println(text);
				Thread.sleep(1000);
				excellwrite(sheetnum, rownum, cellnum, text);
				break;
			}	
		
		}
		

	}

	public void seriesAssert(String ref) throws Throwable {

		implicitwaits();
		Login login = new Login();
		login.tc1();
		PojoReqInfoModifyReq pi = new PojoReqInfoModifyReq();
		javascriptclick(pi.getModifyrequest());
		Thread.sleep(1000);
		javascriptclick(pi.getDivide());
		sendkey(pi.getUpsizeReqIDtextBox(), ref);
		Thread.sleep(1000);
		javascriptclick(pi.getSearchbtn());
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div//button[text()='Got it']")).click();
		// WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(40));
		WebDriverWait w = new WebDriverWait(driver, 40);
		w.until(ExpectedConditions.elementToBeClickable(pi.getSeriesdividelink()));
		clicks(pi.getSeriesdividelink());
		w.until(ExpectedConditions.visibilityOfAllElements(pi.getSeriesdivideassertmsg()));
		String alertmsg = pi.getSeriesdivideassertmsg().getText();
		System.out.println(alertmsg);
		Assert.assertTrue(alertmsg.contains("Divide request reached"));

	}
}
