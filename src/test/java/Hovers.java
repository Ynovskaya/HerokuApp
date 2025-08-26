import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;

public class Hovers {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void Hovers() {
        driver.get("https://the-internet.herokuapp.com/hovers");

        SoftAssert softAssert = new SoftAssert();
        Actions actions = new Actions(driver);

        List<WebElement> profiles = driver.findElements(By.cssSelector(".figure"));

        for (int i = 0; i < profiles.size(); i++) {
            WebElement profile = profiles.get(i);

            // Наводим на картинку
            actions.moveToElement(profile).perform();

            // Проверка имени
            WebElement nameElement = profile.findElement(By.tagName("h5"));
            String profileName = nameElement.getText();
            softAssert.assertTrue(profileName.startsWith("name:"), "Имя пользователя не отображается корректно");

            // Клик по ссылке View profile
            WebElement viewProfileLink = profile.findElement(By.tagName("a"));
            viewProfileLink.click();

            // Проверка, что нет 404
            String pageSource = driver.getPageSource();
            softAssert.assertFalse(pageSource.contains("404"), "Ошибка: Страница вернула 404");

            // Возврат на страницу со списком
            driver.navigate().back();

            // Обновляем список, чтобы избежать StaleElementReferenceException
            profiles = driver.findElements(By.cssSelector(".figure"));
        }

        softAssert.assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
    }
}
