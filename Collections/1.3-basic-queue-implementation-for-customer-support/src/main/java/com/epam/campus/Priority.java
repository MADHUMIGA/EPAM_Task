package com.epam.campus;

/**
 * enum for priority
 */
public enum Priority {
    HIGH(1), MEDIUM(2), LOW(3);

    private final int level;

    Priority(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }

    /**
     * validates input priority
     * @param level input priority
     * @return Priority object if exists
     */
    public static Priority fromCode(int level) {
        for (Priority p : values()) {
            if (p.level == level) {
                return p;
            }
        }
        throw new IllegalArgumentException("Invalid priority choice");
    }
}
