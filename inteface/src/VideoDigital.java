public class VideoDigital extends ItemBibliotecaDigital implements Baixavel {
    private int duracao;

    public VideoDigital(String titulo, String autor, int duracao) {
        super(titulo, autor);
        this.duracao = duracao;
    }

    public String descricao() {
        return "Vídeo Digital: " + titulo + " - Autor: " + autor + " (" + duracao + " min)";
    }
    public void baixar() {
        System.out.println("Baixando o vídeo \"" + titulo + "\"...");
    }

    public void visualizar() {
        System.out.println("Reproduzindo o vídeo \"" + titulo + "\"...");
    }

}
