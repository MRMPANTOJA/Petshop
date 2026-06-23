public class Animal {
    String nome;
    String especie;

    public Animal(String nome, String especie){
        this.nome=nome;
        this.especie=especie;
    }

    String getNome(){
        return nome;
    }
    String getEspecie(){
        return especie;
    }
}
