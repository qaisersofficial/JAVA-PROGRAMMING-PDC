public class Q3_20_SecurityManagerCheck {
    public static void main(String[] args) {
        // SecurityManager APIs were deprecated and are unavailable in newer Java releases.
        try {
            Class<?> systemClass = Class.forName("java.lang.System");
            java.lang.reflect.Method method = systemClass.getMethod("getSecurityManager");
            Object manager = method.invoke(null);
            System.out.println(manager == null
                    ? "No security manager has been established."
                    : "A security manager has been established.");
        } catch (ReflectiveOperationException | LinkageError e) {
            System.out.println("SecurityManager API is not available in this Java version.");
        }
    }
}
