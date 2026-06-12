package com.epam.campus;

public class DisplayBrowser {

    /**
     *
     * @param url formal url
     * @return normalized url
     */
    public static String getDisplayName(String url) {
        if (url == null) return "";

        return url
                .replaceFirst("^https?://", "")
                .replaceFirst("^www\\.", "");
    }

}
