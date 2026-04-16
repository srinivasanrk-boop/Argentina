package org.classFiles;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoLoginPage;
import org.utilities.BaseClass;

public class FinanceUserLogin extends BaseClass {
	
public void tc1() throws Throwable {
		
		implicitwaits();
	   PojoLoginPage l = new PojoLoginPage();
		Properties properties = loadConfigProperties();
		sendkey(l.getLogin(), properties.getProperty("FAusername"));
		sendkey(l.getPassword(),properties.getProperty("FApassword"));
		try {
			clicks(l.getLoginbtn());
		} catch (Exception e1) {
			javascriptclick(l.getLoginbtn());
		}
		try {
			//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebDriverWait wait = new WebDriverWait(driver, 5);
			wait.until(ExpectedConditions.alertIsPresent());
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Exception e) {
			System.out.println("NO alert presents");
		}

	}


	
	
	
	
	
	
	
	
}
