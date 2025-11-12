package dados;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Serie implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String titulo;
    private String genero;
    private List<Episodio> episodios = new ArrayList<>();
    private int temporadas;
    private int anoLancamento;
    private List<Ator> elencoPrincipal = new ArrayList<>();
    private List<Ator> elencoSecundario = new ArrayList<>();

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

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public List<Episodio> getEpisodios() {
        return episodios;
    }

    public void adicionarEpisodios(Episodio ep) {
        episodios.add(ep);
        this.episodios = episodios;
    }

    public int quantidadeEpisodios() {
        return episodios.size();
    }

    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public int duracao() {
        int total = 0;
        for (Episodio ep : episodios) {
            total += ep.getDuracao();
        }
        return total;
    }

    public String duracaoHorasMinutos() {
        int duracaoTotal = duracao();
        int horas = duracaoTotal / 60;
        int minutos = duracaoTotal % 60;

        if (duracaoTotal == 0) {
            return "Duração Inválida!\nMotivo: duração inexistente\nDigite um valor a partir de 1";
        }

        if (duracaoTotal >= 60) {
            if ((duracaoTotal % 60) == 0) {
                return horas + "h";
            } else {
                return horas + "h " + minutos + "m";
            }
        } else {
            return minutos + "m";
        }
    }

    public int getAno() {
        return anoLancamento;
    }

    public void setAno(int anoLancamento) {
        int anoAtual = LocalDate.now().getYear();

        if (anoLancamento < 1888) {
            throw new IllegalArgumentException(
                    "Ano inválido!\nMotivo: primeiro filme registrado na história foi lançado em 1888.\nDigite um valor entre 1888 até "
                            + anoAtual + ".\n\n");
        }
        if (anoLancamento > anoAtual) {
            throw new IllegalArgumentException("Ano inválido!\nMotivo: ultrapassa o ano de " + anoAtual
                    + ".\nDigite um valor entre 1888 até " + anoAtual + ".\n\n");
        }
        this.anoLancamento = anoLancamento;
    }

    public List<Ator> getElencoPrincipal() {
        return elencoPrincipal;
    }

    public void adicionarElencoPrincipal(Ator ator) {
        elencoPrincipal.add(ator);
    }

    public List<Ator> getElencoSecundario() {
        return elencoSecundario;
    }

    public void adicionarElencoSecundario(Ator ator) {
        elencoSecundario.add(ator);
    }

    @Override
    public String toString() {
        StringBuilder atoresPrincipais = new StringBuilder();
        StringBuilder atoresSecundarios = new StringBuilder();

        for (Ator ator : elencoPrincipal) {
            atoresPrincipais.append(ator.resumoElenco()).append("\n");
        }

        for (Ator ator : elencoSecundario) {
            atoresSecundarios.append(ator.resumoElenco()).append("\n");
        }

        return "ID : " + id + "\n" +
                "Título: " + titulo + "\n" +
                "Gênero: " + genero + "\n" +
                "Quantidade de episódios: " + quantidadeEpisodios() + "\n" +
                "Quantidade de temporadas: " + temporadas + "\n" +
                "Duração total: " + duracaoHorasMinutos() + "\n" +
                "Ano de Lançamento: " + anoLancamento + "\n" +
                "Elenco Principal: " + atoresPrincipais.toString() + "\n" +
                "Elenco Secundário: " + atoresSecundarios.toString();
    }
}