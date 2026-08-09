package SimpleBank;

import java.util.Scanner;

/**
 * Representa um usuário (cliente) do sistema SimpleBank.
 * Mantém os dados cadastrais (nome, CPF) e a associação com sua respectiva {@link Conta}.
 *
 * @author Valcyr Vieira Dias
 * @version 1.0
 */
public class Usuario {
    Scanner scan = new Scanner(System.in);
    public String nome;
    private String cpf;
    private boolean isAccountUp = false;
    private Conta conta;
    int option;

    /**
     * Solicita o nome e CPF do usuário via terminal e instancia uma nova {@link Conta}.
     */
    private void createAccount() {
        System.out.println("Bem vindo ao sistema de criação de conta!");
        System.out.println("Insira o seu nome - ");
        this.nome = scan.nextLine();
        System.out.println("Insira seu cpf - ");
        this.cpf = scan.nextLine();

        this.conta = new Conta();

        this.option = 0;
        System.out.println("Conta criada com sucesso!");
    }

    /**
     * Verifica se a conta do usuário já foi criada.
     * Caso não tenha sido, executa o fluxo de criação da conta.
     */
    public void accountCheck() {
        if (!isAccountUp) {
            createAccount();
            conta.accountCheck();
            isAccountUp = true;
        }
    }

    /**
     * Retorna a conta vinculada a este usuário.
     *
     * @return Objeto {@link Conta} associado ao usuário.
     */
    public Conta getConta() {
        return conta;
    }
}