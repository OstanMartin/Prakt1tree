import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class AllureAttachments {


        private static final Logger logger = LoggerFactory.getLogger(AllureAttachments.class);

        private AllureAttachments() {
            throw new UnsupportedOperationException("Это утилитный класс, нельзя создать экземпляр");
        }

        public static void screenshot(WebDriver driver, String name) {
            try {
                logger.debug("Создание скриншота: {}", name);
                byte[] screenshot = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment(name, new ByteArrayInputStream(screenshot));
                logger.debug("Скриншот успешно создан");
            } catch (Exception e) {
                logger.error("Не удалось создать скриншот: {}", e.getMessage());
                Allure.addAttachment(name, "Не удалось создать скриншот: " + e.getMessage());
            }
        }

        public static void pageSource(WebDriver driver, String name) {
            try {
                logger.debug("Сохранение page source: {}", name);
                String pageSource = driver.getPageSource();
                Allure.addAttachment(name, "text/html",
                        Arrays.toString(pageSource.getBytes(StandardCharsets.UTF_8)), ".html");
                logger.debug("Page source успешно сохранен");
            } catch (Exception e) {
                logger.error("Не удалось сохранить page source: {}", e.getMessage());
                Allure.addAttachment(name, "Не удалось получить page source: " + e.getMessage());
            }
        }

        public static void browserLogs(WebDriver driver, String name) {
            try {
                logger.debug("Сохранение логов браузера: {}", name);
                LogEntries logEntries = driver.manage().logs().get(LogType.BROWSER);
                StringBuilder logs = new StringBuilder();
                logs.append("=== Логи браузера ===\n");

                for (LogEntry entry : logEntries) {
                    logs.append(String.format("[%d] %s: %s\n",
                            entry.getTimestamp(),
                            entry.getLevel(),
                            entry.getMessage()));
                }

                Allure.addAttachment(name, Arrays.toString(logs.toString().getBytes(StandardCharsets.UTF_8)));
                logger.debug("Логи браузера успешно сохранены");
            } catch (Exception e) {
                logger.debug("Логи браузера недоступны: {}", e.getMessage());
                Allure.addAttachment(name, "Логи браузера недоступны: " + e.getMessage());
            }
        }

        public static void attachText(String name, String content) {
            try {
                logger.debug("Сохранение текстового вложения: {}", name);
                Allure.addAttachment(name, Arrays.toString(content.getBytes(StandardCharsets.UTF_8)));
            } catch (Exception e) {
                logger.error("Не удалось сохранить текстовое вложение: {}", e.getMessage());
            }
        }

        @Attachment(value = "{name}", type = "text/plain")
        public static String attachTextAnnotation(String name, String content) {
            return content;
        }
    }
