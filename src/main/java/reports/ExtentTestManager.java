package reports;

import com.aventstack.extentreports.ExtentTest;

public class ExtentTestManager {

    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    private static final ThreadLocal<String> testName = new ThreadLocal<>();

    private static final ThreadLocal<Integer> stepCounter = ThreadLocal.withInitial(() -> 1);

    // ======================
    // Extent Report Methods
    // ======================

    public static ExtentTest getTest() {
        return test.get();
    }

    public static void setTest(ExtentTest extentTest) {
        test.set(extentTest);
    }

    public static void unload() {
        test.remove();
        testName.remove();
        stepCounter.remove();
    }

    // ======================
    // Screenshot Naming
    // ======================

    public static void setTestName(String name) {
        testName.set(name);
    }

    public static String getTestName() {
        return testName.get();
    }

    public static int getNextStep() {
        int step = stepCounter.get();
        stepCounter.set(step + 1);
        return step;
    }

    public static void resetStepCounter() {
        stepCounter.set(1);
    }
}