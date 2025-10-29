public class Ebook extends ItemBibliotecaDigital implements Baixavel {
    private int numeroDePaginas;

    public Ebook(String titulo, String autor, int numeroDePaginas) {
        super(titulo, autor);
        this.numeroDePaginas = numeroDePaginas;
    }


    public String descricao() {
        return "Ebook: " + titulo + " - Autor: " + autor + " (" + numeroDePaginas + " páginas)";
    }

    public void baixar() {
        System.out.println("Baixando o ebook \"" + titulo + "\"...");
    }
}
