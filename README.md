# Desafio 1 — Supply Visibility (Java 21, Swing, JDBC)

Sistema para **apontamento de consumo por unidade** com **estoque por unidade**, **alertas**, **relatórios por período** e regras de negócio do desafio.

## Rodar rápido (SQLite)
1. Requisitos: **JDK 21** e **Maven 3.9+**.
2. Primeiro build:
   ```bash
   mvn -q -DskipTests package
   java -jar target/supply-visibility-1.0.0.jar
   ```
   Na 1ª execução o banco SQLite é criado e populado (seeds).
3. Para **Oracle**, use `sql/schema-oracle.sql` e edite `ConnectionFactory`.

## Camadas
- `domain/model`, `domain/repository`, `domain/service`
- `infra/db` (ConnectionFactory, DbBootstrap) e `infra/repository` (DAOs JDBC)
- `app/MainApp` (Swing JFrame + prompts)

## Regras implementadas
- `registrarConsumo(unidade, item, qtd, responsavel)`
- `ultrapassaEstoqueMinimo(unidade, item)`
- `consumoMedioDiario(item, unidade, periodo)`
- `sugerirReposicao(unidade, item)`
- `itensSemApontamentoNoPeriodo(unidade, periodo)` (indicador de baixa visibilidade)

## Paleta Dasa aplicada
- Navy: **#020381**
- Branco: **#FFFFFF**
