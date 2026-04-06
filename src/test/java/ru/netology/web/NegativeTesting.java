package ru.netology.web;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class NegativeTesting {
    private WebDriver driver;

    @BeforeAll
    static void setUpAll() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--headless");
        driver = new ChromeDriver(options);
        driver.get("http://localhost:9999");
    }

    @AfterEach
    void tearDown() {
        driver.quit();
        driver = null;
    }

    //Проверки поля "Имя и Фамилия"

    @Test
    void testNameEmpty() {
        driver.findElement(By.className("button")).click();
        assertTrue(driver.findElement(By.cssSelector("[data-test-id='name']")).getAttribute("class").contains("input_invalid"));
    }

    @Test
    void testNameWithNumbers() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Иванов123");
        driver.findElement(By.className("button")).click();
        assertTrue(driver.findElement(By.cssSelector("[data-test-id='name']")).getAttribute("class").contains("input_invalid"));
    }

    @Test
    void testNameWithLatin() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Ivanov");
        driver.findElement(By.className("button")).click();
        assertTrue(driver.findElement(By.cssSelector("[data-test-id='name']")).getAttribute("class").contains("input_invalid"));
    }

    @Test
    void testNameWithSpecialCharacters() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Иванов!!!");
        driver.findElement(By.className("button")).click();
        assertTrue(driver.findElement(By.cssSelector("[data-test-id='name']")).getAttribute("class").contains("input_invalid"));
    }

    @Test
    void testNameWithOnlySpaces() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("   ");
        driver.findElement(By.className("button")).click();
        assertTrue(driver.findElement(By.cssSelector("[data-test-id='name']")).getAttribute("class").contains("input_invalid"));
    }

    //Проверки поля "Телефон"
    //Перед каждым заполнением телефона, нужно заполнить Имя валидным значением

    @Test
    void testPhoneEmpty() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Иван");
        driver.findElement(By.className("button")).click();
        assertTrue(driver.findElement(By.cssSelector("[data-test-id='phone']")).getAttribute("class").contains("input_invalid"));
    }

    @Test
    void testPhoneWithoutPlus() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Иван");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("00000000000");
        driver.findElement(By.className("button")).click();
        assertTrue(driver.findElement(By.cssSelector("[data-test-id='phone']")).getAttribute("class").contains("input_invalid"));
    }

    @Test
    void testPhoneWithLetters() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Иван");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("абв12345678");
        driver.findElement(By.className("button")).click();
        assertTrue(driver.findElement(By.cssSelector("[data-test-id='phone']")).getAttribute("class").contains("input_invalid"));
    }

    @Test
    void testPhoneTooShort() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Иван");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("+000000");
        driver.findElement(By.className("button")).click();
        assertTrue(driver.findElement(By.cssSelector("[data-test-id='phone']")).getAttribute("class").contains("input_invalid"));
    }

    @Test
    void testPhoneTooLong() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Иван");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("+0000000000000000");
        driver.findElement(By.className("button")).click();
        assertTrue(driver.findElement(By.cssSelector("[data-test-id='phone']")).getAttribute("class").contains("input_invalid"));
    }

    @Test
    void testPhoneWithSpaces() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Иван");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("+0 000 000 00 00");
        driver.findElement(By.className("button")).click();
        assertTrue(driver.findElement(By.cssSelector("[data-test-id='phone']")).getAttribute("class").contains("input_invalid"));
    }

    @Test
    void testPhoneWithSpecialCharacters() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Иван");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("+0(000)000-00-00");
        driver.findElement(By.className("button")).click();
        assertTrue(driver.findElement(By.cssSelector("[data-test-id='phone']")).getAttribute("class").contains("input_invalid"));
    }

    //Тесты для чекбокса
    //Перед проверкой работы чекбокса поля Имя и Телефон должны быть заполнены валидными значениями

    @Test
    void testUncheckedCheckbox() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Иван");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("+12345678910");
        if (driver.findElement(By.cssSelector("[data-test-id='agreement']")).isSelected()) {
            driver.findElement(By.cssSelector("[data-test-id='agreement']")).click();
        }
        driver.findElement(By.className("button")).click();
        assertTrue(driver.findElement(By.cssSelector("[data-test-id='agreement']")).getAttribute("class").contains("input_invalid"));
    }
}
