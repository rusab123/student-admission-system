package singleton;

public class SingletonGoodDemo {
    public static void main(String[] args) {
        System.out.println("=== Good Singleton Design Demo ===");
        System.out.println("Getting configuration instances...\n");

        CollegeConfigSingleton config1 = CollegeConfigSingleton.getInstance();
        CollegeConfigSingleton config2 = CollegeConfigSingleton.getInstance();

        System.out.println("Config1 College Name: " + config1.getCollegeName());
        System.out.println("Config2 College Name: " + config2.getCollegeName());
        System.out.println("Config1 System Version: " + config1.getSystemVersion());
        System.out.println("Config2 System Version: " + config2.getSystemVersion());

        System.out.println("\nComparing objects (config1 == config2): " + (config1 == config2));
        System.out.println("Memory Address of config1: " + System.identityHashCode(config1));
        System.out.println("Memory Address of config2: " + System.identityHashCode(config2));
        System.out.println("Success: Both references point to the same object!");
    }
}
