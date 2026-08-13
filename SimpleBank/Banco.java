package SimpleBank;

import java.util.Scanner;
import java.util.Objects;

/**
 * Responsável pelas operações bancárias transacionais, tais como transferências PIX e saques.
 *
 * @author Valcyr Vieira Dias
 * @version 1.0
 */
public class Banco {
    private Conta conta;

    /**
     * Construtor da classe Banco.
     *
     * @param conta A conta bancária sobre a qual as operações serão realizadas.
     */
    public Banco(Conta conta) {
        this.conta = conta;
    }

    Scanner scan = new Scanner(System.in);

    /**
     * Realiza a transferência via PIX.
     * Solicita a senha para validação, valida se há saldo suficiente
     * e deduz o valor transferido do saldo da conta.
     */
    public void pix() {
        System.out.println("Digite sua senha-");
        String pass = scan.nextLine();
        if (Objects.equals(pass, conta.getSenha())) {
            System.out.println("Digite o valor que deseja enviar-");
            double send = scan.nextDouble();
            if (send <= conta.getSaldo()) {
                System.out.println("Digite a chave pix");
                scan.nextLine(); // Limpa o buffer do teclado
                String pix = scan.nextLine();
                System.out.printf("%.2f enviado para %s\n", send, pix);
                conta.setSaldo(conta.getSaldo() - send);
            } else {
                System.out.println("Saldo insuficiente.");
            }
        } else {
            System.out.println("Senha incorreta! ");
        }
    }

    /**
     * Executa a operação de saque na conta, subtraindo o valor informado caso o saldo seja suficiente.
     *
     * @param valor O valor monetário a ser sacado.
     */
    public void sacar(double valor) {
        double saldoAtual = conta.getSaldo();
        if (valor <= conta.getSaldo()) {
            conta.setSaldo(saldoAtual - valor);
            System.out.printf("Saque de R$ %.2f concluído com sucesso!\n", valor);
        } else {
            System.out.println("Saldo insuficiente para realizar o saque.");
        }
    }
    public void depositar(double valor){
        double saldoAtual = conta.getSaldo();
        conta.setSaldo(saldoAtual + valor);
        System.out.printf("Valor de R$ %.2f adicionado a sua conta.\n", valor);
    }


}