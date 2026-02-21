package pom.DevOps.ParallelTest;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParallelTest {
	WebDriver driver;

	@Test
	@Parameters("browser")
	public void crossBroserTest(String bname) throws MalformedURLException, InterruptedException {
		System.out.println("Remote driver connectivity started");
		if (bname.equals("Chrome")) {
			ChromeOptions options = new ChromeOptions();
			driver = new RemoteWebDriver(new URL("http://localhost:4444"), options);
			System.out.println("Session established with chrome");

		} else if (bname.equals("Firefox")) {
			FirefoxOptions options = new FirefoxOptions();
			driver = new RemoteWebDriver(new URL("http://localhost:4444"), options);
			System.out.println("Session established with Firefox");

		} else if (bname.equals("Edge")) {
			EdgeOptions options = new EdgeOptions();
			driver = new RemoteWebDriver(new URL("http://localhost:4444"), options);
			System.out.println("Session established with Edge");
		}

		System.out.println("Remote driver connectivity completed");
		Thread.sleep(10000);
		driver.get("https://www.amazon.in/");
		Thread.sleep(6000);
		System.out.println("Title: " + driver.getTitle());
		driver.quit();

	}
}
