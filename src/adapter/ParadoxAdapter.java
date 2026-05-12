package adapter;

import dbms.ParadoxDatabase;

/**
 * Adapter: traduz a interface DatabaseAdapter para a API do Paradox.
 * Perfil: Gratuito — single usuário, transação única.
 */
public class ParadoxAdapter implements DatabaseAdapter {

    private final ParadoxDatabase paradox;
    private static final String DB_FILE = "app_data.db";

    public ParadoxAdapter() {
        this.paradox = new ParadoxDatabase();
    }

    @Override
    public void connect() {
        paradox.openFile(DB_FILE);
    }

    @Override
    public void executeTransaction(String query) {
        paradox.runSingleQuery(query);
    }

    @Override
    public void disconnect() {
        paradox.closeFile();
    }

    @Override
    public String getDatabaseInfo() {
        return paradox.getVersion();
    }
}
