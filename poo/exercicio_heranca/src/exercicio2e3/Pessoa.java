package exercicio2e3;


public abstract class Pessoa {
    private String nome;
    private String telefone;
    private String endereco;


    public Pessoa(){}
    
    public Pessoa(String nome, String telefone, String endereco){
        setNome(nome);
        setTelefone(telefone);
        setEndereco(endereco);
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEndreco() {
        return endereco;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
}
