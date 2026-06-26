package DiasDaSemana;
import Interfaces.Estrategia;

public class Quinta extends Estrategia{
    public Quinta(String prioridade, String mensagem){
        super(prioridade, mensagem);
    }

    @Override
    public void consultar(String usuario, String tarefa){
        System.out.println("Usuário: " + usuario + "\nDia consultado: quinta-feira\nPrioridade: " + this.getPrioridade() + "\nMensagem: " + this.getMensagem() + " '" + tarefa + "'\n");
    }
}
