package DiasDaSemana;
import Interfaces.Estrategia;

public class Terca extends Estrategia{
    public Terca(String prioridade, String mensagem){
        super(prioridade, mensagem);
    }

    @Override
    public void consultar(String usuario, String tarefa){
        System.out.println("Usuário: " + usuario + "\nDia consultado: terça-feira\nPrioridade: " + this.getPrioridade() + "\nMensagem: " + this.getMensagem() + " '" + tarefa + "'\n");
    }
}
