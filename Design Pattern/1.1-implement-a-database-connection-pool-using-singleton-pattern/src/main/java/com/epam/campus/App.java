package com.epam.campus;

/**
 *  Implemented a Database Connection Pool using Singleton Pattern
 */
public class App {
    public static void main(String[] args) {
        System.out.println("DB Connection Pool !");

        ConnectionPool pool = ConnectionPool.getInstance();

        DBConnection dbConnection=null;

        try {
             dbConnection = pool.getConnection();
             dbConnection.connect();

        }
        catch(Exception e){
            System.out.println("Thread interrupted :"+e.getMessage());
        }
        finally {
            if(dbConnection!=null) {
                pool.releaseConnection(dbConnection);
                System.out.println("Connection Released.");
            }
        }

    }
}
