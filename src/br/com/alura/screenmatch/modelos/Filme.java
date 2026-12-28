package br.com.alura.screenmatch.modelos;

import br.com.alura.screenmatch.modelos.Titulos;
import br.com.alura.screenmatch.operacoes.Classificavel;

public class Filme extends Titulos implements Classificavel {
    private String diretor;

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public String getDiretor() {
        return diretor;
    }

    @Override
    public int getClassificacao() {
        return 0;
    }
}
