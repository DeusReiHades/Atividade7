import java.util.Scanner;
public class Atividade7 {
    public static void main(String[] args) {
        int[][] Matriz = new int[3][3];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < Matriz.length; i++) {
            for (int j = 0; j < Matriz[i].length; j++) {
                System.out.println("Digite oq deseja adicionar na Matriz:");
                Matriz[i][j] = sc.nextInt();


            }

        }
         for (int i = 0; i < Matriz.length; i++) {
            for (int j = 0; j < Matriz.length; j++) {

                System.out.print(Matriz[i][j]+" ");


            }
             System.out.println();

        }

    }
}
