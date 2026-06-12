package com.epam.campus;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

            CacheService cacheService = new CacheService();

            cacheService.put("HOME", "Home Page");
            cacheService.put("PROFILE", "Profile Page");
            cacheService.put("SETTINGS", "Settings Page");
            cacheService.put("LOGOUT", "Logout Page");

            CachePrinter.print(cacheService.getAll());

    }
}
