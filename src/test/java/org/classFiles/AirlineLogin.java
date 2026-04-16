package org.classFiles;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoLoginPage;
import org.utilities.BaseClass;

public class AirlineLogin extends BaseClass {
	
	public void tc1() throws Throwable {
		
		PojoLoginPage l = new PojoLoginPage();
		Thread.sleep(1000);
		Properties properties = loadConfigProperties();
		sendkey(l.getLogin(), properties.getProperty("SAusername"));
		sendkey(l.getPassword(),properties.getProperty("SApassword"));
		Thread.sleep(1000);
		clicks(l.getLoginbtn());
		try {
			//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait = new WebDriverWait(driver, 2);
			wait.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Exception e) {
			System.out.println("No Alert presents");
		}


	}

	
}
