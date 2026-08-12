package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericUtility.WebDriverUtility;

public class CalendarPage {

    WebDriver driver;
    WebDriverUtility wUtil;

    public CalendarPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wUtil = new WebDriverUtility(driver);
    }

    @FindBy(linkText = "CALENDAR")
    private WebElement calendarTab;

    @FindBy(xpath = "//td[@class='calAddButton']")
    private WebElement addButton;
    
    @FindBy(id = "addcall")
    private WebElement callOption;

    @FindBy(name = "subject")
    private WebElement eventNameTF;

    @FindBy(name = "description")
    private WebElement descriptionTA;

    @FindBy(name = "location")
    private WebElement locationTF;

    @FindBy(name = "date_start")
    private WebElement startDateTF;

    @FindBy(name = "due_date")
    private WebElement dueDateTF;
    
    @FindBy(xpath = "//input[@title='Save [Alt+S]']")
    private WebElement saveBtn;
    
    public void clickCalendarTab() {
        wUtil.waitAndClick(calendarTab);
    }

    public void hoverAndClickCall() {

        wUtil.waitUntilVisible(addButton);
        wUtil.hover(addButton);

        wUtil.waitUntilVisible(callOption);
        wUtil.waitAndClick(callOption);
    }

    public void createCalendarEvent(String eventName,
                                    String description,
                                    String location,
                                    String startDate,
                                    String dueDate) {

        eventNameTF.sendKeys(eventName);
        descriptionTA.sendKeys(description);
        locationTF.sendKeys(location);

        startDateTF.clear();
        startDateTF.sendKeys(startDate);

        dueDateTF.clear();
        dueDateTF.sendKeys(dueDate);

        saveBtn.click();
    }
}