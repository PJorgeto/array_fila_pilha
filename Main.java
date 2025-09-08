import java.awt.*;
import java.awt.image.BufferedImage;

public class Main {
    public static void main(String[] args) {
        try {
            BufferedImage imagem = Imagem.carregarImagem("gato2.png");
            Coordenada pontoInicial = new Coordenada(10, 10);

            FloodFill.preencherComPilha(imagem, pontoInicial, Color.BLUE);
            Imagem.salvarImagem(imagem, "saida_pilha.png");

            imagem = Imagem.carregarImagem("gato3.png");
            FloodFill.preencherComFila(imagem, pontoInicial, Color.ORANGE);
            Imagem.salvarImagem(imagem, "saida_fila.png");

            System.out.println("Imagens geradas com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}