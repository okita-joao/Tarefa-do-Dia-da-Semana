package DiasDaSemana;
import Interfaces.Estrategia;

public class DiaInvalido extends Estrategia{
    public DiaInvalido(){
        super("BAIXA", "Dia da semana inválido ou Tarefa Inválida.");
    }

    @Override
    public void consultar(String usuario, String tarefa){
        System.out.println("Usuário: " + usuario + "\nDia consultado: INVÁLIDO OU NÃO ENCONTRADO\nPrioridade: " + this.getPrioridade() + "\nMensagem: " + this.getMensagem() + "\n");
    }
}
