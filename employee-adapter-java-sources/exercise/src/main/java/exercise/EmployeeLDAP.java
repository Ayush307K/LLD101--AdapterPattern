package exercise;

import java.util.Map;

public final class EmployeeLDAP {
    private final Map<String, String> attributes;

    public EmployeeLDAP(Map<String, String> attributes) {
        this.attributes = attributes;
    }

    public String getAttribute(String key) {
        return attributes.get(key);
    }
}
