package org.classFiles;

import java.awt.AWTException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Scanner;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoLoginPage;
import org.testng.annotations.Test;
import org.utilities.BaseClass;

public class Login extends BaseClass {
	public void tc1() throws IOException, Throwable {
		PojoLoginPage l = new PojoLoginPage();
		Thread.sleep(2000);
		Properties properties = loadConfigProperties();
		javascriptsendkeys(l.getLogin(), properties.getProperty("TAusername"));
		javascriptsendkeys(l.getPassword(),properties.getProperty("TApassword"));
		try {
			clicks(l.getLoginbtn());
		} catch (Exception e1) {
			javascriptclick(l.getLoginbtn());
		}
		try {
			//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait = new WebDriverWait(driver, 10);
			wait.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			Thread.sleep(1000);
			alert.accept();
		} catch (Exception e) {
			System.out.println("NO alert presents");
		}
		
	}

}
