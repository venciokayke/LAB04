public class SalaDeAula {
    private String nomeTurma;
    private int[][] notasAlunos;

    public SalaDeAula() {
        this.nomeTurma = "Turma Desconhecida";
        this.notasAlunos = new int[5][3];
    }

    public SalaDeAula(String nomeTurma, int[][] notasAlunos) {
        this.nomeTurma = nomeTurma;
        this.notasAlunos = notasAlunos;
    }

    public String getNomeTurma() {
        return nomeTurma;
    }

    public void setNomeTurma(String nomeTurma) {
        this.nomeTurma = nomeTurma;
    }

    public int[][] getNotasAlunos() {
        return notasAlunos;
    }

    public void setNotasAlunos(int[][] notasAlunos) {
        this.notasAlunos = notasAlunos;
    }

    public void imprimirInformacoes(){
        System.out.println(nomeTurma);
        for(int i = 0; i < notasAlunos.length; i++){
            System.out.println("Aluno " + (i + 1));
            for(int j = 0; j < notasAlunos[i].length; j++){     
                System.out.print(notasAlunos[i][j] + " ");
            }
            System.out.println(" ");
        }
    }

    public boolean verificarNotasAcima(int notaMin){

       for(int i = 0; i < notasAlunos.length; i++){
            for(int j = 0; j < notasAlunos[i].length; j++){     
                if (notasAlunos[i][j] <= notaMin) {
                    System.out.println("False");
                    return false;
                }
            }
        }
        System.out.println("True");
        return true;
    } 
}
