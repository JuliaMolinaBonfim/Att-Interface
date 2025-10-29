public abstract class ItemBibliotecaDigital {
    protected String titulo;
    protected String autor;

    public ItemBibliotecaDigital(String titulo, String autor) {
        this.autor = autor;
        this.titulo = titulo;
    }

    public abstract String descricao();

}
