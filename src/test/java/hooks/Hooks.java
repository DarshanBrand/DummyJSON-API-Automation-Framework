package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    @Before
    public void beforeScenario() {

        System.out.println("========== START ==========");

    }

    @After
    public void afterScenario() {


        System.out.println("========== END ==========\n");
    }
}