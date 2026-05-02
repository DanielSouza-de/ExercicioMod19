package br.com.dsouza.anotacao;

@PrimeiraAnotacao(value = "ClasseComAnotacao")
public class ClasseComAnotacao {

    @PrimeiraAnotacao(value = "NomeDoCampo")
    private String nome;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}

