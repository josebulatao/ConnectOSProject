package io.cucumber.glue;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import static io.cucumber.util.Utilities.formatXpath;

public class Home extends Context {

  String tableElement = io.cucumber.Constants.ConstantElements.TABLE_ELEMENT;
  public WebDriverWait wait = new WebDriverWait(this.getDriver(), Duration.ofSeconds(10));

  public Home(Manager manager) {
    super(manager);
  }

  @Given("an example Home Page step")
  public void exampleHomePageStep() {
    System.out.println("printing shared stash :" + getTestStash().toString());
  }

  @Given("validate list of items")
  public void validateListOfItems(DataTable dataTable) {
    List<String> items = dataTable.asList(String.class);
    for (String item : items) {
      String xpath = formatXpath(tableElement, item);
      WebElement listElement = getDriver().findElement(By.xpath(xpath));
      assert listElement.isDisplayed();
    }
  }

  @And("valid credentials are supplied")
  public void validCredentialsAreSupplied() {
    String username = (String) getTestStash().get("username");
    String password = (String) getTestStash().get("password");

    String authUrl = String.format(io.cucumber.Constants.ConstantElements.LOGIN_URL, username, password);

    getDriver().get(authUrl);
  }

  @Then("Congratulations should be displayed")
  public void congratulationsShouldBeDisplayed() {
    WebElement basicAuthTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(io.cucumber.Constants.ConstantElements.BASIC_AUTH_PAGE_TITLE)));
    WebElement basicAuthMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(io.cucumber.Constants.ConstantElements.BASIC_AUTH_PAGE_DESCRIPTION)));

    Assert.assertTrue(basicAuthTitle.isDisplayed());
    Assert.assertEquals("Congratulations! You must have the proper credentials.", basicAuthMessage.getText());

  }

  @And("click on the {string} link")
  public void clickOnTheSortableDataTablesLink(String linkText) {
    String xpath = formatXpath(tableElement, linkText);
    WebElement linkElement = getDriver().findElement(By.xpath(xpath));
    linkElement.click();
  }

  @Then("^I can see the following data in the \"([^\"]*)\" table$")
  public void i_can_see_the_following_data_in_the_table(String tableName, DataTable expectedDataTable) {

    String xpath = formatXpath(io.cucumber.Constants.ConstantElements.TABLE_NAME, tableName);
    WebElement table = getDriver().findElement(By.xpath(xpath));

    List<Map<String, String>> expectedData = expectedDataTable.asMaps(String.class, String.class);

    List<WebElement> rows = table.findElements(By.tagName("tr"));

    for (int i = 1; i < rows.size(); i++) {
      List<WebElement> cells = rows.get(i).findElements(By.tagName("td"));
      Map<String, String> expectedRow = expectedData.get(i - 1);

      for (String header : expectedRow.keySet()) {
        int columnIndex = getColumnIndex(table, header);
        String actualValue = cells.get(columnIndex).getText();
        String expectedValue = expectedRow.get(header);

        Assert.assertEquals("Value mismatch in row " + i + ", column " + header, expectedValue, actualValue);
      }
    }
  }

  private int getColumnIndex(WebElement table, String columnName) {
    List<WebElement> headers = table.findElement(By.tagName("tr")).findElements(By.tagName("th"));
    for (int i = 0; i < headers.size(); i++) {
      if (headers.get(i).getText().equalsIgnoreCase(columnName)) {
        return i;
      }
    }
    throw new RuntimeException("Column not found: " + columnName);
  }
}