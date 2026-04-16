package org.classFiles;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoAirlineUser;
import org.utilities.BaseClass;

public class DownsizeApprove extends BaseClass{
	
	
	
	public void downsizeApprove(String ref) throws Throwable {
		
		implicitwaits();
		AirlineLogin air = new AirlineLogin();
		air.tc1();
		PojoAirlineUser pj = new PojoAirlineUser();
		javascriptclick(pj.getResponsebtn());
		Thread.sleep(3000);
		clicks(pj.getProcessresizereqbtn());
		Thread.sleep(4000);
		javascriptclick(pj.getResetbtn());
		sendkey(pj.getReqidsearch(), ref);
		Thread.sleep(2000);
		javascriptclick(pj.getSearchbtn());
		WebElement cookies = driver.findElement(By.xpath("//div//button[text()='Got it']"));
		javascriptclick(cookies);
		Thread.sleep(4000);
		WebElement resizeprocessbtn = driver
				.findElement(By.xpath("(//div[@class='x-grid-cell-inner x-unselectable'])[12]//img"));
		clicks(resizeprocessbtn);
		Thread.sleep(2000);
		WebElement remarks = driver.findElement(By.xpath("//div//textarea[@name='userRemarks']"));
		remarks.sendKeys("Nil");
		Thread.sleep(1000);
		WebElement approvereq = driver.findElement(By.xpath("//span[text()='Approve request']"));
		Thread.sleep(1000);
		clicks(approvereq);
		Thread.sleep(1000);
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			// TODO: handle exception
		}
		try {
			webdriverwaitalert();
		} catch (Exception e) {
			// TODO: handle exception
		}
		WebDriverWait ws = new WebDriverWait(driver, 40);
		//WebDriverWait ws = new WebDriverWait(driver, Duration.ofSeconds(40));
		ws.until(ExpectedConditions.elementToBeClickable(By.xpath("(//p[contains(@id,'setInfoMessage')])[1]")));
		

	}

}
