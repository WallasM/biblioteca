public class Livro{
    String titulo;
    String autor;
    int ano;
    //metodo construtor 
    Livro(String titulo, String autor, int ano){ //parametros
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
    }
    String getTitulo(){
        return titulo;
    }
    void exibirInformacoes() {
        System.out.println("Título: " + titulo + " | Autor: " + ano);
    }

    
}