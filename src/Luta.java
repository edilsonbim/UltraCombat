import java.awt.*;
import java.util.Random;

public class Luta {
    private Lutador desafiante;
    private Lutador desafiado;
    private int rounds;
    private boolean aprovada;

    public void marcarLuta(Lutador l1, Lutador l2) {
        if (l1.getCategoria().equals(l2.getCategoria())
        && l1 != l2) {
            this.aprovada = true;
            this.desafiado = l1;
            this.desafiante = l2;
        } else {
            this.aprovada = false;
            this.desafiado = null;
            this.desafiante = null;
        }
    }

    public void lutar() {
        if (this.aprovada) {
            System.out.println("\n### DESAFIANTE ###");
            this.desafiado.apresentar();
            System.out.println("\n### DESAFIADO ###");
            this.desafiante.apresentar();

            Random aleatorio = new Random();
            int vencedor = aleatorio.nextInt(3);

            System.out.println("\n===== RESULTADO =====");
            switch (vencedor) {
                case 0:
                    System.out.println("Empatou!");
                    this.desafiante.empatarLuta();
                    this.desafiado.empatarLuta();
                    break;
                case 1:
                    System.out.println("Vitória do desafiado: "+ this.desafiado.getNome());
                    this.desafiado.ganharLuta();
                    this.desafiante.perderLuta();
                    break;
                case 2:
                    System.out.println("Vitória do desafiante: " + this.desafiante.getNome());
                    this.desafiante.ganharLuta();
                    this.desafiado.perderLuta();
                    break;
            }
            System.out.println("============================\n");
        } else {
            System.out.println("A luta não pode acontecer!");
        }
    }

    public Lutador getDesafiante() { return desafiante; }
    public void setDesafiante(Lutador desafiante) { this.desafiante = desafiante; }

    public Lutador getDesafiado() { return desafiado; }
    public void setDesafiado(Lutador desafiado) { this.desafiado = desafiado; }

    public int getRounds() { return rounds; }
    public void setRounds(int rounds) { this.rounds = rounds; }

    public boolean isAprovado() { return aprovada; }
    public void setAprovada(boolean aprovada) { this.aprovada = aprovada; }
}
