package dbms;

/**
 * Adaptee: API proprietária do Paradox (single usuário, transação única).
 */
public class ParadoxDatabase {

    private boolean fileOpen = false;

    public void openFile(String filePath) {
        System.out.println("[Paradox] Abrindo arquivo de banco: " + filePath);
        fileOpen = true;
    }

    public void runSingleQuery(String query) {
        if (!fileOpen) throw new IllegalStateException("[Paradox] Nenhum arquivo aberto.");
        System.out.println("[Paradox] Executando query única: " + query);
    }

    public void closeFile() {
        System.out.println("[Paradox] Fechando arquivo de banco.");
        fileOpen = false;
    }

    public String getVersion() {
        return "Paradox 11 (single-user, single-transaction)";
    }
}
