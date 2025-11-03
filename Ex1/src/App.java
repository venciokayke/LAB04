public class App {
    public static void main(String[] args) {
        SalaDeAula sala = new SalaDeAula();

        
        sala.imprimirInformacoes();

        sala.getNotasAlunos()[0][0] = 3;
        sala.getNotasAlunos()[0][1] = 7;
        sala.getNotasAlunos()[0][2] = 5;

        sala.getNotasAlunos()[1][0] = 10;
        sala.getNotasAlunos()[1][1] = 2;
        sala.getNotasAlunos()[1][2] = 8;

        sala.getNotasAlunos()[2][0] = 2;
        sala.getNotasAlunos()[2][1] = 9;
        sala.getNotasAlunos()[2][2] = 4;

        sala.getNotasAlunos()[3][0] = 6;
        sala.getNotasAlunos()[3][1] = 7;
        sala.getNotasAlunos()[3][2] = 10;

        sala.getNotasAlunos()[4][0] = 2;
        sala.getNotasAlunos()[4][1] = 5;
        sala.getNotasAlunos()[4][2] = 9;

        System.out.println("----------------------------------------------------");
        
        sala.imprimirInformacoes();
        sala.verificarNotasAcima(1);
    }
}
