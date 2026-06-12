package com.epam.campus;

public enum Grade {
    O,A,B,C,D,U;

    /**
     * validates input Grade
     * @param level input Grade
     * @return Grade object if exists
     */
    public static Grade fromCode(String level) {
        try {
            return Grade.valueOf(level.trim().toUpperCase());
        }
        catch(Exception e) {
            throw new IllegalArgumentException("Invalid Grade choice");
        }
    }
}
