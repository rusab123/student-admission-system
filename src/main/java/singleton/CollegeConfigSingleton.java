package singleton;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/**
 * Singleton Pattern - College Configuration
 *
 * Singleton Pattern Benefits:
 * 1. Ensures only one instance exists
 * 2. Provides global access point
 * 3. Lazy initialization
 * 4. Thread-safe
 */
public class CollegeConfigSingleton {

    private static CollegeConfigSingleton instance;
    private Properties properties;
    private Map<String, String> configMap;

    // Private constructor - prevents instantiation
    private CollegeConfigSingleton() {
        properties = new Properties();
        configMap = new HashMap<>();
        loadConfigurations();
    }

    /**
     * Thread-safe lazy initialization
     */
    public static synchronized CollegeConfigSingleton getInstance() {
        if (instance == null) {
            instance = new CollegeConfigSingleton();
        }
        return instance;
    }

    private void loadConfigurations() {
        try {
            // Set default configurations
            configMap.put("college.name", "Academic College");
            configMap.put("college.address", "Kathmandu, Nepal");
            configMap.put("academic.year", "2026");
            configMap.put("system.version", "1.0.0");
            configMap.put("admission.open", "true");
            configMap.put("max.students", "1000");
            configMap.put("college.phone", "01-4234567");
            configMap.put("college.email", "info@academic.edu.np");
            configMap.put("admission.start.date", "2026-01-01");
            configMap.put("admission.end.date", "2026-12-31");
            configMap.put("registration.fee", "50000");
            configMap.put("tuition.fee.per.semester", "250000");

            // Also set in properties
            properties.setProperty("college.name", "Academic College");
            properties.setProperty("college.address", "Kathmandu, Nepal");
            properties.setProperty("academic.year", "2026");
            properties.setProperty("system.version", "1.0.0");
            properties.setProperty("admission.open", "true");
            properties.setProperty("max.students", "1000");
            properties.setProperty("admission.start.date", "2026-01-01");
            properties.setProperty("admission.end.date", "2026-12-31");

            // Try to load from external file
            try (InputStream input = getClass().getClassLoader()
                    .getResourceAsStream("config.properties")) {
                if (input != null) {
                    properties.load(input);
                    // Copy to map
                    for (String key : properties.stringPropertyNames()) {
                        configMap.put(key, properties.getProperty(key));
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("⚠️ Error loading configurations: " + e.getMessage());
        }
    }

    // ============================================
    // GETTER METHODS - ALL AVAILABLE
    // ============================================

    public String getCollegeName() {
        return configMap.getOrDefault("college.name", "Academic College");
    }

    public String getCollegeAddress() {
        return configMap.getOrDefault("college.address", "Kathmandu, Nepal");
    }

    public String getAcademicYear() {
        return configMap.getOrDefault("academic.year", "2026");
    }

    public String getSystemVersion() {
        return configMap.getOrDefault("system.version", "1.0.0");
    }

    public boolean isAdmissionOpen() {
        return Boolean.parseBoolean(configMap.getOrDefault("admission.open", "true"));
    }

    public int getMaxStudents() {
        return Integer.parseInt(configMap.getOrDefault("max.students", "1000"));
    }

    public String getCollegePhone() {
        return configMap.getOrDefault("college.phone", "01-4234567");
    }

    public String getCollegeEmail() {
        return configMap.getOrDefault("college.email", "info@academic.edu.np");
    }

    // ============================================
    // ADMISSION RELATED METHODS
    // ============================================

    public String getAdmissionStartDate() {  // ✅ This method is now available
        return configMap.getOrDefault("admission.start.date", "2026-01-01");
    }

    public String getAdmissionEndDate() {  // ✅ This method is now available
        return configMap.getOrDefault("admission.end.date", "2026-12-31");
    }

    public double getRegistrationFee() {
        return Double.parseDouble(configMap.getOrDefault("registration.fee", "50000"));
    }

    public double getTuitionFee() {
        return Double.parseDouble(configMap.getOrDefault("tuition.fee.per.semester", "250000"));
    }

    // ============================================
    // GENERAL GETTER METHODS
    // ============================================

    public String getProperty(String key) {
        return configMap.get(key);
    }

    public String getProperty(String key, String defaultValue) {
        return configMap.getOrDefault(key, defaultValue);
    }

    public Map<String, String> getAllConfigs() {
        return new HashMap<>(configMap);
    }

    // ============================================
    // SETTER METHODS
    // ============================================

    public void setProperty(String key, String value) {
        configMap.put(key, value);
        properties.setProperty(key, value);
    }

    public void setCollegeName(String name) {
        configMap.put("college.name", name);
        properties.setProperty("college.name", name);
    }

    public void setAcademicYear(String year) {
        configMap.put("academic.year", year);
        properties.setProperty("academic.year", year);
    }

    public void setAdmissionStartDate(String date) {
        configMap.put("admission.start.date", date);
        properties.setProperty("admission.start.date", date);
    }

    public void setAdmissionEndDate(String date) {
        configMap.put("admission.end.date", date);
        properties.setProperty("admission.end.date", date);
    }

    // ============================================
    // DISPLAY METHODS
    // ============================================

    public void displayConfigurations() {
        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("  COLLEGE CONFIGURATIONS");
        System.out.println("═══════════════════════════════════════════");
        System.out.println("  College Name: " + getCollegeName());
        System.out.println("  Address: " + getCollegeAddress());
        System.out.println("  Academic Year: " + getAcademicYear());
        System.out.println("  System Version: " + getSystemVersion());
        System.out.println("  Phone: " + getCollegePhone());
        System.out.println("  Email: " + getCollegeEmail());
        System.out.println("  Admission Start: " + getAdmissionStartDate());
        System.out.println("  Admission End: " + getAdmissionEndDate());
        System.out.println("  Admission Open: " + (isAdmissionOpen() ? "✅ Yes" : "❌ No"));
        System.out.println("  Max Students: " + getMaxStudents());
        System.out.println("  Registration Fee: Rs. " + getRegistrationFee());
        System.out.println("  Tuition Fee: Rs. " + getTuitionFee());
        System.out.println("═══════════════════════════════════════════");
    }
}