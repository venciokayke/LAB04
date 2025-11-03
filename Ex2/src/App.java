public class App {
    public static void main(String[] args) {
        EstoqueLoja estoque = new EstoqueLoja();

        
        estoque.imprimirEstoque();

        estoque.getQuantidadesPorLote()[0][0] = 3;
        estoque.getQuantidadesPorLote()[0][1] = 7;


        estoque.getQuantidadesPorLote()[1][0] = 10;
        estoque.getQuantidadesPorLote()[1][1] = 2;

        estoque.getQuantidadesPorLote()[2][0] = 2;
        estoque.getQuantidadesPorLote()[2][1] = 9;


        estoque.getQuantidadesPorLote()[3][0] = 6;
        estoque.getQuantidadesPorLote()[3][1] = 7;



        System.out.println("----------------------------------------------------");
        
        estoque.imprimirEstoque();
        estoque.verificarLoteCritico(2);
    }
}