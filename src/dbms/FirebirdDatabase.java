package dbms;

/**
 * Adaptee: API proprietária do Firebird (multi usuário, transação única).
 */
public class FirebirdDatabase {

    private boolean connected = false;
    private boolean transactionActive = false;

    public void connectToServer(String host, String database) {
        System.out.println("[Firebird] Conectando ao servidor " + host + " / banco: " + database);
        connected = true;
    }

    public void beginTransaction() {
        if (!connected) throw new IllegalStateException("[Firebird] Não conectado.");
        System.out.println("[Firebird] Iniciando transação.");
        transactionActive = true;
    }

    public void executeQuery(String query) {
        if (!transactionActive) throw new IllegalStateException("[Firebird] Nenhuma transação ativa.");
        System.out.println("[Firebird] Executando: " + query);
    }

    public void commitTransaction() {
        System.out.println("[Firebird] Commit da transação.");
        transactionActive = false;
    }

    public void disconnectFromServer() {
        System.out.println("[Firebird] Desconectando do servidor.");
        connected = false;
    }

    public String getServerInfo() {
        return "Firebird 5.0 (multi-user, single-transaction)";
    }
}
