package dbms;

import java.util.ArrayList;
import java.util.List;

/**
 * Adaptee: API proprietária do MySQL (multi usuário, múltiplas transações).
 */
public class MySQLDatabase {

    private boolean connectionOpen = false;
    private final List<String> activeTransactions = new ArrayList<>();

    public void openConnection(String url, String user, String password) {
        System.out.println("[MySQL] Abrindo conexão: url=" + url + " user=" + user);
        connectionOpen = true;
    }

    public String startTransaction() {
        if (!connectionOpen) throw new IllegalStateException("[MySQL] Conexão não aberta.");
        String txId = "TX-" + (activeTransactions.size() + 1);
        activeTransactions.add(txId);
        System.out.println("[MySQL] Transação iniciada: " + txId);
        return txId;
    }

    public void executeStatement(String txId, String sql) {
        if (!activeTransactions.contains(txId))
            throw new IllegalArgumentException("[MySQL] Transação inválida: " + txId);
        System.out.println("[MySQL][" + txId + "] Executando: " + sql);
    }

    public void commitTransaction(String txId) {
        activeTransactions.remove(txId);
        System.out.println("[MySQL] Commit: " + txId);
    }

    public void closeConnection() {
        System.out.println("[MySQL] Encerrando conexão.");
        activeTransactions.clear();
        connectionOpen = false;
    }

    public String getEngineInfo() {
        return "MySQL 8.4 (multi-user, multi-transaction)";
    }
}
