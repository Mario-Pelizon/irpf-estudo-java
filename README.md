# IRPF · estudo de testes em Java

**Java 8 · Maven · JUnit 5 · BigDecimal**

Projeto acadêmico em equipe sobre cálculo progressivo e testes de regras de negócio. Esta edição de portfólio organiza o exercício original e usa exclusivamente dados sintéticos nos testes Java.

> Exercício histórico de 2022. As faixas e a regra de isenção simplificada pertencem ao material original: não são apresentadas como cálculo fiscal atual nem como orientação tributária.

## Conteúdo técnico

- Cálculo com `BigDecimal` e arredondamento `HALF_EVEN` por faixa.
- Entidades de funcionário e ficha financeira.
- DAOs com listas em memória, sem banco de dados persistente.
- Builders para preparar cenários de teste.
- Teste integrado do exercício e testes de caracterização das faixas.

## Executar

Requisitos: JDK 8 ou compatível e Maven 3.9.x.

```sh
mvn test
```

O resultado deve indicar 10 testes aprovados. Não há interface gráfica, API HTTP ou executável de produção. O valor deste repositório está na implementação e nos testes.

## Origem e contribuição

Origem: [Impostos no GitLab](https://gitlab.com/mario.goncalves/impostos), revisão `8f53cc8f6deaa614035dbdc3feb948e8f44be33e`.

A página original identifica a equipe **Mário, Marcos, Maria, Lorena e Mikaelle**. Este projeto não é apresentado como autoria individual exclusiva. O histórico original com nove commits permanece no GitLab; esta cópia pública inicia um histórico próprio para não republicar metadados de contato e dados de exemplo antigos. Não houve alteração do repositório de origem.

Adaptações desta edição: padronização para JUnit 5, encoding UTF-8, datas de teste fixas, exemplos sintéticos, testes de caracterização e documentação. Essas adaptações são posteriores ao trabalho acadêmico original e não são atribuídas retroativamente à equipe.

## Limitações

- As regras não incluem todos os elementos de uma apuração real.
- Listas estáticas nos DAOs não oferecem isolamento, concorrência ou persistência adequados a produção.
- Nulos e entradas inválidas ainda não têm contrato de validação definido.
- Os testes de caracterização verificam o comportamento do código histórico, não a legislação atual.
- A planilha histórica foi omitida da distribuição; não é necessária à execução dos testes e não foi convertida em dados reais.

## Privacidade e licença

Nomes, endereço e e-mail dos testes foram substituídos por valores sintéticos, incluindo `example.com`. Arquivos de IDE, compilação e a planilha original não são distribuídos nesta edição. Consulte [PRIVACIDADE.md](PRIVACIDADE.md).

Não foi localizada licença explícita no original. Esta publicação não aplica uma licença ampla ao trabalho dos demais colaboradores; reutilização deve respeitar seus direitos e os avisos da origem. As dependências mantêm suas licenças próprias.
