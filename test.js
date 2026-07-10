const { Builder, By, until } = require('selenium-webdriver');

async function debugElementInteraction() {
  let driver = await new Builder().forBrowser('chrome').build();

  try {
    await driver.get('http://www.example.com/form-with-submit');

    // Wait for the Submit button using text
    let submitButton = await driver.wait(
      until.elementLocated(By.xpath("//button[text()='Submit']")),
      10000
    );

    // Wait until it is visible and clickable
    await driver.wait(until.elementIsVisible(submitButton), 10000);
    await driver.wait(until.elementIsEnabled(submitButton), 10000);

    await submitButton.click();

    console.log("Submit button clicked successfully");

  } finally {
    await driver.quit();
  }
}

debugElementInteraction();