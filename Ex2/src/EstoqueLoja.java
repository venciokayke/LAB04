public class EstoqueLoja {
    private String nomeProduto;
    private int[][] quantidadesPorLote;

    public EstoqueLoja() {
        this.nomeProduto = "Produto Desconhecido";
        this.quantidadesPorLote = new int[4][2];

        
    }

    public EstoqueLoja(String nomeProduto, int[][] quantidadesPorLote) {
        this.nomeProduto = nomeProduto;
        this.quantidadesPorLote = quantidadesPorLote;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public int[][] getQuantidadesPorLote() {
        return quantidadesPorLote;
    }

    public void setQuantidadesPorLote(int[][] quantidadesPorLote) {
        this.quantidadesPorLote = quantidadesPorLote;
    }

    public void imprimirEstoque() {
        System.out.println("Produto: " + nomeProduto);
        for (int i = 0; i < quantidadesPorLote.length; i++) {
            int disponivel = 0;
            int vendido = 0;
            if (quantidadesPorLote[i] != null) {
                if (quantidadesPorLote[i].length > 0) disponivel = quantidadesPorLote[i][0];
                if (quantidadesPorLote[i].length > 1) vendido = quantidadesPorLote[i][1];
            }
            System.out.println("Lote " + (i + 1) + " -> Disponível: " + disponivel + ", Vendido: " + vendido);
        }
    }

    public boolean verificarLoteCritico(int limiteVenda) {
        for (int i = 0; i < quantidadesPorLote.length; i++) {
            if (quantidadesPorLote[i] != null && quantidadesPorLote[i].length > 1) {
                int vendido = quantidadesPorLote[i][1];
                if (vendido > limiteVenda) {
                    return true;
                }
            }
        }
        return false;
    }
}