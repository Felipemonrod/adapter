package adapter;

import dbms.MySQLDatabase;

/**
 * Adapter: traduz a interface DatabaseAdapter para a API do MySQL.
 * Perfil: Ultimate — multi usuário, múltiplas transações.
 */
public class MySQLAdapter implements DatabaseAdapter {

    private final MySQLDatabase mysql;
    private static final String URL  = "jdbc:mysql://localhost:3306/appdb";
    private static final String USER = "root";
    private static final String PASS = "secret";

    public MySQLAdapter() {
        this.mysql = new MySQLDatabase();
    }

    @Override
    public void connect() {
        mysql.openConnection(URL, USER, PASS);
    }

    @Override
    public void executeTransaction(String query) {
        String txId = mysql.startTransaction();
        mysql.executeStatement(txId, query);
        mysql.commitTransaction(txId);
    }

    @Override
    public void disconnect() {
        mysql.closeConnection();
    }

    @Override
    public String getDatabaseInfo() {
        return mysql.getEngineInfo();
    }
}
