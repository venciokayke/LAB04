public class App {
    public static void main(String[] args){
        Cinema cinema = new Cinema();

        //true é Ocupado e false é Livre
        cinema.getAssentos()[0][0] = true;


        cinema.imprimirAssentos();
        cinema.verificarLotacaoFileira(0, 1);
    }
}
