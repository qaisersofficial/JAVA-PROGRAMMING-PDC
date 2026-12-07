import java.util.Map;

public class Q4_01_SystemEnvironmentProperties {
    public static void main(String[] args) {
        System.out.println("SYSTEM ENVIRONMENT:");
        for (Map.Entry<String, String> e : System.getenv().entrySet())
            System.out.println(e.getKey() + " = " + e.getValue());

        System.out.println("\\nSYSTEM PROPERTIES:");
        System.getProperties().forEach((key, value) ->
                System.out.println(key + " = " + value));
    }
}
