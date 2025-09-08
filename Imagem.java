import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.awt.Graphics2D;

public class Imagem {
    public static BufferedImage carregarImagem(String caminho) throws IOException {
        BufferedImage imagemOriginal = ImageIO.read(new File(caminho));

        // Cria uma nova imagem com um tipo de cor que suporta transparência e cores RGB completas
        BufferedImage novaImagem = new BufferedImage(imagemOriginal.getWidth(), imagemOriginal.getHeight(), BufferedImage.TYPE_INT_ARGB);

        // Desenha a imagem original na nova imagem
        Graphics2D g2d = novaImagem.createGraphics();
        g2d.drawImage(imagemOriginal, 0, 0, null);
        g2d.dispose();

        return novaImagem;
    }

    public static void salvarImagem(BufferedImage imagem, String caminho) throws IOException {
        ImageIO.write(imagem, "png", new File(caminho));
    }
}