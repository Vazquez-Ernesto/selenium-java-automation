package steps;

import org.testng.Assert;

import io.cucumber.java.en.*;
import pages.PaginaPrincipal;

public class FreeRangeSteps {

    PaginaPrincipal landingPage = new PaginaPrincipal();

    @Given("I navigate to www.freerangetesters.com")
    public void iNavigateToFRT() {
        landingPage.navigateToFreeRangeTesters();
    }

    // {string} y no {word}: las secciones nuevas tienen espacios ("Cursos y roadmap").
    @When("I go to {string} using the navigation bar")
    public void navigationBarUse(String section) {
        landingPage.clickOnSectionNavigationBar(section);
    }

    @Then("I see {string}")
    public void iSee(String text) {
        Assert.assertTrue(landingPage.isTextVisible(text), "No se ve en la página: \"" + text + "\"");
    }
}
