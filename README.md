# Adapter Pattern — Java

Exemplo do padrão de projeto **Adapter** aplicado à seleção de SGBD por perfil de usuário.

## Contexto

A aplicação suporta 3 perfis de cliente, cada um associado a um SGBD diferente:

| Perfil    | SGBD    | Regime                              |
|-----------|---------|-------------------------------------|
| Gratuito  | Paradox | Single usuário / Transação única    |
| Básico    | Firebird| Multi usuário / Transação única     |
| Ultimate  | MySQL   | Multi usuário / Múltiplas transações|

## Estrutura do Padrão

```text
src/
├── App.java                          # Cliente (main)
├── profile/
│   └── UserProfile.java             # Enum: FREE, BASIC, ULTIMATE
├── dbms/                            # Adaptees — APIs proprietárias de cada SGBD
│   ├── ParadoxDatabase.java
│   ├── FirebirdDatabase.java
│   └── MySQLDatabase.java
├── adapter/                         # Adapters + interface Target
│   ├── DatabaseAdapter.java         # Interface unificada (Target)
│   ├── ParadoxAdapter.java
│   ├── FirebirdAdapter.java
│   └── MySQLAdapter.java
└── factory/
    └── DatabaseAdapterFactory.java  # Cria o adapter conforme o perfil
```

### Papéis

| Papel       | Classe(s)                                              |
|-------------|--------------------------------------------------------|
| Target      | `DatabaseAdapter`                                      |
| Adaptee     | `ParadoxDatabase`, `FirebirdDatabase`, `MySQLDatabase` |
| Adapter     | `ParadoxAdapter`, `FirebirdAdapter`, `MySQLAdapter`    |
| Client      | `App`                                                  |
| Factory     | `DatabaseAdapterFactory`                               |

## Como executar

```bash
# Compilar
javac -d out -sourcepath src src/App.java \
  src/profile/UserProfile.java \
  src/dbms/*.java \
  src/adapter/*.java \
  src/factory/DatabaseAdapterFactory.java

# Executar
java -cp out App
```
