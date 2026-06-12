package com.epam.campus;


import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ConnectionPool {

    /**
     * pool size
     */
    private static final int POOL_SIZE=5;

    /**
     * Eager Initialization
     */
    private static final ConnectionPool instance=new ConnectionPool();

    /**
     * Thread-safe synchronized queue
     */
    private final BlockingQueue<DBConnection> pool;

    /**
     * Private constructor
     */
    private ConnectionPool(){
        pool = new ArrayBlockingQueue<>(POOL_SIZE);

        for(int i=1;i<=POOL_SIZE;i++){
            pool.add(new DBConnection(i));
        }
    }

    /**
     * public getter
     * @return ConnectionPool instance
     */
    public static ConnectionPool getInstance(){
        return instance;
    }

    /**
     * Retrieves a database connection from the pool.
     *
     * <p>If no connections are currently available, this method blocks
     * until a connection becomes available.</p>
     *
     * @return an available {@link DBConnection} from the pool
     *
     * @throws InterruptedException if the current thread is interrupted
     *                              while waiting for a connection to become available
     */
    public DBConnection getConnection() throws InterruptedException {
        return pool.take(); // waits if empty
    }


    /**
     * released object adds to pool for reuse
     * @param dbConnection released object
     */
    public void releaseConnection(DBConnection dbConnection){
        pool.offer(dbConnection);
    }

}
