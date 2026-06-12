package com.epam.campus;

public class UrlValidator {

    private static final String INVALID_PAGE_MSG = "url cannot be empty";

    /**
     *
     * @param url current page
     * @return append protocol and return valid url
     */
    public static String isValid(String url){

            if (url == null || url.trim().isEmpty()) {
                throw new IllegalArgumentException(INVALID_PAGE_MSG);
            }


        url = url.trim();

        // If it looks like a URL but missing protocol
        if (looksLikeUrl(url) && !url.startsWith("http")) {
            return "https://" + url;
        }

        // Otherwise treat as search query
        return url;
    }

    /**
     * checks whether it is url or query
     * @param url new page
     * @return true if it is url else false
     */
    private static boolean looksLikeUrl(String url) {
        return url.contains(".") && !url.contains(" ");
    }
    
}
