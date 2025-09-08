import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class FloodFill {

    public static void preencherComPilha(BufferedImage imagem, Coordenada inicial, Color novaCor) {
        Pilha<Coordenada> pilha = new Pilha<>();
        Graphics2D g2d = imagem.createGraphics();
        g2d.setColor(novaCor);

        int corFundo = imagem.getRGB(inicial.x, inicial.y);

        boolean[][] visitado = new boolean[imagem.getWidth()][imagem.getHeight()];

        int contadorPixels = 0;
        int frameCount = 0;

        pilha.push(inicial);
        visitado[inicial.x][inicial.y] = true;

        while (!pilha.isEmpty()) {
            Coordenada atual = pilha.pop();
            int x = atual.x;
            int y = atual.y;

            if (dentroDosLimites(x, y, imagem) && imagem.getRGB(x, y) == corFundo) {
                g2d.fillRect(x, y, 1, 1);
                imagem.setRGB(x, y, novaCor.getRGB());

                contadorPixels++;
                if (contadorPixels % 10000 == 0) {
                    try {
                        Imagem.salvarImagem(imagem, "animacao_pilha_" + frameCount + ".png");
                        frameCount++;
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                adicionarVizinho(x + 1, y, pilha, visitado, imagem, corFundo);
                adicionarVizinho(x - 1, y, pilha, visitado, imagem, corFundo);
                adicionarVizinho(x, y + 1, pilha, visitado, imagem, corFundo);
                adicionarVizinho(x, y - 1, pilha, visitado, imagem, corFundo);
            }
        }
        g2d.dispose();
    }

    public static void preencherComFila(BufferedImage imagem, Coordenada inicial, Color novaCor) {
        Fila<Coordenada> fila = new Fila<>();
        Graphics2D g2d = imagem.createGraphics();
        g2d.setColor(novaCor);

        int corFundo = imagem.getRGB(inicial.x, inicial.y);

        boolean[][] visitado = new boolean[imagem.getWidth()][imagem.getHeight()];

        int contadorPixels = 0;
        int frameCount = 0;

        fila.enqueue(inicial);
        visitado[inicial.x][inicial.y] = true;

        while (!fila.isEmpty()) {
            Coordenada atual = fila.dequeue();
            int x = atual.x;
            int y = atual.y;

            if (dentroDosLimites(x, y, imagem) && imagem.getRGB(x, y) == corFundo) {
                g2d.fillRect(x, y, 1, 1);
                imagem.setRGB(x, y, novaCor.getRGB());

                contadorPixels++;
                if (contadorPixels % 10000 == 0) {
                    try {
                        Imagem.salvarImagem(imagem, "animacao_fila_" + frameCount + ".png");
                        frameCount++;
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                adicionarVizinho(x + 1, y, fila, visitado, imagem, corFundo);
                adicionarVizinho(x - 1, y, fila, visitado, imagem, corFundo);
                adicionarVizinho(x, y + 1, fila, visitado, imagem, corFundo);
                adicionarVizinho(x, y - 1, fila, visitado, imagem, corFundo);
            }
        }
        g2d.dispose();
    }

    private static void adicionarVizinho(int x, int y, Object estrutura, boolean[][] visitado, BufferedImage imagem, int corFundo) {
        if (dentroDosLimites(x, y, imagem) && imagem.getRGB(x, y) == corFundo && !visitado[x][y]) {
            if (estrutura instanceof Pilha) {
                ((Pilha<Coordenada>) estrutura).push(new Coordenada(x, y));
            } else {
                ((Fila<Coordenada>) estrutura).enqueue(new Coordenada(x, y));
            }
            visitado[x][y] = true;
        }
    }

    private static boolean dentroDosLimites(int x, int y, BufferedImage img) {
        return x >= 0 && x < img.getWidth() && y >= 0 && y < img.getHeight();
    }
}