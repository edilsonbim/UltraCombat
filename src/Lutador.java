public class Lutador {
    private String nome;
    private String nacionalidade;
    private int idade;
    private float altura;
    private float peso;
    private String categoria; // É uma String
    private int vitorias, derrotas, empates;

    // Construtor
    public Lutador(String no, String na, int id, float al,
                   float pe, int vi, int de, int em) {
        this.nome = no;
        this.nacionalidade = na;
        this.idade = id;
        this.altura = al;
        this.setPeso(pe); // Usar o setter aqui já define a categoria automaticamente
        this.vitorias = vi;
        this.derrotas = de;
        this.empates = em;
    }

    // Métodos Especiais
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public float getPeso() { return peso; }
    public void setPeso(float peso) {
        this.peso = peso;
        this.setCategoria(); // Atualiza a categoria sempre que o peso muda
    }

    public void ganharLuta() {
        this.vitorias = this.vitorias + 1;
    }

    public void perderLuta() {
        this.derrotas = this.derrotas + 1;
    }

    public void empatarLuta() {
        this.empates = this.empates + 1;
    }

    // CORREÇÃO: O retorno deve ser String
    public String getCategoria() { return categoria; }

    private void setCategoria() {
        if (this.peso < 52.2) {
            this.categoria = "Inválido";
        } else if (this.peso <= 70.3) {
            this.categoria = "Peso Leve";
        } else if (this.peso <= 83.9) {
            this.categoria = "Peso Médio";
        } else if (this.peso <= 120.2) {
            this.categoria = "Peso Pesado";
        } else {
            this.categoria = "Inválido";
        }
    }

    // Métodos de Status (Exemplos)
    public void apresentar() {
        System.out.println("--- APRESENTAÇÃO ---");
        System.out.println("Lutador: " + this.getNome());
        System.out.println("Origem: " + this.nacionalidade);
        System.out.println("Peso: " + this.getPeso() + "kg");
        System.out.println("Categoria: " + this.getCategoria());
        System.out.println("Cartel: " + this.vitorias + "V - " + this.derrotas + "D - " + this.empates + "E");
    }

    public void status() {
        System.out.println(this.getNome() + " é um " + this.getCategoria());
        System.out.println("Ganhou " + this.vitorias + " vezes.");
        System.out.println("Perdeu " + this.derrotas + " vezes.");
        System.out.println("Empatou " + this.empates + " vezes.");
    }

    // Outros getters e setters (idade, altura, vitorias...) permanecem iguais
}