import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class Checkboxes {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void checkAddRemoveElements() {
        SoftAssert softAssert = new SoftAssert();

        driver.get("https://the-internet.herokuapp.com/checkboxes");

        // Первый чекбокс
        WebElement checkboxOne = driver.findElement(By.cssSelector("input[type='checkbox']:nth-of-type(1)"));
        softAssert.assertFalse(checkboxOne.isSelected(), "Ошибка: первый чекбокс должен быть не выбран");
        checkboxOne.click();
        softAssert.assertTrue(checkboxOne.isSelected(), "Ошибка: первый чекбокс должен быть выбран после клика");

        // Второй чекбокс
        WebElement checkboxTwo = driver.findElement(By.cssSelector("input[type='checkbox']:nth-of-type(2)"));
        softAssert.assertTrue(checkboxTwo.isSelected(), "Ошибка: второй чекбокс должен быть выбран");
        checkboxTwo.click();
        softAssert.assertFalse(checkboxTwo.isSelected(), "Ошибка: второй чекбокс должен быть снят после клика");

        softAssert.assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
    }
}