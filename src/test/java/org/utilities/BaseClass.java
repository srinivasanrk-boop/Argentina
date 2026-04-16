package org.utilities;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import java.util.ResourceBundle.Control;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.bouncycastle.jcajce.provider.asymmetric.ecgost.KeyAgreementSpi.ECVKO;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoClass.PojoAirlineUser;
import org.pojoClass.PojoConferenceRequest;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	public static WebDriver driver;

	public static Properties loadConfigProperties() throws IOException {
		Properties properties = new Properties();
		try (InputStream in = BaseClass.class.getResourceAsStream("/config.properties")) {
			if (in == null) {
				throw new FileNotFoundException("config.properties not found in classpath");
			}
			properties.load(in);
		}
		return properties;
	}

	// 1 launch chrome

	public static void launchChrome() throws AWTException, Throwable {

		Properties properties = loadConfigProperties();
		String browser = properties.getProperty("browser");
		if (browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--remote-allow-origins=*");
			// options.addArguments("--headless=new");
			// options.addArguments("--disable-gpu");
			// options.addArguments("--no-sandbox");
			driver = new ChromeDriver(options);
		} else if (browser.equalsIgnoreCase("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		} else {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}
	}

	// 2
	public static void devtoolopen() throws Throwable {

		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_SHIFT);
		r.keyPress(KeyEvent.VK_I);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_SHIFT);
		r.keyRelease(KeyEvent.VK_I);
		Thread.sleep(5000);

	}

	public static void adhoconewayfare(String adult, int sheetnum, int rownum, int cellnum) throws Throwable {

		Float Adult = Float.valueOf(adult);
		PojoAirlineUser pj = new PojoAirlineUser();
		String adultFare = pj.getAdultfare().getText();
		String[] adultFare0 = adultFare.split(" ");
		String adultFare2;
		try {
			adultFare2 = adultFare0[1].replace(",", "").trim();
		} catch (Throwable e2) {
			adultFare2 = adultFare0[1].trim();
		}
		float adulFare1 = Float.parseFloat(adultFare2);
		Float Totaladultfare = Adult * adulFare1;
		Float TotalEvalFare = Totaladultfare;
		String TotalEvalFare1 = String.valueOf(TotalEvalFare);
		System.out.println("Calculated Total Fare = " + TotalEvalFare);
		String TotalEvalFare2 = pj.getTotalEvalFare().getText().substring(3).replace(",", "").trim();
		System.out.println("Tool Total Eval fare = " + TotalEvalFare2);
		excellwrite(sheetnum, rownum, cellnum, TotalEvalFare1);

	}

	public static void adhocChildfare(String adult, String child, String infant, int sheetnum, int rownum, int cellnum)
			throws Throwable {

		Float Adult = Float.valueOf(adult);
		Float Child = Float.valueOf(child);
		Float Infant = Float.valueOf(infant);
		PojoAirlineUser pj = new PojoAirlineUser();
		String adultFare = pj.getAdultfare().getText();
		String[] adultFare0 = adultFare.split(" ");
		String adultFare2;
		try {
			adultFare2 = adultFare0[1].replace(",", "").trim();
		} catch (Throwable e2) {
			adultFare2 = adultFare0[1].trim();
		}
		float adulFare1 = Float.parseFloat(adultFare2);
		Float Totaladultfare = Adult * adulFare1;
		Float Totalchildfare;
		try {
			String childFare = pj.getChildFare().getText();
			String[] childFare0 = childFare.split(" ");
			String childFare2;
			try {
				childFare2 = childFare0[1].replace(",", "").trim();
			} catch (Exception e) {
				childFare2 = childFare0[1].trim();
			}
			float ChildFare1 = Float.parseFloat(childFare2);
			Totalchildfare = Child * ChildFare1;
		} catch (Exception e1) {
			Totalchildfare = 0.00f;
		}
		float Totalinfantfare;
		try {
			String infantFare = pj.getInfantFare().getText();
			String[] infantFare0 = infantFare.split(" ");
			String infantFare2 = infantFare0[1].trim();
			float infantFare1 = Float.parseFloat(infantFare2);
			Totalinfantfare = Infant * infantFare1;
		} catch (Throwable e) {

			Totalinfantfare = 0;
		}
		Float TotalEvalFare = Totaladultfare + Totalchildfare + Totalinfantfare;
		String TotalEvalFare1 = String.valueOf(TotalEvalFare);
		System.out.println("Calculated Total Fare = " + TotalEvalFare);
		String TotalEvalFare2 = pj.getTotalEvalFare().getText().substring(3).replace(",", "").trim();
		System.out.println("Tool Total Eval fare = " + TotalEvalFare2);
		excellwrite(sheetnum, rownum, cellnum, TotalEvalFare1);

	}

	public static void cntlAllDel() throws Throwable {

		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_A);
		r.keyPress(KeyEvent.VK_DELETE);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_A);
		r.keyRelease(KeyEvent.VK_DELETE);

	}

	// 2 maximize

	public static void maximum() {

		driver.manage().window().maximize();
	}

	// 3

	public static void gett() throws Throwable, IOException {
		// driver.get(url);

		Properties properties = loadConfigProperties();
		driver.get(properties.getProperty("url"));

	}

	public static void gett2() throws Throwable, IOException {
		// driver.get(url);

		Properties properties = loadConfigProperties();
		driver.get(properties.getProperty("url2"));

	}

	// 5
	public static void getcurrenturll() {

		System.out.println(driver.getCurrentUrl());
	}

	// 6
	public static void sendkey(WebElement ele, String value) {

		WebDriverWait wait = new WebDriverWait(driver, 15);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
		try {
			ele.sendKeys(value);
		} catch (Exception e) {
			javascriptsendkeys(ele, value);
		}
	}

	// 7

	public static void clicks(WebElement ele) {

		WebDriverWait wait = new WebDriverWait(driver, 20);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
		try {
			ele.click();
		} catch (Exception e) {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click()", ele);
		}
	}

	// 8
	public static void gettextt(WebElement ele) {

		String text = ele.getText();
		System.out.println(text);
	}

	// 9

	public static void getAttributevalue(WebElement ele) {

		String attribute = ele.getAttribute("value");
		System.err.println(attribute);

	}

	// 10
	public static void movetoelements(WebElement ref) {

		Actions a = new Actions(driver);

		a.moveToElement(ref).perform();

	}
	
	public static void jsDoubleClick(WebElement element) {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
	    js.executeScript(
	        "var evt = new MouseEvent('dblclick', {bubbles:true, cancelable:true}); arguments[0].dispatchEvent(evt);",
	        element
	    );
	}


	// 11

	public static void draganddrops(WebElement ref1, WebElement ref2) {

		Actions a = new Actions(driver);

		a.dragAndDrop(ref1, ref2).perform();
	}

	// 12

	public static void doubleclicks(WebElement ref) {
		Actions a = new Actions(driver);
		a.doubleClick(ref).perform();

	}
	// 13

	public static void contextclicks(WebElement ref) {
		Actions a = new Actions(driver);

		a.contextClick(ref).perform();

	}

	// 14
	public static void sendkeyy(WebElement ref, String value) {
		Actions a = new Actions(driver);

		a.sendKeys(ref, value).perform();
	}

	// 15
	public static void actionclick(WebElement ref) {

		Actions a = new Actions(driver);
		a.click(ref).perform();
	}

	// 16
	public static void Enter() throws AWTException {
		Actions a = new Actions(driver);
		a.sendKeys(Keys.ENTER).perform();

	}

	// 17
	public static void RobotEnter() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);

	}

	// 17
	public static void Tab() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);

	}

	// 17
	public static void Esc() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_ESCAPE);
		r.keyRelease(KeyEvent.VK_ESCAPE);

	}

	// 18
	public static void down() throws AWTException {
		Actions a = new Actions(driver);
		a.sendKeys(Keys.ARROW_DOWN).perform();

	}

	// 18
	public static void backspace() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_BACK_SPACE);
		r.keyRelease(KeyEvent.VK_BACK_SPACE);
	}

	public static void controlAll() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_A);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_A);
	}

	public static void two() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_2);
		r.keyRelease(KeyEvent.VK_2);
	}

	// 18
	public static void left() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_LEFT);
		r.keyRelease(KeyEvent.VK_LEFT);
	}

	// 18
	public static void right() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_RIGHT);
		r.keyRelease(KeyEvent.VK_RIGHT);
	}

	// 19
	public static void UP() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_UP);
		r.keyRelease(KeyEvent.VK_UP);
	}

	// 21
	public static void acceptt() {
		Alert a = driver.switchTo().alert();
		a.accept();

	}

	// 22
	public static void dismisss() {
		Alert a = driver.switchTo().alert();
		a.dismiss();

	}

	// 23
	public static void gettextalert() {

		Alert a = driver.switchTo().alert();
		a.getText();

	}

	// 24
	public static void sendkeysalert(String ref) {

		Alert a = driver.switchTo().alert();
		a.sendKeys(ref);
	}

	// 25
	public static void screenshots(String name) throws IOException {

		TakesScreenshot tk = (TakesScreenshot) driver;
		File src = tk.getScreenshotAs(OutputType.FILE);
		File f = new File(System.getProperty("user.dir") + "\\DataValidationScreenshot\\" + name + ".jpg");
		FileUtils.copyFile(src, f);
	}

	// 26
	public static void Passscreenshots(String name) throws IOException {

		TakesScreenshot tk = (TakesScreenshot) driver;
		File src = tk.getScreenshotAs(OutputType.FILE);
		File f = new File(System.getProperty("user.dir") + "\\PassScreenshot\\" + name + ".jpg");
		FileUtils.copyFile(src, f);
	}

	// 27
	public static void Failedscreenshots(String name) throws IOException {

		TakesScreenshot tk = (TakesScreenshot) driver;
		File src = tk.getScreenshotAs(OutputType.FILE);
		File f = new File(System.getProperty("user.dir") + "\\Failedscreenshots\\" + name + ".jpg");
		FileUtils.copyFile(src, f);
	}
	// 26

	public static void javascriptscrolltop(WebElement ref) {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)", ref);

	}
	// 27

	public static void javascriptscrolldown(WebElement ref) {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(false)", ref);

	}
	// 28

	public static void javascriptclick(WebElement ref) {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", ref);

	}
	// 29

	public static void javascriptsendkeys(WebElement ref, String text) {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].setAttribute('value','" + text + "')", ref);

	}
	// 30

	public static void frameswitchid(String id) {

		driver.switchTo().frame(id);

	}

	// 31

	public static void frameswitchname(String name) {

		driver.switchTo().frame(name);

	}
	// 32

	public static void frameswitch(WebElement ref) {

		driver.switchTo().frame(ref);

	}

	// 33

	public static void frameswitchindex(int index) {
		driver.switchTo().frame(index);

	}

	// 34
	public static void windowshandlingUrl(String url) {
		driver.switchTo().window(url);
	}

	// 35
	public static void windowshandlingTitle(String Title) {
		driver.switchTo().window(Title);
	}

	// 36
	public static void windowshandlingId(String windowId) {
		driver.switchTo().window(windowId);
	}

	// 37
	public static void windowhandlingcodeid() {
		String windowHandle = driver.getWindowHandle();
		System.out.println(windowHandle);

	}

	// 38

	public static void windowhandlingallId() {

		Set<String> windowHandles = driver.getWindowHandles();

		for (String x : windowHandles) {
			System.out.println(x);
		}

	}

	// 40
	public static void dropdownselectbyvalue(WebElement ref, String value) {

		Select s = new Select(ref);

		s.selectByValue(value);

	}

	// 41
	public static void dropdownselectbyvisibletext(WebElement ref, String value) {

		Select s = new Select(ref);

		s.selectByValue(value);

	}

	// 42
	public static void dropdownselectbyindex(WebElement ref, int index) {

		Select s = new Select(ref);

		s.selectByIndex(index);

	}

	// 43
	public static void dropdownismultiple(WebElement ref) {

		Select s = new Select(ref);

		boolean multiple = s.isMultiple();
		System.out.println(multiple);

	}

	// 44
	public static void dropdowngetoptions(WebElement ref) {

		Select s = new Select(ref);

		List<WebElement> options = s.getOptions();
		for (int i = 0; i < options.size(); i++) {

			WebElement c = options.get(i);
			String text = c.getText();
			System.out.println(text);
		}

	}
	// 45

	public static void dropdowngetallselectedoptions(WebElement ref) {

		Select s = new Select(ref);

		List<WebElement> all = s.getAllSelectedOptions();

		for (int i = 0; i < all.size(); i++) {
			WebElement web = all.get(i);
			String text = web.getText();
			System.out.println(text);

		}
	}
	// 46

	public static void dropdowngetfirstselectedoptions(WebElement ref) {

		Select s = new Select(ref);
		WebElement first = s.getFirstSelectedOption();
		String text = first.getText();
		System.out.println(text);

	}
	// 47

	public static void dropdowndeselectbyindex(WebElement ref, int index) {

		Select s = new Select(ref);

		s.deselectByIndex(index);
	}

	// 48

	public static void dropdowndeselectbyvalue(WebElement ref, String value) {

		Select s = new Select(ref);
		s.deselectByValue(value);
	}

	// 49

	public static void dropdowndeselectbyvisibletext(WebElement ref, String value) {

		Select s = new Select(ref);
		s.deselectByVisibleText(value);

	}

	// 50
	public static void dropdownDeselectAll(WebElement ref) {

		Select s = new Select(ref);
		s.deselectAll();
	}

	// 51
	public static void staticwait(long value) throws InterruptedException {
		Thread.sleep(value);

	}

	// 52

	public static void implicitwaits() {
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);

	}

	public static void clear(WebElement ref) {
		ref.clear();
	}

	public static void mousecurserWait() throws Throwable {
		Thread.sleep(1000);
		WebDriverWait wait = new WebDriverWait(driver, 200);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		wait.until(ExpectedConditions
				.not(ExpectedConditions.attributeContains(By.cssSelector("body"), "style", "cursor: wait")));
		wait.until(ExpectedConditions
				.not(ExpectedConditions.attributeContains(By.cssSelector("body"), "style", "cursor: progress")));
		Thread.sleep(1000);
	}

	// 54
	public static void javascriptgetAttribute(WebElement ref) {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		Object o = js.executeScript("returnarguments[0].getAttribute('value')", ref);
		// String s =(String)o;

		String string = String.valueOf(o);
		System.out.println(string);
	}

	// 55
	public static void javascrpithighlight(WebElement ref) {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript(
				"arguments[0].setAttribute('style',font-size:30px;text-align:left;background:red;border:10px solid green')",
				ref);

	}

	// 56
	public static void closee() {
		driver.close();
	}

	// 57
	public static void quite() {

		driver.quit();
	}

	// 58

	public static String getdataxlsheet(int sheetnum, int rownumber, int cellnumber) throws Throwable {

		File f = new File(System.getProperty("user.dir") + "\\src\\test\\resources\\Test_data\\credentialss.xlsx");
		FileInputStream fin = new FileInputStream(f);
		Workbook w = new XSSFWorkbook(fin);
		Sheet sheet = w.getSheetAt(sheetnum);
		Row row = sheet.getRow(rownumber);
		Cell cell = row.getCell(cellnumber);
		Thread.sleep(1000);
		int cellType = cell.getCellType();
		String value = "";
		if (cellType == 1) {
			value = cell.getStringCellValue();
		} else if (DateUtil.isCellDateFormatted(cell)) {
			Date dat = cell.getDateCellValue();
			SimpleDateFormat sim = new SimpleDateFormat("dd mmm yyyy");
			value = sim.format(dat);
		} else {
			double num = cell.getNumericCellValue();
			long l = (long) num;
			value = String.valueOf(l);
		}
		return value;
	}

	// 64

	public static void editxlsheet(String content, String setcontent) throws IOException {

		File f = new File(System.getProperty("user.dir") + "\\src\\test\\resources\\test data\\rear.xlsx");
		FileInputStream fin = new FileInputStream(f);
		Workbook w = new XSSFWorkbook(fin);
		Sheet sheet = w.getSheetAt(0);
		for (int i = 0; i < sheet.getPhysicalNumberOfRows(); i++) {
			Row row = sheet.getRow(i);
			for (int j = 0; j < row.getPhysicalNumberOfCells(); j++) {
				Cell cell = row.getCell(j);
				int cellType = cell.getCellType();
				if (cellType == 1) {
					String value = cell.getStringCellValue();
					if (value.contains(setcontent)) {
						cell.setCellValue(setcontent);
						FileOutputStream fil = new FileOutputStream(f);
						w.write(fil);
						System.out.println();
					}
				}
			}
		}
	}

	// 65
	public static void ActionsEnter() {
		Actions a = new Actions(driver);
		a.keyDown(Keys.ENTER).perform();
		a.keyUp(Keys.ENTER).perform();

	}

	// 66
	public static void ActionsTab() {
		Actions a = new Actions(driver);
		a.keyDown(Keys.TAB).perform();
		a.keyUp(Keys.TAB).perform();

	}

	// 67
	public static void ActionsDown() {
		Actions a = new Actions(driver);
		a.keyDown(Keys.DOWN).perform();
		a.keyUp(Keys.DOWN).perform();
	}

	// 68
	public static void ActionsUP() {

		Actions a = new Actions(driver);
		a.keyDown(Keys.UP).perform();
		a.keyUp(Keys.UP).perform();

	}

	// 69
	public static void excellwrite(int sheetnum, int rownum, int cellnum, String value) throws Throwable {

		File f = new File(System.getProperty("user.dir") + "\\src\\test\\resources\\Test_data\\testcase.xlsx");
		FileInputStream fin = new FileInputStream(f);
		Workbook w = new XSSFWorkbook(fin);
		Sheet sheet = w.getSheetAt(sheetnum);
		Row row = sheet.getRow(rownum);
		Cell cell = row.getCell(cellnum);
		cell.setCellValue(value);
		FileOutputStream filll = new FileOutputStream(f);
		w.write(filll);
		Thread.sleep(4000);
	}

	// 70
	public static void datepicking(String years, String months, String dates) throws Throwable {

		WebElement year = driver.findElement(By.xpath("//div//select[contains(@class, 'ui-datepicker-year')]"));
		Select s = new Select(year);
		s.selectByVisibleText(years);
		Thread.sleep(500);
		WebElement month = driver.findElement(By.xpath("//div//select[contains(@class, 'ui-datepicker-month')]"));
		Select se = new Select(month);
		Thread.sleep(1000);
		se.selectByVisibleText(months);
		// List<WebElement> alldates =
		// driver.findElements(By.xpath("//table//tr//td//a"));
		List<WebElement> alldates = driver
				.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tr//td//a"));
		for (int i = 0; i < alldates.size(); i++) {
			WebElement web = alldates.get(i);
			String txt = web.getText().trim();
			if (txt.equals(dates)) {
				// alldates.get(i).click();
				WebElement datee = alldates.get(i);
				javascriptclick(datee);
				break;
			}

		}
	}

	// 70
	public static void datepicking1(String years, String months, String dates) throws Throwable {

		// WebElement year =
		// driver.findElement(By.xpath("//div//div//select[@class='ui-datepicker-year
		// visually-hidden']"));

		PojoConferenceRequest pc = new PojoConferenceRequest();
		Select s = new Select(pc.getDatepickingyear());
		s.selectByVisibleText(years);
		// WebElement month =
		// driver.findElement(By.xpath("//div//div//div//select[@class='ui-datepicker-month
		// visually-hidden']"));
		Select se = new Select(pc.getDatepickingmonth());
		Thread.sleep(300);
		se.selectByVisibleText(months);
		// List<WebElement> alldates =
		// driver.findElements(By.xpath("//table//tr//td//a"));
		List<WebElement> alldates = driver
				.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tr//td//a"));
		for (int i = 0; i < alldates.size(); i++) {
			WebElement web = alldates.get(i);
			String txt = web.getText().trim();
			if (txt.equals(dates)) {
				// alldates.get(i).click();
				WebElement datee = alldates.get(i);
				javascriptclick(datee);
				break;
			}

		}
	}

	//// 70
	public static void datepicking2(String years, String months, String dates) throws InterruptedException {

		WebElement year = driver.findElement(By.xpath("//div//div//select[@class='ui-datepicker-year']"));
		Select s = new Select(year);
		s.selectByVisibleText(years);

		WebElement month = driver.findElement(By.xpath("//div//div//select[@class='ui-datepicker-month']"));
		Select se = new Select(month);
		se.selectByVisibleText(months);

		List<WebElement> alldates = driver
				.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tr//td//a"));

		for (int i = 0; i < alldates.size(); i++) {

			WebElement web = alldates.get(i);
			String txt = web.getText().trim();

			if (txt.equals(dates)) {
				clicks(web);
				break;
			}

		}

	}

	// 71

	public static void webdriverwaitalert() throws Throwable {
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Thread.sleep(1000);
		WebDriverWait wait = new WebDriverWait(driver, 120);
		wait.until(ExpectedConditions.alertIsPresent());
		Alert alert = driver.switchTo().alert();
		Thread.sleep(1000);
		alert.accept();

	}

	public static void webdriverwaitalertDismiss() {
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.alertIsPresent());
		Alert alert = driver.switchTo().alert();
		alert.dismiss();

	}

	public static void webdriverwaitalert2() throws Throwable {
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Thread.sleep(1000);
		WebDriverWait wait = new WebDriverWait(driver, 40);
		wait.until(ExpectedConditions.alertIsPresent());
		Alert alert = driver.switchTo().alert();
		Thread.sleep(1000);
		alert.accept();

	}

	// 72

	public static String getdata2xlsheet(int sheetnum, int rownumber, int cellnumber) throws IOException {

		File f = new File(System.getProperty("user.dir") + "\\src\\test\\resources\\Test_data\\testcase.xlsx");
		// File f = new
		// File("C:\\Users\\INFINITI\\eclipse-workspace\\GrmGol\\src\\test\\resources\\Test_data\\credentialss.xlsx");
		FileInputStream fin = new FileInputStream(f);
		Workbook w = new XSSFWorkbook(fin);
		Sheet sheet = w.getSheetAt(sheetnum);
		Row row = sheet.getRow(rownumber);
		Cell cell = row.getCell(cellnumber);
		int cellType = cell.getCellType();
		String value = "";
		if (cellType == 1) {
			value = cell.getStringCellValue();
		} else if (DateUtil.isCellDateFormatted(cell)) {
			Date dat = cell.getDateCellValue();
			SimpleDateFormat sim = new SimpleDateFormat("dd mmm yyyy");
			value = sim.format(dat);
		} else {
			double num = cell.getNumericCellValue();
			long l = (long) num;
			value = String.valueOf(l);
		}
		return value;
	}

	// 73

	public static void logout() {

		WebElement logout = driver.findElement(By.xpath("//div//div//div//a[@class='logout']"));
		javascriptclick(logout);

	}

	// 70
	public static void passengerdatepicking(String years, String months, String dates) {

		WebElement year = driver.findElement(By.xpath("//div//div//div//select[@class='ui-datepicker-year']"));
		Select s = new Select(year);
		s.selectByVisibleText(years);

		WebElement month = driver.findElement(By.xpath("//div//div//div//select[@class='ui-datepicker-month']"));
		Select se = new Select(month);
		se.selectByVisibleText(months);

		List<WebElement> alldates = driver.findElements(
				By.xpath("//table[@class='ui-datepicker-calendar']//tr//td//a[@class='ui-state-default']"));

		for (int i = 0; i < alldates.size(); i++) {

			WebElement web = alldates.get(i);
			String txt = web.getText().trim();

			if (txt.equals(dates)) {
				WebElement w = alldates.get(i);
				javascriptclick(w);
				break;
			}

		}
	}

	public static void serieschangeflightOW() throws Throwable {

		List<WebElement> allFlights = driver.findElements(
				By.xpath("//table[contains(@class,'table mar-none text-center new-series-list')]//tr//td[2]"));
		for (int i = 1; i < allFlights.size(); i++) {
			WebElement flightcode = allFlights.get(i);
			String flightcode1 = flightcode.getText().trim();
			if (!flightcode1.contains("AR")) {
				int j = i + 1;
				WebElement editgroup = driver
						.findElement(By.xpath("(//table//td//a[contains(@onclick,'editSeriesDetai')])[" + j + "]"));
				Thread.sleep(500);
				clicks(editgroup);
				Thread.sleep(2000);
				WebElement changeflight = driver.findElement(By.xpath("(//a//u[text()='Change flight '])[2]"));
				clicks(changeflight);
				mousecurserWait();
				Thread.sleep(2000);
				WebElement flight1 = driver.findElement(By.xpath(
						"((//div[contains(@id,'columnMainDivIdEdit')])[1]//div[contains(@class,'searching-flights-panel')])[1]"));
				clicks(flight1);
				mousecurserWait();
				Thread.sleep(1000);
				try
				{
				WebElement flight2 = driver.findElement(By.xpath(
						"((//div[contains(@id,'columnMainDivIdEdit')])[2]//div[contains(@class,'searching-flights-panel')])[1]"));
				clicks(flight2);
				}
				catch (Exception e) {
					// TODO: handle exception
					System.out.println("This is Oneway requets");
				}
				mousecurserWait();
				WebElement savebtn = driver.findElement(By.xpath("//input[@value='Save details']"));
				clicks(savebtn);
				mousecurserWait();
				Thread.sleep(1000);
				WebElement okbtn = driver.findElement(By.xpath("//button[text()='Ok']"));
				clicks(okbtn);
				Thread.sleep(1000);
				break;

			}

		}

	}
	
	public static void serieschangeflightRetrun() throws Throwable {

		List<WebElement> allFlights = driver.findElements(
				By.xpath("//table[contains(@class,'table mar-none text-center new-series-list')]//tr//td[3]"));
		for (int i = 1; i < allFlights.size(); i++) {
			WebElement flightcode = allFlights.get(i);
			String flightcode1 = flightcode.getText().trim();
			if (!flightcode1.contains("AR")) {
				int j = i + 1;
				WebElement editgroup = driver
						.findElement(By.xpath("(//table//td//a[contains(@onclick,'editSeriesDetai')])[" + j + "]"));
				Thread.sleep(500);
				clicks(editgroup);
				Thread.sleep(2000);
				WebElement changeflight = driver.findElement(By.xpath("(//a//u[text()='Change flight '])[2]"));
				clicks(changeflight);
				mousecurserWait();
				Thread.sleep(2000);
				WebElement flight1 = driver.findElement(By.xpath(
						"((//div[contains(@id,'columnMainDivIdEdit')])[1]//div[contains(@class,'searching-flights-panel')])[1]"));
				clicks(flight1);
				mousecurserWait();
				Thread.sleep(1000);
				WebElement flight2 = driver.findElement(By.xpath(
						"((//div[contains(@id,'columnMainDivIdEdit')])[2]//div[contains(@class,'searching-flights-panel')])[1]"));
				clicks(flight2);
				mousecurserWait();
				WebElement savebtn = driver.findElement(By.xpath("//input[@value='Save details']"));
				clicks(savebtn);
				mousecurserWait();
				Thread.sleep(1000);
				WebElement okbtn = driver.findElement(By.xpath("//button[text()='Ok']"));
				clicks(okbtn);
				Thread.sleep(1000);
				break;

			}

		}

	}
	
	
	
	public static void SeriesSeatNotavailableOW() throws Throwable
	{
		
		WebElement AlertContent = driver.findElement(By.xpath("//p[contains(@id,'setInfoMessageError')]"));
		String text = AlertContent.getText().trim();
		String group = text.split(" ")[text.split(" ").length - 1].split("-")[0];
		System.out.println(group);
		WebElement OK = driver.findElement(By.xpath("(//button[contains(text(),'Ok')])[2]"));
		clicks(OK);
		
		List<WebElement> Groups = driver.findElements(By.xpath("//td[contains(text(),' Group')]"));
		int Groupsize = Groups.size();
		for(int i=0;i<Groupsize;i++)
			
		{
			String CurrentGroup = Groups.get(i).getText().trim();
			CurrentGroup = CurrentGroup.replaceAll("\\s+", "");
			System.out.println(CurrentGroup);
			if(group.equalsIgnoreCase(CurrentGroup))
			{
				int j=i+1;
				WebElement editgroup = driver
						.findElement(By.xpath("(//table//td//a[contains(@onclick,'editSeriesDetai')])[" + j + "]"));
				Thread.sleep(500);
				clicks(editgroup);
				Thread.sleep(2000);
				WebElement Calender = driver.findElement(By.xpath("(//input[contains(@id,'travelDateDisplayEdit')])[2]"));
				clicks(Calender);
				datepicks(getdataxlsheet(0, 7, 11));
				WebElement changeflight = driver.findElement(By.xpath("(//a//u[text()='Change flight '])[2]"));
				clicks(changeflight);
				mousecurserWait();
				Thread.sleep(2000);
				
				
				
				
				
				WebElement flight1 = driver.findElement(By.xpath(
						"((//div[contains(@id,'columnMainDivIdEdit')])[1]//div[contains(@class,'searching-flights-panel')])[1]"));
				clicks(flight1);
				mousecurserWait();
				Thread.sleep(1000);
				mousecurserWait();
				WebElement savebtn = driver.findElement(By.xpath("//input[@value='Save details']"));
				clicks(savebtn);
				mousecurserWait();
				Thread.sleep(1000);
				WebElement okbtn = driver.findElement(By.xpath("//button[text()='Ok']"));
				clicks(okbtn);
				Thread.sleep(1000);
				WebElement submitbtn = driver.findElement(By.xpath("//input[@value='Submit']"));
				javascriptscrolldown(submitbtn);
				
				javascriptclick(submitbtn);
				Thread.sleep(1000);
				break;
				
			}
		}

		
		
	}
	

	public static void seriesNoflightDelectio2() throws Throwable {

		List<WebElement> allFlights = driver
				.findElements(By.xpath("//table[@class='table mar-none text-center new-series-list']//tr//td[3]"));
		for (int i = 1; i < allFlights.size(); i++) {
			WebElement flightcode = allFlights.get(i);
			String flightcode1 = flightcode.getText().trim();
			if (!flightcode1.contains("6E")) {
				int j = i + 1;
				WebElement delectiongroup = driver.findElement(
						By.xpath("(//table//td//a[contains(@onclick,'deleteSeriesGroupDetai')])[" + j + "]"));
				Thread.sleep(500);
				javascriptclick(delectiongroup);
				webdriverwaitalert2();
				mousecurserWait();
				break;

			}

		}

	}

	public static void AdhocOWFareOverride(WebElement ref) throws Throwable {

		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.elementToBeClickable(ref));
		Thread.sleep(1000);
		doubleclicks(ref);
		WebElement fareincreasebtn = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//div//div[contains(@id,'displacementFareEdit')])[3]//div[1]")));
		Thread.sleep(2000);
		for (int i = 0; i < 10; i++) {
			clicks(fareincreasebtn);
			Thread.sleep(100);
		}
		WebElement remarks = driver.findElement(By.xpath("//textarea[@name='displacementFareRemarks']"));
		sendkey(remarks, "Nill");
		Thread.sleep(1000);
		WebElement submitbtn = driver.findElement(By.xpath("//div[@id='fareEditSubmit']"));
		javascriptclick(submitbtn);
		Thread.sleep(1000);
		WebElement yesbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Yes']")));
		javascriptclick(yesbtn);
		WebElement okbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='OK']")));
		javascriptclick(okbtn);
	}

	public static void SeriesFareOverride(WebElement ref) throws Throwable {

		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.elementToBeClickable(ref));
		Thread.sleep(1000);
		doubleclicks(ref);
		WebElement fareincreasebtn = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//div//div[contains(@id,'displacementFareEdit')])[3]//div[1]")));
		Thread.sleep(2000);
		for (int i = 0; i < 10; i++) {
			clicks(fareincreasebtn);
			Thread.sleep(100);
		}
		WebElement remarks = driver.findElement(By.xpath("//textarea[@name='displacementFareRemarks']"));
		sendkey(remarks, "Nill");
		Thread.sleep(1000);
		WebElement submitbtn = driver.findElement(By.xpath("(//button//span[text()='Submit'])[5]"));
		javascriptclick(submitbtn);
		Thread.sleep(1000);
		WebElement yesbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Yes']")));
		javascriptclick(yesbtn);
		WebElement okbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='OK']")));
		javascriptclick(okbtn);
	}

	public static void SeriesRTFareOverrideOnward(WebElement ref) throws Throwable {

		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.elementToBeClickable(ref));
		Thread.sleep(1000);
		doubleclicks(ref);
		WebElement fareincreasebtn = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//div//div[contains(@id,'displacementFareEdit')])[3]//div[1]")));
		Thread.sleep(2000);
		for (int i = 0; i < 10; i++) {
			clicks(fareincreasebtn);
			Thread.sleep(100);
		}
		WebElement remarks = driver.findElement(By.xpath("//textarea[@name='displacementFareRemarks']"));
		sendkey(remarks, "Nill");
		Thread.sleep(1000);
		WebElement submitbtn = driver.findElement(By.xpath("(//button//span[text()='Submit'])[7]"));
		javascriptclick(submitbtn);
		Thread.sleep(1000);
		WebElement yesbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Yes']")));
		javascriptclick(yesbtn);
		WebElement okbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='OK']")));
		javascriptclick(okbtn);
	}

	public static void SeriesRTFareOverrideReturn(WebElement ref) throws Throwable {

		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.elementToBeClickable(ref));
		Thread.sleep(1000);
		doubleclicks(ref);
		WebElement fareincreasebtn = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//div//div[contains(@id,'displacementFareEdit')])[3]//div[1]")));
		Thread.sleep(2000);
		for (int i = 0; i < 10; i++) {
			clicks(fareincreasebtn);
			Thread.sleep(100);
		}
		WebElement remarks = driver.findElement(By.xpath("//textarea[@name='displacementFareRemarks']"));
		sendkey(remarks, "Nill");
		Thread.sleep(1000);
		WebElement submitbtn = driver.findElement(By.xpath("(//button//span[text()='Submit'])[13]"));
		javascriptclick(submitbtn);
		Thread.sleep(1000);
		WebElement yesbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Yes']")));
		javascriptclick(yesbtn);
		WebElement okbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='OK']")));
		javascriptclick(okbtn);
	}

	public static void datepicks(String ref) throws Throwable {

		LocalDate currentDate = LocalDate.now();
		LocalDate futureDate = currentDate.plusDays(Integer.valueOf(ref));
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");
		String formattedDate = futureDate.format(formatter).trim();
		String[] split = formattedDate.split(" ");
		String day = split[0];
		String month = split[1];
		String year = split[2];
		Thread.sleep(500);
		WebElement year1 = driver.findElement(By.xpath("//div//select[contains(@class, 'ui-datepicker-year')]"));
		Select s = new Select(year1);
		s.selectByVisibleText(year);
		Thread.sleep(500);
		WebElement month1 = driver.findElement(By.xpath("//div//select[contains(@class, 'ui-datepicker-month')]"));
		Select se = new Select(month1);
		Thread.sleep(500);
		se.selectByVisibleText(month);
		Thread.sleep(500);
		WebElement date = driver
				.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//tr//td//a[text()=" + day + "]"));
		Thread.sleep(500);
		clicks(date);
	}

	public static void datepicksmodify(String datee) throws Throwable {

		LocalDate currentDate = LocalDate.now();
		LocalDate futureDate = currentDate.plusDays(Integer.valueOf(datee));
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");
		String formattedDate = futureDate.format(formatter).trim();
		String[] split = formattedDate.split(" ");
		String day = split[0];
		String month = split[1];
		String year = split[2];
		Thread.sleep(500);
		WebElement year1 = driver.findElement(By.xpath("//div//select[contains(@class, 'ui-datepicker-year')]"));
		Select s = new Select(year1);
		s.selectByVisibleText(year);
		Thread.sleep(500);
		WebElement month1 = driver.findElement(By.xpath("//div//select[contains(@class, 'ui-datepicker-month')]"));
		Select se = new Select(month1);
		Thread.sleep(500);
		se.selectByVisibleText(month);
		Thread.sleep(500);
		WebElement date = driver
				.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//tr//td//a[text()=" + day + "]"));
		Thread.sleep(500);
		clicks(date);
	}

	public static void datepicks2(String RD) throws Throwable {

		LocalDate currentDate = LocalDate.now();
		LocalDate futureDate = currentDate.plusDays(Integer.valueOf(RD));
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");
		String formattedDate = futureDate.format(formatter).trim();
		String[] split = formattedDate.split(" ");
		String day = split[0];
		String month = split[1];
		String year = split[2];
		WebElement year1 = driver.findElement(By.xpath("//div//select[contains(@class, 'ui-datepicker-year')]"));
		Select s = new Select(year1);
		s.selectByVisibleText(year);
		Thread.sleep(500);
		WebElement month1 = driver.findElement(By.xpath("//div//select[contains(@class, 'ui-datepicker-month')]"));
		Select se = new Select(month1);
		Thread.sleep(500);
		se.selectByVisibleText(month);
		Thread.sleep(500);
		WebElement date = driver
				.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//tr//td//a[text()=" + day + "]"));
		clicks(date);
	}

	public static void datepicks2Modify( String Returndate) throws Throwable {

		LocalDate currentDate = LocalDate.now();
		LocalDate futureDate = currentDate.plusDays(Integer.valueOf(Returndate));
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");
		String formattedDate = futureDate.format(formatter).trim();
		String[] split = formattedDate.split(" ");
		String day = split[0];
		String month = split[1];
		String year = split[2];
		WebElement year1 = driver.findElement(By.xpath("//div//select[contains(@class, 'ui-datepicker-year')]"));
		Select s = new Select(year1);
		s.selectByVisibleText(year);
		Thread.sleep(500);
		WebElement month1 = driver.findElement(By.xpath("//div//select[contains(@class, 'ui-datepicker-month')]"));
		Select se = new Select(month1);
		Thread.sleep(500);
		se.selectByVisibleText(month);
		Thread.sleep(500);
		WebElement date = driver
				.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//tr//td//a[text()=" + day + "]"));
		clicks(date);
	}
	
	
	public static void ConferenceGrp2datepicks1() throws Throwable {

		LocalDate currentDate = LocalDate.now();
		LocalDate futureDate = currentDate.plusDays(Integer.valueOf(getdataxlsheet(0, 10, 2)));
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");
		String formattedDate = futureDate.format(formatter).trim();
		String[] split = formattedDate.split(" ");
		String day = split[0];
		String month = split[1];
		String year = split[2];
		WebElement year1 = driver.findElement(By.xpath("//div//select[contains(@class, 'ui-datepicker-year')]"));
		Select s = new Select(year1);
		s.selectByVisibleText(year);
		Thread.sleep(1000);
		WebElement month1 = driver.findElement(By.xpath("//div//select[contains(@class, 'ui-datepicker-month')]"));
		Select se = new Select(month1);
		Thread.sleep(1000);
		se.selectByVisibleText(month);
		WebElement date = driver
				.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//tr//td//a[text()=" + day + "]"));
		clicks(date);
	}

	public static void ConferenceGrp2datepicks2() throws Throwable {

		LocalDate currentDate = LocalDate.now();
		LocalDate futureDate = currentDate.plusDays(Integer.valueOf(getdataxlsheet(0, 10, 3)));
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");
		String formattedDate = futureDate.format(formatter).trim();
		String[] split = formattedDate.split(" ");
		String day = split[0];
		String month = split[1];
		String year = split[2];
		WebElement year1 = driver.findElement(By.xpath("//div//select[contains(@class, 'ui-datepicker-year')]"));
		Select s = new Select(year1);
		s.selectByVisibleText(year);
		Thread.sleep(1000);
		WebElement month1 = driver.findElement(By.xpath("//div//select[contains(@class, 'ui-datepicker-month')]"));
		Select se = new Select(month1);
		Thread.sleep(1000);
		se.selectByVisibleText(month);
		WebElement date = driver
				.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//tr//td//a[text()=" + day + "]"));
		clicks(date);
	}

}
