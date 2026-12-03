# Desafios DIO — lógica bancária em Java

Exercícios de console desenvolvidos durante os estudos de Java na Digital Innovation One (DIO). A proposta é praticar entrada de dados, condicionais, laços e validação.

| Classe | Exercício |
|---|---|
| `ControleSimplesDeSaques` | Controle do limite de saques, encerrado com zero. |
| `SimulacaoBancaria` | Menu de depósito, saque e consulta de saldo. |
| `VerificacaoChequeEspecial` | Comparação entre saque, saldo e limite. |
| `VerificadorElegibilidadeConta` | Regras de idade mínima. |
| `VerificadorNumeroConta` | Validação de oito dígitos numéricos. |

## Como executar

Requer JDK. Na raiz do repositório:

```sh
javac -d build src/*.java
java -cp build SimulacaoBancaria
```

Troque o nome da classe para executar outro desafio. São simulações educacionais; não representam serviços financeiros reais nem usam persistência ou autenticação.
