package Interfaces;
public abstract class Estrategia {
    private String prioridade;
    private String mensagem;

    public Estrategia(String prioridade, String mensagem){
        this.setMensagem(mensagem);
        this.setPrioridade(prioridade);
    }

    public abstract void consultar(String usuario, String tarefa);

    // #region Getters e Setters
    public String getPrioridade(){
        return this.prioridade;
    }

    public String getMensagem(){
        return this.mensagem;
    }

    public void setPrioridade(String prioridade){
        this.prioridade = prioridade;
    }

    public void setMensagem(String mensagem){
        this.mensagem = mensagem;
    }
    // #endregion
}
