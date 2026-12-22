/** Representa uma lâmpada doméstica com marca e estado de funcionamento. */
public class Lampada {
    private final String marca;
    private boolean ligada;

    public Lampada(String marca) {
        this.marca = marca;
    }

    public void ligar() { ligada = true; }
    public void desligar() { ligada = false; }
    public String getMarca() { return marca; }
    public boolean isLigada() { return ligada; }

    public static void main(String[] args) {
        var lampada = new Lampada("Exemplo");
        lampada.ligar();
        System.out.println(lampada.getMarca() + " ligada: " + lampada.isLigada());
        lampada.desligar();
        System.out.println(lampada.getMarca() + " ligada: " + lampada.isLigada());
    }
}
