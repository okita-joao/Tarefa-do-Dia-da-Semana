# Comportamento por Dia da Semana

## Estrutura das classes

**`Interfaces/Estrategia.java`**
Classe abstrata que serve como base para todas as estratégias. Define os atributos `prioridade` e `mensagem`, seus getters e setters, e declara o método abstrato `consultar`, que cada dia da semana deve implementar à sua maneira.

**`DiasDaSemana/Segunda.java`, `Terca.java`, `Quarta.java`, `Quinta.java`, `Sexta.java`, `Sabado.java`, `Domingo.java`**
Cada uma dessas classes representa um dia da semana e estende `Estrategia`. Recebem prioridade e mensagem via construtor e implementam `consultar` exibindo essas informações junto ao nome do usuário e à tarefa fornecida.

**`DiasDaSemana/DiaInvalido.java`**
Estratégia usada quando o dia informado não existe ou não tem estratégia registrada. Estende `Estrategia` com valores fixos e implementa `consultar` exibindo uma mensagem de erro sem interromper a execução do programa.

**`Componentes/Programa.java`**
Componente responsável por armazenar as estratégias em um mapa e selecionar a correta conforme o dia consultado. O método `registraEstrategia` associa um dia a uma estratégia, e o método `consultar` recupera e executa a estratégia correspondente, usando `DiaInvalido` como padrão caso o dia não seja encontrado.

**`Main.java`**
Ponto de entrada do programa. Instancia o `Programa`, registra as estratégias de cada dia e executa os casos de teste descritos abaixo.

---

## Casos de teste

O `Main.java` executa três testes em sequência antes de qualquer interação real com o usuário.

**Teste 1 — Consulta automática**
Obtém o dia atual do sistema usando `LocalDate.now()` e formata o nome do dia em português. Em seguida, chama `consultar` com esse dia, simulando o comportamento esperado em produção.

**Teste 2 — Entrada válida informada manualmente**
Chama `consultar` com o dia `"quarta-feira"`, o usuário `"Ana"` e a tarefa `"Implementar relatório"`. Verifica se a estratégia correta é selecionada e se a saída está no formato esperado.

**Teste 3 — Entrada inválida**
Chama `consultar` com o dia `"dia-inexistente"`. Como não há estratégia registrada para esse valor, o componente `Programa` recorre automaticamente à `DiaInvalido`, confirmando que o programa não é interrompido por entradas inesperadas.
