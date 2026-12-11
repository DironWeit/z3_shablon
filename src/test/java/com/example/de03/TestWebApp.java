package com.example.de03;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestWebApp {

    private final String siteUrl = System.getProperty("siteUrl", "https://test-webapp.nntc.nnov.ru/");
    private final String siteLogin = System.getProperty("siteLogin", "admin");
    private final String sitePassword = System.getProperty("sitePassword", "12345");
    private final boolean isHeadlessMode = Boolean.parseBoolean(System.getProperty("isHeadlessMode", "false"));

    private static int testNum = 0;
    private static WebDriver driver;

    private static StringBuilder log;
    private static StringBuilder report;

    @BeforeAll
    public static void init() {
        String title = "Отчёт по тестированию";
        log = new StringBuilder();
        report = new StringBuilder();

        new File("screenshotes").mkdirs();

        log.append("Тест начался - " + LocalDateTime.now().toString() + "\n");
        report.append("<!DOCTYPE html><html lang=\"ru\"><head><meta charset=\"UTF-8\"><title>\"" + title + "\"</title></head><body>");
        report.append("<h1>" + title + "</h1>");
        report.append("<table border=\"1\">");
        report.append("<tr><td>№</td><td>Название теста</td><td>Результат</td><td>Скриншот успех</td><td>Скриншот ошибка</td></tr>");
    }

    //@BeforeEach
    // 1. Открыть браузер и перейти на стартовую страницу сайта.
    @Test
    @Order(1)
    public void openPage() {
        FirefoxOptions options = new FirefoxOptions();
        if (isHeadlessMode) {
            options.addArguments("-headless");
        }
        driver = new FirefoxDriver(options);
        //driver.manage().window().maximize();
        driver.manage().window().setSize(new Dimension(800, 900));
        driver.get(siteUrl);
    }

    // 6. Заполнить форму обратной связи и проверить, что сообщение успешно отправлено (появилось уведомление).
    @Test
    @Order(2)
    public void testContactFormSuccess() {

        testNum++;
        String testName = "Тест контактной формы (позитивный вариант)";
        String resultText = "";
        boolean testRes = false;

        try {

            log.append("Начали тест \"" + testName + "\" - " + LocalDateTime.now().toString() + "\n");

            try {
                Thread.sleep(228);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            driver.findElement(By.id("nav-form")).click();

            try {
                Thread.sleep(228);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            driver.findElement(By.id("fullName")).sendKeys("Иванов Иван");
            driver.findElement(By.id("email")).sendKeys("ivanov@mail.ru");
            driver.findElement(By.id("phone")).sendKeys("+7-999-888-77-66");
            driver.findElement(By.id("messageText")).sendKeys("Привет, Мир!");
            driver.findElement(By.id("submitBtn")).click();

            try {
                Thread.sleep(228);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            testRes = driver.findElement(By.id("messages")).getText().contains("Успех");

            Thread.sleep(228);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


        try {
            assertTrue(testRes);
        } finally {

            if (testRes) {
                resultText = "<td style=\"color: green;\">Успех</td><td><img width=\"420\" src=\"screenshotes/" + testNum + "-success.png\"></td><td></td>";
                try {
                    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    File destination = new File("screenshotes/" + testNum + "-success.png");
                    Files.copy(screenshot.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else {
                resultText = "<td style=\"color: red;\">Ошибка</td><td></td><td><img width=\"420\" src=\"screenshotes/" + testNum + "-error.png\"></td>";
                try {
                    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    File destination = new File("screenshotes/" + testNum + "-error.png");
                    Files.copy(screenshot.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

            report.append("<tr><td>" + testNum + "</td><td>" + testName + "</td>" + resultText + "</tr>");
            log.append("Закончили тест \"" + testName + "\" - " + LocalDateTime.now().toString() + "\n");
            driver.findElement(By.className("back-link")).click();
        }

    }

    @Test
    @Order(3)
    public void testContactFormError() {
        testNum++;
        String testName = "Тест контактной формы (негативный вариант)";
        String resultText = "";
        boolean testRes = false;

        try {

            log.append("Начали тест \"" + testName + "\" - " + LocalDateTime.now().toString() + "\n");

            try {
                Thread.sleep(228);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            driver.findElement(By.id("nav-form")).click();

            try {
                Thread.sleep(228);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            driver.findElement(By.id("fullName")).sendKeys("Иванов Иван");
            driver.findElement(By.id("email")).sendKeys("ivanov@mail.ru");
            driver.findElement(By.id("phone")).sendKeys("+7999-888-77-66");
            driver.findElement(By.id("messageText")).sendKeys("Привет, Мир!");
            driver.findElement(By.id("submitBtn")).click();

            try {
                Thread.sleep(228);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            testRes = driver.findElement(By.id("messages")).getText().contains("Успех");

            assertFalse(testRes);
        } finally {

            if (testRes) {
                resultText = "<td style=\"color: green;\">Успех</td><td><img width=\"420\" src=\"screenshotes/" + testNum + "-success.png\"></td><td></td>";
                try {
                    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    File destination = new File("screenshotes/" + testNum + "-success.png");
                    Files.copy(screenshot.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else {
                resultText = "<td style=\"color: red;\">Ошибка</td><td></td><td><img width=\"420\" src=\"screenshotes/" + testNum + "-error.png\"></td>";
                try {
                    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    File destination = new File("screenshotes/" + testNum + "-error.png");
                    Files.copy(screenshot.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

            report.append("<tr><td>" + testNum + "</td><td>" + testName + "</td>" + resultText + "</tr>");
            log.append("Закончили тест \"" + testName + "\" - " + LocalDateTime.now().toString() + "\n");
            driver.findElement(By.className("back-link")).click();
        }

    }

    // 2. Проверить наличие ключевых элементов (логотип, меню, кнопка входа).
    @Test
    @Order(4)
    public void testIsLogo() {
        testNum++;
        String testName = "Проверка ключевых элементов (логотип, меню, кнопка входа)";
        String resultText = "";
        boolean testRes = false;

        try {
            log.append("Начали тест \"" + testName + "\" - " + LocalDateTime.now().toString() + "\n");

            boolean logoExists    = driver.findElements(By.id("logo")).size() > 0;
            boolean menuExists    = driver.findElements(By.id("menu")).size() > 0;
            boolean loginExists   = driver.findElements(By.id("login-btn")).size() > 0;

            testRes = logoExists && menuExists && loginExists;

            log.append("Логотип: " + logoExists + ", Меню: " + menuExists + ", Кнопка входа: " + loginExists + "\n");

        } finally {
            if (testRes) {
                resultText = "<td style=\"color: green;\">Успех</td><td><img width=\"420\" src=\"screenshotes/" + testNum + "-success.png\"></td><td></td>";
                try {
                    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    File destintion = new File("screenshotes/" + testNum + "-success.png");
                    Files.copy(screenshot.toPath(), destintion.toPath(), StandardCopyOption.REPLACE_EXISTING);

                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else {
                resultText = "<td style=\"color: red;\">Ошибка</td><td><img width=\"420\" src=\"screenshotes/" + testNum + "-success.png\"></td><td></td>";
                try {
                    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    File destintion = new File("screenshotes/" + testNum + "-success.png");
                    Files.copy(screenshot.toPath(), destintion.toPath(), StandardCopyOption.REPLACE_EXISTING);

                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }
            report.append("<tr><td>" + testNum + "</td><td>" + testName + "</td>" + resultText + "</tr>");
            log.append("Закончили тест \"" + testName + "\" - " + LocalDateTime.now().toString() + "\n");

        }
    }

    // 3. Выполнить вход в систему: ввести корректные логин и пароль.
    @Test
    @Order(5)
    public void testLoginPositive() {
        testNum++;
        String testName = "Проверка входа в аккаунт(Позитив)";
        String resultText = "";
        boolean testRes = false;

        try {
            log.append("Начали тест \"" + testName + "\" - " + LocalDateTime.now().toString() + "\n");

            Thread.sleep(228);

            driver.findElement(By.id("login-btn")).click();

            try {
                Thread.sleep(228);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            driver.findElement(By.id("username")).sendKeys(siteLogin);
            driver.findElement(By.id("password")).sendKeys(sitePassword);
            driver.findElement(By.id("submit-login")).click();
            boolean valide = driver.findElements(By.id("greeting")).size() > 0;

            testRes = valide;

            if (testRes) {
                log.append("Вод под аккаунтом admin успешен!\n");
            } else {
                log.append("Вод под аккаунтом admin НЕ успешен!\n");
            }


        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            if (testRes) {
                resultText = "<td style=\"color: green;\">Успех</td><td><img width=\"420\" src=\"screenshotes/" + testNum + "-success.png\"></td><td></td>";
                try {
                    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    File destintion = new File("screenshotes/" + testNum + "-success.png");
                    Files.copy(screenshot.toPath(), destintion.toPath(), StandardCopyOption.REPLACE_EXISTING);

                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else {
                resultText = "<td style=\"color: red;\">Ошибка</td><td><img width=\"420\" src=\"screenshotes/" + testNum + "-success.png\"></td><td></td>";
                try {
                    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    File destintion = new File("screenshotes/" + testNum + "-success.png");
                    Files.copy(screenshot.toPath(), destintion.toPath(), StandardCopyOption.REPLACE_EXISTING);

                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            report.append("<tr><td>" + testNum + "</td><td>" + testName + "</td>" + resultText + "</tr>");
            log.append("Закончили тест \"" + testName + "\" - " + LocalDateTime.now().toString() + "\n");
            try {
                Thread.sleep(228);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            driver.findElement(By.id("logout-btn")).click();
        }


    }

    @Test
    @Order(6)
    public void testLoginNegative() {
        testNum++;
        String testName = "Проверка входа в аккаунт(негатив)";
        String resultText = "";
        boolean testRes = false;

        try {
            log.append("Начали тест \"" + testName + "\" - " + LocalDateTime.now().toString() + "\n");

            Thread.sleep(228);

            driver.findElement(By.id("login-btn")).click();

            try {
                Thread.sleep(228);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            driver.findElement(By.id("username")).sendKeys(siteLogin);
            driver.findElement(By.id("password")).sendKeys(sitePassword);
            driver.findElement(By.id("submit-login")).click();
            boolean valide = driver.findElements(By.id("greeting")).size() > 0;

            testRes = !valide;

            if (testRes) {
                log.append("Вход под аккаунтом admin НЕ выполнен (ожидаемо)!\n");
            } else {
                log.append("Вход под аккаунтом admin выполнен (НЕ ожидаемо)!\n");
            }

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            if (testRes) {
                resultText = "<td style=\"color: green;\">Успех</td><td><img width=\"420\" src=\"screenshotes/" + testNum + "-success.png\"></td><td></td>";
                try {
                    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    File destintion = new File("screenshotes/" + testNum + "-success.png");
                    Files.copy(screenshot.toPath(), destintion.toPath(), StandardCopyOption.REPLACE_EXISTING);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else {
                resultText = "<td style=\"color: red;\">Ошибка</td><td><img width=\"420\" src=\"screenshotes/" + testNum + "-error.png\"></td><td></td>";
                try {
                    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    File destintion = new File("screenshotes/" + testNum + "-error.png");
                    Files.copy(screenshot.toPath(), destintion.toPath(), StandardCopyOption.REPLACE_EXISTING);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            report.append("<tr><td>" + testNum + "</td><td>" + testName + "</td>" + resultText + "</tr>");
            log.append("Закончили тест \"" + testName + "\" - " + LocalDateTime.now().toString() + "\n");
            //driver.findElement(By.id("logout-btn")).click();
            driver.findElement(By.id("password")).clear();
            driver.findElement(By.id("password")).sendKeys("12345");
            driver.findElement(By.id("submit-login")).click();

            driver.findElement(By.className("logout-btn")).click();

        }
    }

    // 4. Проверить успешность авторизации: наличие кнопки выхода или обращения по имени.
    // Эта проверка есть в 3 тесте


    // 5. Перейти на три страницы сайта, проверяя наличие характерных элементов.


    @Test
    @Order(7)
    public void test3Str(){
        testNum++;
        String testName = "Проверка трех страниц входа";
        String resultText = "";
        boolean testRes = false;

        try {
            log.append("Начали тест \"" + testName + "\" - " + LocalDateTime.now().toString() + "\n");

            Thread.sleep(228);

            driver.findElement(By.id("login-btn")).click();

            try {
                Thread.sleep(228);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            driver.findElement(By.id("username")).sendKeys(siteLogin);
            driver.findElement(By.id("password")).sendKeys(sitePassword);
            driver.findElement(By.id("submit-login")).click();

            driver.findElement(By.linkText("Страница 1")).click();
            boolean valide = driver.findElements(By.id("page1-content")).size() > 0;
            testRes = valide;
            if (testRes) {
                log.append("Вход на первую стр успешен!\n");
            } else {
                log.append("Вход на первую стр НЕ успешен!\n");
            }
            driver.findElement(By.linkText("Вперед на Страницу 2")).click();
            valide = driver.findElements(By.id("page1-content")).size() > 0;
            testRes = valide;
            if (testRes) {
                log.append("Вход на 2 стр успешен!\n");
            } else {
                log.append("Вход на 2 стр НЕ успешен!\n");
            }
            driver.findElement(By.linkText("Вперед на Страницу 3")).click();
            valide = driver.findElements(By.id("page1-content")).size() > 0;
            testRes = valide;
            if (testRes) {
                log.append("Вход на 3 стр успешен!\n");
            } else {
                log.append("Вход на 3 стр НЕ успешен!\n");
            }
            driver.findElement(By.linkText("← На главную")).click();




        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            if (testRes) {
                resultText = "<td style=\"color: green;\">Успех</td><td><img width=\"420\" src=\"screenshotes/" + testNum + "-success.png\"></td><td></td>";
                try {
                    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    File destintion = new File("screenshotes/" + testNum + "-success.png");
                    Files.copy(screenshot.toPath(), destintion.toPath(), StandardCopyOption.REPLACE_EXISTING);

                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else {
                resultText = "<td style=\"color: red;\">Ошибка</td><td><img width=\"420\" src=\"screenshotes/" + testNum + "-success.png\"></td><td></td>";
                try {
                    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    File destintion = new File("screenshotes/" + testNum + "-success.png");
                    Files.copy(screenshot.toPath(), destintion.toPath(), StandardCopyOption.REPLACE_EXISTING);

                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            report.append("<tr><td>" + testNum + "</td><td>" + testName + "</td>" + resultText + "</tr>");
            log.append("Закончили тест \"" + testName + "\" - " + LocalDateTime.now().toString() + "\n");

        }


    }


    //@AfterEach
    @Test
    @Order(20)
    public void closePage() {
        if (driver != null) {
            driver.quit();
        }
    }



    @AfterAll // 7. Завершить работу, корректно закрыв браузер.
    public static void finish() {
        log.append("Тест завершился - " + LocalDateTime.now().toString() + "\n");
        report.append("</table>");
        report.append("</body></html>");

        try (FileWriter writer1 = new FileWriter("report.html", StandardCharsets.UTF_8)) {
            writer1.write(report.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try (FileWriter writer2 = new FileWriter("log.txt", StandardCharsets.UTF_8)) {
            writer2.write(log.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }















}
