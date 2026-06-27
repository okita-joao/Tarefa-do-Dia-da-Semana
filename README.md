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

## Respostas das questões

1) Para evitar verificações repetidas de valores nulos no código principal (no Main.java), basta deixar uma classe (a classe Programa.java) responsável pela busca e pela seleção da estratégia, retornando sempre um objeto válido.  Assim, o código principal apenas chama o método desejado da estratégia sem precisar se preocupar em ficar verificando se o retorno é null.

2) O padrão de projeto que pode ser utilizado é o Null Object.

3) O padrão pode ser incorporado criando uma classe concreta (DiaInvalido.java) que herda de Estrategia.java. Em vez de a classe criada representar uma estratégia de algum dia da semana, ela representa uma estratégia para um dia inválido, que por sua vez possui um comportamento neutro. Quando algum dia não for encontrado na tabela hash (lógica pertencente à classe Programa.java), será retornado uma nova instância de DiaInvalido (para quem estiver requisitando no programa principal), evitando erros de execução.
