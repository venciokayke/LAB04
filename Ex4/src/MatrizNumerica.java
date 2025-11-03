
public class MatrizNumerica {

    private String nomeMatriz;
    private int[][] matrizNumeros;

    public MatrizNumerica() {
        this.nomeMatriz = "Matriz Desconhecida";
        this.matrizNumeros = new int[3][3];
    }

    public MatrizNumerica(String nomeMatriz, int[][] matrizNumeros) {
        this.nomeMatriz = nomeMatriz;
        this.matrizNumeros = matrizNumeros;
    }

    public String getNomeMatriz() {
        return nomeMatriz;
    }

    public void setNomeMatriz(String nomeMatriz) {
        this.nomeMatriz = nomeMatriz;
    }

    public int[][] getmatrizNumeros() {
        return matrizNumeros;
    }

    public void setmatrizNumeros(int[][] matrizNumeros) {
        this.matrizNumeros = matrizNumeros;
    }

    public void imprimirMatriz() {
        System.out.println(nomeMatriz);

        for (int i = 0; i < matrizNumeros.length; i++) {
            for (int j = 0; j < matrizNumeros[i].length; j++) {
                System.out.print(matrizNumeros[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean verificarDiagonal(int minimo) {

        for (int i = 0; i < matrizNumeros.length; i++) {

            if (matrizNumeros[i][i] < minimo) {
                return false;
            }
        }

        return true;
    }
}
