import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features", // Ruta a tus archivos .feature
        glue = "steps",                           // Nombre del paquete donde está LoginSteps
        plugin = {
                "pretty",
                "html:target/cucumber-reports/report.html", // Esto genera el reporte HTML que te piden
                "json:target/cucumber-reports/report.json"
        },
        monochrome = true
)
public class TestRunner {
}
