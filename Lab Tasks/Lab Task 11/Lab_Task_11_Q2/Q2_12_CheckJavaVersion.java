public class Q2_12_CheckJavaVersion {
    public static void main(String[] args) {
        System.out.println("Java version: " + System.getProperty("java.version"));
        System.out.println("Java vendor: " + System.getProperty("java.vendor"));
        System.out.println("Java home: " + System.getProperty("java.home"));
        System.out.println("To update to JDK 27, install the JDK 27 package and set JAVA_HOME/PATH.");
    }
}
