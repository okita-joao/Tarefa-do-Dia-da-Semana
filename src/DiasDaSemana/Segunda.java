package DiasDaSemana;
import Interfaces.Estrategia;

public class Segunda extends Estrategia{
    public Segunda(String prioridade, String mensagem){
        super(prioridade, mensagem);
    }

    @Override
    public void consultar(String usuario, String tarefa){
        System.out.println("Usuário: " + usuario + "\nDia consultado: segunda-feira\nPrioridade: " + this.getPrioridade() + "\nMensagem: " + this.getMensagem() + " '" + tarefa + "'\n");
    }
}
