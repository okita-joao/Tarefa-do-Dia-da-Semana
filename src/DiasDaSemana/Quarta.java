package DiasDaSemana;
import Interfaces.Estrategia;

public class Quarta extends Estrategia{
    public Quarta(String prioridade, String mensagem){
        super(prioridade, mensagem);
    }

    @Override
    public void consultar(String usuario, String tarefa){
        System.out.println("Usuário: " + usuario + "\nDia consultado: quarta-feira\nPrioridade: " + this.getPrioridade() + "\nMensagem: " + this.getMensagem() + " '" + tarefa + "'\n");
    }
}
