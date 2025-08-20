package utilities;

import io.appium.java_client.android.AndroidDriver;
import java.util.Set;

public class ContextUtilities {
    private static AndroidDriver getDriver() {
        return new DriverProvider().get();
    }

    public static void switchWebContext() {
        final AndroidDriver androidDriver = getDriver();
        final Set<String> setContext = androidDriver.getContextHandles();
        Logs.info("Set context: " + setContext);

        for (String context : setContext) {
            if (context.contains("WEBVIEW")) {
                Logs.info("Cambiando a contexto web: " + context);
                androidDriver.context(context);
                return;
            }
        }
    }

    public static void switchNativeContext() {
        final AndroidDriver androidDriver = getDriver();
        final Set<String> setContext = androidDriver.getContextHandles();
        Logs.info("Set context: " + setContext);

        for (String context : setContext) {
            if (context.contains("NATIVE_APP")) {
                Logs.info("Cambiando a contexto nativo: " + context);
                androidDriver.context(context);
                return;
            }
        }
    }

}
