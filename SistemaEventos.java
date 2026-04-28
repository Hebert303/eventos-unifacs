import java.util.Scanner;

public class SistemaEventos {

    static String nomeUsuario = "";
    static String emailUsuario = "";
    static String telefoneUsuario = "";
    static boolean usuarioCadastrado = false;

    static String[] nomeEvento = new String[10];
    static String[] enderecoEvento = new String[10];
    static String[] categoriaEvento = new String[10];
    static String[] horarioEvento = new String[10];
    static String[] descricaoEvento = new String[10];
    static boolean[] confirmadoEvento = new boolean[10];
    static int totalEventos = 0;

    static void cadastrarUsuario(Scanner ler) {
        System.out.println("\nCadastro de Usuario");
        System.out.print("Digite seu nome: ");
        nomeUsuario = ler.nextLine();
        System.out.print("Digite seu email: ");
        emailUsuario = ler.nextLine();
        System.out.print("Digite seu telefone: ");
        telefoneUsuario = ler.nextLine();
        usuarioCadastrado = true;
        System.out.println("Usuario cadastrado com sucesso!");
    }

    static void cadastrarEvento(Scanner ler) {
        System.out.println("\nCadastro de Evento");
        System.out.print("Nome do evento: ");
        nomeEvento[totalEventos] = ler.nextLine();
        System.out.print("Endereco: ");
        enderecoEvento[totalEventos] = ler.nextLine();
        System.out.println("Categorias:");
        System.out.println("1 - Festa");
        System.out.println("2 - Show");
        System.out.println("3 - Esporte");
        System.out.print("Escolha a categoria: ");
        int cat = Integer.parseInt(ler.nextLine());
        if (cat == 1) categoriaEvento[totalEventos] = "Festa";
        else if (cat == 2) categoriaEvento[totalEventos] = "Show";
        else categoriaEvento[totalEventos] = "Esporte";
        System.out.print("Horario (ex: 20:00): ");
        horarioEvento[totalEventos] = ler.nextLine();
        System.out.print("Descricao do evento: ");
        descricaoEvento[totalEventos] = ler.nextLine();
        confirmadoEvento[totalEventos] = false;
        totalEventos++;
        System.out.println("Evento cadastrado com sucesso!");
    }

    static void verEventos(Scanner ler) {
        System.out.println("\nEventos em Ruy Barbosa");
        if (totalEventos == 0) {
            System.out.println("Nenhum evento cadastrado!");
        } else {
            for (int i = 0; i < totalEventos; i++) {
                System.out.println("\nEvento " + (i + 1));
                System.out.println("Nome: " + nomeEvento[i]);
                System.out.println("Endereco: " + enderecoEvento[i]);
                System.out.println("Categoria: " + categoriaEvento[i]);
                System.out.println("Horario: " + horarioEvento[i]);
                System.out.println("Descricao: " + descricaoEvento[i]);
                System.out.println("Confirmado: " + (confirmadoEvento[i] ? "Sim" : "Nao"));
            }
            System.out.print("\nDigite o numero do evento pra confirmar presenca (0 pra voltar): ");
            int escolha = Integer.parseInt(ler.nextLine());
            if (escolha > 0 && escolha <= totalEventos) {
                confirmadoEvento[escolha - 1] = true;
                System.out.println("Presenca confirmada no evento " + nomeEvento[escolha - 1]);
            }
        }
    }

    static void verConfirmados(Scanner ler) {
        System.out.println("\nEventos que voce vai participar");
        boolean temConfirmado = false;
        for (int i = 0; i < totalEventos; i++) {
            if (confirmadoEvento[i]) {
                temConfirmado = true;
                System.out.println("\nEvento " + (i + 1));
                System.out.println("Nome: " + nomeEvento[i]);
                System.out.println("Horario: " + horarioEvento[i]);
                System.out.println("Categoria: " + categoriaEvento[i]);
            }
        }
        if (!temConfirmado) {
            System.out.println("Voce nao confirmou presenca em nenhum evento!");
        } else {
            System.out.print("\nDigite o numero do evento pra cancelar presenca (0 pra voltar): ");
            int escolha = Integer.parseInt(ler.nextLine());
            if (escolha > 0 && escolha <= totalEventos) {
                confirmadoEvento[escolha - 1] = false;
                System.out.println("Presenca cancelada no evento " + nomeEvento[escolha - 1]);
            }
        }
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 6) {
            System.out.println("\nSistema de Eventos - Ruy Barbosa");
            System.out.println("1 - Cadastrar Usuario");
            System.out.println("2 - Cadastrar Evento");
            System.out.println("3 - Ver Eventos");
            System.out.println("4 - Meus Eventos Confirmados");
            System.out.println("5 - Ver Usuario Cadastrado");
            System.out.println("6 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = Integer.parseInt(ler.nextLine());

            if (opcao == 1) {
                cadastrarUsuario(ler);
            } else if (opcao == 2) {
                cadastrarEvento(ler);
            } else if (opcao == 3) {
                verEventos(ler);
            } else if (opcao == 4) {
                verConfirmados(ler);
            } else if (opcao == 5) {
                if (usuarioCadastrado) {
                    System.out.println("\nUsuario: " + nomeUsuario);
                    System.out.println("Email: " + emailUsuario);
                    System.out.println("Telefone: " + telefoneUsuario);
                } else {
                    System.out.println("Nenhum usuario cadastrado!");
                }
            } else if (opcao == 6) {
                System.out.println("Saindo...");
            }
        }

        ler.close();
    }
}