package curso_java.estrutura_condicional;

/* Leia a hora inicial e a hora final de um jogo. A seguir calcule a duração do jogo, sabendo que o mesmo pode
 * começar em um dia e terminar em outro, tendo uma duração mínima de 1 hora e máxima de 24 horas.
 */

import java.util.Scanner;

public class Exercicio04 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int horaInicial = sc.nextInt();
        int horaFinal = sc.nextInt();

        int horasTotais;

        if (horaFinal < horaInicial) {
            horasTotais = 24 - horaInicial + horaFinal;
        }
        else if (horaFinal > horaInicial) {
            horasTotais = horaFinal - horaInicial;
        }
        else {
            horasTotais = 24;
        }

        System.out.println("O jogo durou " + horasTotais + " Hora(s)");

        sc.close();
    }
}