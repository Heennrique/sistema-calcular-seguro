public class Pessoa {
    private  String nome;
    private  int idade;
    private  boolean isEstudante;

    public Pessoa(String nome, int idade, boolean isEstudante){
        this.nome = nome;
        this.idade = idade;
        this.isEstudante = isEstudante;

    }
    public boolean getIsEstudante(){
        return this.isEstudante;
    }
    public int getIdade(){
        return this.idade;
    }
    public String getNome(){
        return this.nome;
    }
}
