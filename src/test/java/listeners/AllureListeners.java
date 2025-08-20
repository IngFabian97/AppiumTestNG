package listeners;

import io.qameta.allure.listener.TestLifecycleListener;
import io.qameta.allure.model.TestResult;
import utilities.DriverProvider;
import utilities.FileManager;
import utilities.Logs;

public class AllureListeners implements TestLifecycleListener{
    @Override
    public void beforeTestStop(TestResult result){
        Logs.debug("Tomando screenshot allure");

        final var status = result.getStatus();

        if (new DriverProvider().get() != null) {
            switch (status) {
                case BROKEN, FAILED, PASSED, SKIPPED -> {
                    FileManager.getScreenShot();
                    FileManager.getPageSource();
                }
                default -> Logs.debug("Test finished with status: " + status);
            }
        }
    }
}
