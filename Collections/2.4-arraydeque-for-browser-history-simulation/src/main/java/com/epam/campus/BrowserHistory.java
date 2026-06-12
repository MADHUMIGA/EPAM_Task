package com.epam.campus;

import java.util.*;

public class BrowserHistory {

    private final Deque<String> forwardStack = new ArrayDeque<>();
    private final Deque<String> backStack = new ArrayDeque<>();
    private String currentPage;

    public BrowserHistory(String currentPage) {
        this.currentPage = currentPage;
        System.out.println("Opened: " + getCurrentPage());
    }

    public String getCurrentPage() {
        return DisplayBrowser.getDisplayName(currentPage);
    }

    /**
     * new page visiting logic
     * @param url new page
     */
    public void visit(String url){
        backStack.push(currentPage);
        currentPage = url;
        forwardStack.clear();
        System.out.println("Visited: " + getCurrentPage());
    }

    /**
     * backward click logic
     * @return true if previous search exists
     */
    public boolean back(){
        if (backStack.isEmpty()) return false;
        forwardStack.push(currentPage);
        currentPage = backStack.pop();
        System.out.println("Back to: " + getCurrentPage());
        return true;
    }

    /**
     * forward click logic
     * @return true if next page exists
     */
    public boolean forward(){
        if (forwardStack.isEmpty()) return false;
        backStack.push(currentPage);
        currentPage = forwardStack.pop();
        System.out.println("Forward to: " + getCurrentPage());
        return true;
    }

}
