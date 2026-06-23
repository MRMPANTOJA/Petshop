import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList <Animal> bixos = new ArrayList<Animal>();
        Animal papagaio = new Animal("antoni","PAPAGAIO");
        Animal cachorro = new Animal("bruno","CACHORRO");
        Animal macaco = new Animal("caio","MACACO");
        bixos.add(papagaio);
        bixos.add(cachorro);
        bixos.add(macaco);
        System.out.println("\n============== 3° Passo ==============");
        System.out.println("           Exibindo os Dados          ");
        for (Animal bichos : bixos){
            System.out.format("\n animal da lista: %s\nNome: %s\n\n", bichos.getEspecie(), bichos.getNome());
        }
        System.out.println("Tamanho da Lista: " + bixos.size()+ " Animais \n");
        System.out.println("\n============== 4° Passo ==============");
        System.out.println("               Remover  Dados          \n");
        System.out.println("       Removendo o primeiro da lista   \n");
        bixos.remove(0);
        System.out.println("Tamanho da Lista: " + bixos.size()+ " Animais \n");
        System.out.format( "\n animal da lista: %s\nNome: %s\n\n",bixos.get(0).getEspecie(),bixos.get(0).getNome());
        System.out.format( "\n animal da lista: %s\nNome: %s\n\n",bixos.get(1).getEspecie(),bixos.get(1).getNome());



    }
}