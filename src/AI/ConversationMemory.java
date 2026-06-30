
package ai;

import java.util.HashMap;
import java.util.Map;

public class ConversationMemory {

    // Store user information
    private final Map<String, String> memory;

    public ConversationMemory() {
        memory = new HashMap<>();
    }

    /**
     * Save any key-value pair
     */
    public void save(String key, String value) {

        if (key == null || value == null) {
            return;
        }

        memory.put(key.toLowerCase(), value);

    }

    /**
     * Get value
     */
    public String get(String key) {

        if (key == null) {
            return null;
        }

        return memory.get(key.toLowerCase());

    }

    /**
     * Check key exists
     */
    public boolean contains(String key) {

        if (key == null) {
            return false;
        }

        return memory.containsKey(key.toLowerCase());

    }

    /**
     * Remove key
     */
    public void remove(String key) {

        if (key == null) {
            return;
        }

        memory.remove(key.toLowerCase());

    }

    /**
     * Clear all memory
     */
    public void clear() {

        memory.clear();

    }

    // ===============================
    // User Name
    // ===============================

    public void setUserName(String name) {

        save("username", name);

    }

    public String getUserName() {

        return get("username");

    }

    // ===============================
    // Favourite Language
    // ===============================

    public void setFavoriteLanguage(String language) {

        save("language", language);

    }

    public String getFavoriteLanguage() {

        return get("language");

    }

    // ===============================
    // Favourite Color
    // ===============================

    public void setFavoriteColor(String color) {

        save("color", color);

    }

    public String getFavoriteColor() {

        return get("color");

    }

    // ===============================
    // Favourite Framework
    // ===============================

    public void setFavoriteFramework(String framework) {

        save("framework", framework);

    }

    public String getFavoriteFramework() {

        return get("framework");

    }

    /**
     * Show all memory
     */
    public Map<String, String> getAllMemory() {

        return new HashMap<>(memory);

    }

}