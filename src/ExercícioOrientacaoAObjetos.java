import com.orientacaoobjetos.entity.Carro;

import java.util.Scanner;

public class ExercícioOrientacaoAObjetos {
    public static void main(String[] args){

        System.out.println("Bem-vindo(a) ao cadastro de carros\nDigite a quantidade de carros que deseja cadastrar (máximo: 50):");
        Scanner scan = new Scanner(System.in);
        int quantidadeCadastros = scan.nextInt();



        Carro[] carro = new Carro[quantidadeCadastros];

        for(int i = 0; i < quantidadeCadastros; i++){

            carro[i] = new Carro();
            scan.nextLine();
            System.out.println("\nCarro " + (i + 1));
            System.out.println("Nome: ");
            carro[i].nome = scan.nextLine();
            System.out.println("Valor: ");
            carro[i].valor = scan.nextInt();

            Carro.somaValorCarro = Carro.somaValorCarro + carro[i].valor;

        }

        System.out.println("Cadastros:\n");

        for (int i = 0; i < quantidadeCadastros; i++) {

            System.out.println("\nCarro %d\nNome: %s\nValor: %d\n"
                    .formatted(i, carro[i].nome, carro[i].valor));


        }
        System.out.println("Soma do valor dos carros: " + Carro.somaValorCarro);


    }
}
