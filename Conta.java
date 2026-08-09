package SimpleBank;

import java.util.Objects;
import java.util.Scanner;

/**
 * Representa a conta bancária de um usuário no sistema SimpleBank.
 * Armazena informações sensíveis como saldo e senha.
 *
 * @author Valcyr Vieira Dias
 * @version 1.0
 */
public class Conta {
    Scanner scan = new Scanner(System.in);
    private double saldo;
    private String senha;

    /**
     * Inicializa os dados básicos da conta, atribuindo um saldo inicial padrão (R$ 1000,00)
     * e solicitando a definição de uma senha ao usuário via console.
     */
    private void createAccount() {
        saldo = 1000;
        System.out.println("Crie uma senha - ");
        senha = scan.nextLine();
    }

    /**
     * Verifica e aciona o processo de criação de senha e saldo da conta.
     */
    public void accountCheck() {
        createAccount();
    }

    /**
     * Exibe o saldo da conta no console após autenticar a senha digitada pelo usuário.
     */
    public void verSaldo() {
        System.out.println("Digite sua senha - ");
        String pass = scan.nextLine();
        if (Objects.equals(pass, senha)) {
            System.out.println("Seu saldo é de R$ - " + saldo);
        } else {
            System.out.println("Senha incorreta!");
        }
    }

    /**
     * Obtém a senha da conta.
     *
     * @return A senha cadastrada.
     */
    public String getSenha() {
        return senha;
    }

    /**
     * Obtém o saldo atual da conta.
     *
     * @return O valor do saldo em reais.
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * Atualiza o saldo da conta.
     *
     * @param saldo O novo valor de saldo a ser atribuído.
     */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}