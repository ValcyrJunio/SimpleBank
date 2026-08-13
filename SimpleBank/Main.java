package SimpleBank;
import java.sql.Connection;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.SQLException;


/**
 * Classe de entrada (ponto de partida) da aplicação SimpleBank.
 * Gerencia o menu de interação principal com o usuário.
 *
 * @author Valcyr Vieira Dias
 * @version 1.0
 */
public class Main {

    /**
     * Método principal que inicializa o cadastro do usuário e executa o loop do menu bancário.
     *
     * @param args Argumentos de linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        Usuario usuario = new Usuario();
        Scanner scan = new Scanner(System.in);
        Conta conta = usuario.getConta();
        Banco banco = new Banco(conta);

        /**
         * Método que se conecta ao banco de dados
         * @param try Irá tentar se conectar ao MySQL
         */
        try {
            Connection conexao = Conexao.conectar();

            System.out.println("Conectado ao mySql");

            conexao.close();
        } catch (SQLException e){
            System.out.println("Erro ao conectar: " + e.getMessage());
        }

        usuario.accountCheck();
        while (usuario.option < 5) {
            while (usuario.option < 5) {
                System.out.printf("Bem vindo ao SimpleBank! %s como deseja prosseguir?\n", usuario.nome);
                System.out.println("1 - Ver saldo \n2 - Enviar para chave pix \n3 - Sacar \n 4 - Depositar");
                usuario.option = scan.nextInt();

                switch (usuario.option) {
                    case 1:
                        conta.verSaldo();
                        continue;

                    case 2:
                        banco.pix();
                        continue;

                    case 3:
                        System.out.printf("Seu saldo é de R$ %.2f\n", conta.getSaldo());
                        System.out.println("Qual o valor que deseja sacar?");
                        double valor = scan.nextDouble(); // Alterado para double para permitir centavos
                        banco.sacar(valor);
                        continue;
                    case 4:
                        System.out.println("Digite o valor que desejar adicionar a sua conta:");
                        double valor1 = scan.nextDouble();
                        banco.depositar(valor1);
                }
            }
        }
    }
}