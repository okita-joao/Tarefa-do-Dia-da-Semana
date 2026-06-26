package Componentes;
import Interfaces.Estrategia;
import java.util.Map;

import DiasDaSemana.DiaInvalido;

import java.util.HashMap;

public class Programa {
    private Map<String, Estrategia> diasDaSemana = new HashMap<String, Estrategia>();

    public Programa() {}

    public void consultar(String dia, String usuario, String tarefa){
        Estrategia estrategia = diasDaSemana.getOrDefault(dia.toLowerCase(), new DiaInvalido());
        estrategia.consultar(usuario, tarefa);
    }

    public void registraEstrategia(String dia, Estrategia e){
        diasDaSemana.put(dia.toLowerCase(), e);
    }
}
