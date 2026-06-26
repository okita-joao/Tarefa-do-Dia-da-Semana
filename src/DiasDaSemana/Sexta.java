package DiasDaSemana;
import Interfaces.Estrategia;

public class Sexta extends Estrategia{
    public Sexta(String prioridade, String mensagem){
        super(prioridade, mensagem);
    }

    @Override
    public void consultar(String usuario, String tarefa){
        System.out.println("Usuário: " + usuario + "\nDia consultado: sexta-feira\nPrioridade: " + this.getPrioridade() + "\nMensagem: " + this.getMensagem() + " '" + tarefa + "'\n");
    }
}
