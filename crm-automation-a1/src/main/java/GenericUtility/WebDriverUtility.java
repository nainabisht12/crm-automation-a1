package GenericUtility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

	WebDriver driver;

	// Used for mouse and keyboard actions
	Actions act;

	// Used for Explicit Wait
	WebDriverWait wait;

	// Constructor - initializes driver, Actions and WebDriverWait
	public WebDriverUtility(WebDriver driver) {
		this.driver = driver;
		act = new Actions(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// Implicit Wait
	public void implicitWait(int seconds) {
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
	}
	
	// ===== Mouse Actions =====
	
	// Mouse Hover on an element
	public void hover(WebElement element) {
		act.moveToElement(element).build().perform();
	}
	
	//right click
	
	public void rightClick(WebElement element)
	{
		act.contextClick(element).build().perform();
	}
	
	
	// Double click
	public void doubleClickOnElement(WebElement element) {
	    act.doubleClick(element).perform();
	}

	// Drag and drop
	public void dragAndDrop(WebElement source, WebElement target) {
	    act.dragAndDrop(source, target).perform();
	}

	// Move slider
	public void moveSliderByOffset(WebElement slider, int xOffset) {
	    act.clickAndHold(slider).moveByOffset(xOffset, 0).release().perform();
	}
	
	
	// Click and hold
	public void clickAndHold(WebElement element)
	{
		act.clickAndHold(element).perform();
	}

	// Switch to frame using index
	public void switchToFrame(int index) {
		driver.switchTo().frame(index);
	}
	
	
	

	// Switch to frame using frame id or name
	public void switchToFrame(String idOrName) {
		driver.switchTo().frame(idOrName);
	}
	
// Switch to frame using WebElement
	public void switchToFrame(WebElement element) {
		driver.switchTo().frame(element);
	}
	
	public void waitAndClick(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
		element.click();
	}

	// Wait until the element is visible
	public void waitForEleToVisibleAndClik(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
		element.click();
	}
	
	
	// ===== Dropdown Methods =====

	// Select dropdown value using index
	public void select(WebElement element, int index) {
		Select sel = new Select(element);
		sel.selectByIndex(index);
	}

	// Select dropdown value using visible text
	public void select(WebElement element, String visibleText) {
		Select sel = new Select(element);
		sel.selectByVisibleText(visibleText);
	}

	// Select dropdown value using value attribute
	public void select(String value, WebElement element) {
		Select sel = new Select(element);
		sel.selectByValue(value);
	}

	// Switch to the window whose title contains the given text
	public void switchToWinByTitle(String partialTitle) {

		Set<String> windowIds = driver.getWindowHandles();

		for (String id : windowIds) {

			driver.switchTo().window(id);

			if (driver.getTitle().contains(partialTitle)) {
				break;
			}
		}
	}

	// Switch to the window whose URL contains the given text
	public void switchToWinByUrl(String partialUrl) {

		Set<String> windowIds = driver.getWindowHandles();

		for (String id : windowIds) {

			driver.switchTo().window(id);

			if (driver.getCurrentUrl().contains(partialUrl)) {
				break;
			}
		}
	}
	
	// ===== Alert Methods =====
	//Accept alert
	public void acceptAlert() {
		driver.switchTo().alert().accept();
	}
		
	//Dismiss Alert
	public void dismissAlert() {
	driver.switchTo().alert().dismiss();
		}
	
	public void waitUntilVisible(WebElement element) {
	    wait.until(ExpectedConditions.visibilityOf(element));
	}
	}
  
