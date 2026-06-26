import java.time.LocalDate;
import java.time.DayOfWeek;
import java.time.format.TextStyle;
import java.util.Locale;

// Importando as classes dos seus pacotes
import Componentes.Programa;
import DiasDaSemana.*;

public class Main {
    public static void main(String[] args) {
        // 1. Criar a instância do componente seletor (Programa)
        Programa p = new Programa();

        // 2. Registrar as estratégias de cada dia conforme o slide
        p.registraEstrategia("segunda-feira", new Segunda("ALTA", "Dia de organização: organize a prioridade de"));
        p.registraEstrategia("terça-feira", new Terca("ALTA", "Dia de produção: avance no andamento da seguinte tarefa:"));
        p.registraEstrategia("quarta-feira", new Quarta("MÉDIA", "Dia de revisão: verifique o andamento da atividade"));
        p.registraEstrategia("quinta-feira", new Quinta("ALTA", "Dia de cooperação: auxilie a equipe responsável por"));
        p.registraEstrategia("sexta-feira", new Sexta("ALTA", "Dia de anotações: registre o que foi concluído nessa semana da tarefa"));
        p.registraEstrategia("sábado", new Sabado("BAIXA", "Dia de estudo livre ou descanso, aproveite para"));
        p.registraEstrategia("domingo", new Domingo("MÉDIA", "Dia de planejamento: para a próxima semana, planeje a realização de"));

        System.out.println("=== INICIANDO CASOS DE TESTE ===\n");

        // CASO DE TESTE 1: Identificar o dia atual automaticamente
        System.out.println("--- Teste 1: Consulta Automática (Dia de Hoje) ---");
        LocalDate dataDeHoje = LocalDate.now();
        DayOfWeek diaDaSemana = dataDeHoje.getDayOfWeek();
        Locale brasil = Locale.of("pt", "BR");
        String diaAtualDoSistema = diaDaSemana.getDisplayName(TextStyle.FULL, brasil);
        
        p.consultar(diaAtualDoSistema, "Carlos", "Estudar para a prova de Padrões de Projeto");


        // CASO DE TESTE 2: Entrada Válida Informada Manualmente (Requisito Funcional 4)
        System.out.println("--- Teste 2: Entrada Válida Manual (Exemplo do PDF) ---");
        String diaValidoManual = "quarta-feira";
        String usuarioValido = "Ana";
        String tarefaValida = "Implementar relatório";
        
        p.consultar(diaValidoManual, usuarioValido, tarefaValida);


        // CASO DE TESTE 3: Entrada Inválida/Ausência de Comportamento
        System.out.println("--- Teste 3: Entrada Inválida / Estratégia Ausente ---");
        String diaInvalidoManual = "dia-inexistente";
        String usuarioInvalido = "Bob";
        String tarefaInvalida = "Qualquer tarefa";
        
        p.consultar(diaInvalidoManual, usuarioInvalido, tarefaInvalida);
        
        System.out.println("=== FIM DOS TESTES ===");
    }
}