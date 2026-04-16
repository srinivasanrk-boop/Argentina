package org.utilities;

import java.time.Duration;
import java.util.List;

import org.classFiles.Login;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoRequest;
import org.testng.annotations.Test;

public class TEST extends BaseClass{
	
	
	
	@Test
	private void tc1() throws Throwable {
		

		launchChrome();
		maximum();
		// devtoolopen();
		gett();
		implicitwaits();
		Login login = new Login();
		login.tc1();
		mousecurserWait();
		Thread.sleep(1000);
		WebElement caches = driver.findElement(By.xpath("//div//button[text()='GOT IT']"));
		javascriptclick(caches);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebDriverWait wait = new WebDriverWait(driver, 60);
		PojoRequest pj = new PojoRequest();
		wait.until(ExpectedConditions.elementToBeClickable(pj.getNewbooking()));
		clicks(pj.getNewbooking());
		Thread.sleep(1000);
		clicks(pj.getAdhoc());
		sendkey(pj.getGrouppname(), "automation");
		Thread.sleep(1000);
		javascriptclick(pj.getOneway());
		Thread.sleep(1000);
		WebElement groupcategory = pj.getGroupcategory();
		Select select = new Select(groupcategory);
		select.selectByIndex(2);
		Thread.sleep(1000);
		WebElement cabin = driver.findElement(By.xpath("//select[@name='cabinVal']"));
		Select select2 = new Select(cabin);
		select2.selectByVisibleText(getdataxlsheet(0, 1, 6));
		Thread.sleep(1000);
		sendkey(pj.getOrigin(), getdataxlsheet(0, 1, 0));
		mousecurserWait();
		down();
		Thread.sleep(1000);
		Enter();
		sendkey(pj.getDesignation(), getdataxlsheet(0, 1, 1));
		mousecurserWait();
		down();
		Thread.sleep(500);
		Enter();
		Thread.sleep(1000);
		clicks(pj.getDepaturedate());
		Thread.sleep(1000);
		datepicks(null);
		wait.until(ExpectedConditions.elementToBeClickable(pj.getFlightselect()));
		Thread.sleep(1000);
		sendkey(pj.getNoofadults(), getdataxlsheet(0, 1, 4));
		Thread.sleep(1000);
		try {
//			sendkey(pj.getNoofchilds(), "3");
//			Thread.sleep(1000);
		sendkey(pj.getNoOfInfant(), "2");
			Thread.sleep(1000);
		} catch (Throwable e1) {
			System.out.println("No child and infant ");
		}
		if (pj.getExpectedspares().isDisplayed()) {
			sendkey(pj.getExpectedspares(), getdataxlsheet(0, 1, 5));
		}
		List<WebElement> allflights = driver.findElements(By.xpath("//*[contains(@class,'searching-flights-panel')]"));
		for (int i = 0; i < allflights.size(); i++) {
		    WebElement flight = allflights.get(i);
		    Thread.sleep(300);
		    clicks(flight); // Assuming clicks is a custom click method
		    mousecurserWait(); // Custom wait method
		    Thread.sleep(1000);
		    WebElement SeatInavailablityalertOkbtn = null;
		    try {
		        SeatInavailablityalertOkbtn = driver.findElement(By.xpath("//button[text()='Ok ']"));
		    } catch (Throwable e) {
		        // Optional: Log or handle exception
		    }

		    if (SeatInavailablityalertOkbtn != null && SeatInavailablityalertOkbtn.isDisplayed()) {
		        clicks(SeatInavailablityalertOkbtn);
		        Thread.sleep(500);
		    } else {
		        break;
		    }
		}

		mousecurserWait();
		clicks(pj.getSubmit());
		Thread.sleep(1000);
		webdriverwaitalert();
		try {
			// WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait1 = new WebDriverWait(driver, 5);
			wait1.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Exception e) {
			System.out.println("Dulpicate request notifaction not displayed");
		}
		WebElement web = driver.findElement(By.xpath("//p[@id='setInfoMessage']"));
		wait.until(ExpectedConditions.elementToBeClickable(web));
		String text1 = web.getText().trim();
		String[] split = text1.split(" ");
		for (int i = 0; i < split.length; i++) {
			String text = split[i];
			Thread.sleep(300);
			if (text.contains("GRP")) {
				System.out.println(text);
				Thread.sleep(1000);
				excellwrite(1, 1, 1, text);
				break;
			}	
		
		}
		
		
	}

}
