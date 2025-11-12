package dados;

import java.io.Serializable;

public class Episodio implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String titulo;
    private int numeroEpisodio;
    private int numeroTemporada;
    private int duracao;
    private String seriePertence;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getNumeroEpisodio() {
        return numeroEpisodio;
    }

    public void setNumeroEpisodio(int numeroEpisodio) {
        this.numeroEpisodio = numeroEpisodio;
    }

    public int getNumeroTemporada() {
        return numeroTemporada;
    }

    public void setNumeroTemporada(int numeroTemporada) {
        if (numeroTemporada == 0) {
            throw new IllegalArgumentException(
                    "Digite um número maior ou igual a 1 para que seja válido o cadastramento");
        }
        this.numeroTemporada = numeroTemporada;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public String duracaoHorasMinutos() {
        int horas = duracao / 60;
        int minutos = duracao % 60;

        if (duracao == 0) {
            return "Duração Inválida!\nMotivo: duração inexistente\nDigite um valor a partir de 1";
        }

        if (duracao >= 60) {
            if ((duracao % 60) == 0) {
                return horas + "h";
            } else {
                return horas + "h " + minutos + "m";
            }
        } else {
            return minutos + "m";
        }
    }

    public String getSeriePertence() {
        return seriePertence;
    }

    public void setSeriePertence(String seriePertence) {
        this.seriePertence = seriePertence;
    }
}
