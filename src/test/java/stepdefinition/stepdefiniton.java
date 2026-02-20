package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;

public class stepdefiniton {

    HomePage homePage = new HomePage();

    @Given("user navigates to the website of ixigo {string}")
    public void user_navigates_to_the_website_of_ixigo(String string) {
        homePage.openUrl(string);
        homePage.closePopup();
    }




    @When("User selects {string} trip")
    public void user_selects_trip(String string) throws InterruptedException {
        Thread.sleep(2000);
        homePage.selectTrip();

    }
    @When("user enters {string} as source city")
    public void user_enters_as_source_city(String string) {
        homePage.selectSrc();
    }
    @When("user enters {string} as destination city")
    public void user_enters_as_destination_city(String string) {
        homePage.selectDest();
    }
    @When("User selects departure date as <date>")
    public void user_selects_departure_date_as_date() {
       homePage.clickDate();
    }
    @When("user selects {string} adults, {string} children, {string}")
    public void user_selects_adults_children(String string, String string2, String string3) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @When("user selects travel class as {string}")
    public void user_selects_travel_class_as(String string) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @When("user clicks on search flights button")
    public void user_clicks_on_search_flights_button() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @Then("user gets to see available flights for the route")
    public void user_gets_to_see_available_flights_for_the_route() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }


}
