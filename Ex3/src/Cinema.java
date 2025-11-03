public class Cinema {
    private String nomeCinema;
    private boolean[][] assentos;

    public Cinema(){
        this.nomeCinema = "Cinema Desconhecido";
        this.assentos = new boolean[5][5];
    }
    
    public Cinema(String nomeCinema, boolean[][] assentos) {
        this.nomeCinema = nomeCinema;
        this.assentos = assentos;
    }

    public String getNomeCinema() {
        return nomeCinema;
    }

    public void setNomeCinema(String nomeCinema) {
        this.nomeCinema = nomeCinema;
    }

    public boolean[][] getAssentos() {
        return assentos;
    }

    public void setAssentos(boolean[][] assentos) {
        this.assentos = assentos;
    }

    public void imprimirAssentos(){
        System.out.println("Cinema: " + nomeCinema);

        for (int i = 0; i < assentos.length; i++) {
            boolean[] fila = assentos[i];
            if (fila == null) {
                System.out.println("Fila " + (i + 1) + ": sem dados");
                continue;
            }

            System.out.print("Fila " + (i + 1) + ": ");
            for (int j = 0; j < fila.length; j++) {
                System.out.print(fila[j] ? "O " : "L ");
            }
            System.out.println();
        }
    }

    public boolean verificarLotacaoFileira(int numFileira, int limiteFileira){
        int ocupados = 0;

        boolean[] fila = assentos[numFileira];
        for(int i = 0; i < fila.length; i++){
            if(fila[i]){
                ocupados++;
            }
        }

        return ocupados > limiteFileira;
    }
}
