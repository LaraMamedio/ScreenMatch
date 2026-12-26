package br.com.alura.screenmatch.modelos;

import br.com.alura.screenmatch.modelos.Titulos;
import br.com.alura.screenmatch.modelos.Filme;
import br.com.alura.screenmatch.modelos.Serie;

public class Main {
    public static void main(String[] args) {
        Filme filme1 = new Filme();
        filme1.setNome("Era do gelo");
        filme1.setAnoDeLancamento(2002);
        filme1.setSinopse("O trio pré-historico ajuda a devolver um bebê humano aos pais");
        filme1.setTempoDeDuracao(102);

        filme1.exibeFichaTecnica();

        Serie serie1 = new Serie();
        serie1.setNome("Sobrenatural");
        serie1.setAnoDeLancamento(2005);
        serie1.setSinopse("Serie que acompanha dois irmãos lutando contra assombrações");
        serie1.setTemporadas(12);
        serie1.setEpisodiosPorTemporada(25);
        serie1.setMinutoPorEpisodio(30);


    }
}