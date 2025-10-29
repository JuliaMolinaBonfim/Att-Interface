public class Main {
    public static void main(String[] args) {
        Ebook ebook = new Ebook("Harry Potter", "J.K", 223);
        VideoDigital video = new VideoDigital("Fancy", "Twice", 120);

        System.out.println(ebook.descricao());
        ebook.baixar();

        System.out.println(video.descricao());
        video.baixar();
        video.visualizar();
    }
}