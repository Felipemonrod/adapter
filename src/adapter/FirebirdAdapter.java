package adapter;

import dbms.FirebirdDatabase;

/**
 * Adapter: traduz a interface DatabaseAdapter para a API do Firebird.
 * Perfil: Básico — multi usuário, transação única.
 */
public class FirebirdAdapter implements DatabaseAdapter {

    private final FirebirdDatabase firebird;
    private static final String HOST = "localhost";
    private static final String DATABASE = "app.fdb";

    public FirebirdAdapter() {
        this.firebird = new FirebirdDatabase();
    }

    @Override
    public void connect() {
        firebird.connectToServer(HOST, DATABASE);
    }

    @Override
    public void executeTransaction(String query) {
        firebird.beginTransaction();
        firebird.executeQuery(query);
        firebird.commitTransaction();
    }

    @Override
    public void disconnect() {
        firebird.disconnectFromServer();
    }

    @Override
    public String getDatabaseInfo() {
        return firebird.getServerInfo();
    }
}
