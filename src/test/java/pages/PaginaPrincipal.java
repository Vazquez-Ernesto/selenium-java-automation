package pages;

public class PaginaPrincipal extends BasePage {

    // contains() y no "=": algunos links llevan un ícono pegado al texto (p. ej. "Mentorías ↗").
    private String sectionLink = "//a[contains(normalize-space(), '%s') and @href]";

    public PaginaPrincipal() {
        super(driver);
    }

    // Método para navegar a www.freerangetesters.com
    public void navigateToFreeRangeTesters() {
        navigateTo("https://www.freerangetesters.com");
    }

    public void clickOnSectionNavigationBar(String section) {
        // Reemplaza el marcador de posición en sectionLink con el nombre
        String xpathSection = String.format(sectionLink, section);
        clickElement(xpathSection);
    }
}
