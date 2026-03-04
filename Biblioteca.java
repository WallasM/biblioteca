import java.util.ArrayList;

public class Biblioteca{
    ArrayList<Livro> acervo;

    Biblioteca() {
        this.acervo = new ArrayList<>();
    }

    void adicinar(Livro livro){
        acervo.add(livro);
    }

    void listar() {
        System.out.println("=== Acervo da Biblioteca ===");
        for (Livro livroPercorridonesteInstante : acervo){
            livroPercorridonesteInstante.exibirInformacoes();
        }
    }

    void buscar(String titulo){
        System.out.println("\n=== Buscar ===");
        for( Livro livroPercorridonesteInstante : acervo){
            if(livroPercorridonesteInstante.getTitulo().equalsIgnoreCase(Titulo)){
                livroPercorridonesteInstante.exibirInformacoes();
                return;
            }
        }
        //listar, adicionar, buscar, sair
    }
    
}