package adapter;

/**
 * Target: interface unificada que a aplicação usa para qualquer SGBD.
 */
public interface DatabaseAdapter {

    void connect();

    void executeTransaction(String query);

    void disconnect();

    String getDatabaseInfo();
}
