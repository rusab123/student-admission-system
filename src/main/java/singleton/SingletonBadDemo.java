package singleton;

public class SingletonBadDemo {
    public static void main(String[] args) {
        System.out.println("=== Bad Singleton Design Demo ===");
        System.out.println("Creating multiple configuration objects...\n");

        CollegeConfigBad config1 = new CollegeConfigBad();
        CollegeConfigBad config2 = new CollegeConfigBad();

        System.out.println("Config1 College Name: " + config1.getCollegeName());
        System.out.println("Config2 College Name: " + config2.getCollegeName());
        System.out.println("Config1 System Version: " + config1.getSystemVersion());
        System.out.println("Config2 System Version: " + config2.getSystemVersion());

        System.out.println("\nComparing objects (config1 == config2): " + (config1 == config2));
        System.out.println("Memory Address of config1: " + System.identityHashCode(config1));
        System.out.println("Memory Address of config2: " + System.identityHashCode(config2));
        System.out.println("Problem: Two different objects are created!");
    }
}