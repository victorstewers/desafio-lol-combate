package application;

import java.util.Scanner;

import entities.Champion;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite os dados do primeiro campeao:");
        System.out.print("Nome: ");
        String nameOne = sc.nextLine();
        System.out.print("Vida inicial: ");
        int initialLifeOne = sc.nextInt();
        System.out.print("Ataque: ");
        int attackOne = sc.nextInt();
        System.out.print("Armadura: ");
        int armorOne = sc.nextInt();
        Champion championOne = new Champion(nameOne, initialLifeOne, attackOne, armorOne);

        System.out.println();
        sc.nextLine();

        System.out.println("Digite os dados do segundo campeao:");
        System.out.print("Nome: ");
        String nameSec = sc.nextLine();
        System.out.print("Vida inicial: ");
        int initialLifeSec = sc.nextInt();
        System.out.print("Ataque: ");
        int attackSec = sc.nextInt();
        System.out.print("Armadura: ");
        int armorSec = sc.nextInt();
        Champion championSec = new Champion(nameSec, initialLifeSec, attackSec, armorSec);

        System.out.println();
        System.out.print("Quantos turnos voce deseja executar? ");
        int turns = sc.nextInt();
        System.out.println();

        for(int i = 1; i<=turns;i++){
            championOne.takeDamage(championSec);
            championSec.takeDamage(championOne);

            System.out.println("Resultado do turno "+i+":");
            System.out.println(championOne.status());
            System.out.println(championSec.status());
            System.out.println();

            if(championOne.getLife() == 0 || championSec.getLife() == 0){
                break;
            }            


        }
        System.out.print("FIM DO COMBATE");
        sc.close();
    }
}
