import model.Usuario;
import service.UsuarioService;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        UsuarioService service = new UsuarioService();
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n====== CRUD DE USUÁRIOS =====\n");
            System.out.println(" 1 - Criar usuário ----------");
            System.out.println(" 2 - Listar usuários --------");
            System.out.println(" 3 - Buscar usuário por ID --");
            System.out.println(" 4 - Atualizar usuário ------");
            System.out.println(" 5 - Remover usuário --------");
            System.out.println(" 0 - Sair -------------------");
            System.out.println("\n===== Escolha uma opção =====");
            try { 
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido!");
                continue;
        }
        
        System.out.println("Você digitou: " + opcao);

        switch (opcao) {

            case 1: { //CRIAR USUARIO
                System.out.print("---------- CRIAR USUÁRIO ----------");
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("Email: ");
                String email = scanner.nextLine();
                service.criarUsuario(nome, email);
                System.out.println("O usuário foi criado com sucesso!");
            

                break;
            }

            case 2: { //LISTAR USUARIOS
                List<Usuario> usuarios = service.listarUsuarios();
                if (usuarios.isEmpty()) {
                    System.out.println("\n== Nenhum usuário cadastrado 2==");
                    break;
                }
                    System.out.println("\nLista de usuários:");
                    for (Usuario u : usuarios) {
                        System.out.println("\nID: " + u.getId() + "\nNome: " + u.getNome() + "\nEmail: " + u.getEmail());
                    }
                    break;
            }

            case 3: { //BUSCAR POR ID
                System.out.print("Digite o ID do usuário: ");
                long id = Long.parseLong(scanner.nextLine());
                Usuario u = service.buscarUsuarioPorId(id);
                if (u != null) {
                    System.out.println("Usuário encontrado: \nID: " + u.getId() + "\nNome: " + u.getNome() + "\nEmail: " + u.getEmail());
                    break;
                } 
                    System.out.println("Usuário não encontrado. Tente novamente");
                    break;
            }

            case 4: {//ATUALIZAR USUARIO
                System.out.print("ID do usuário a atualizar: ");
                long id = Long.parseLong(scanner.nextLine());
                System.out.print("Novo nome: ");
                String nome = scanner.nextLine();
                System.out.print("Novo email: ");
                String email = scanner.nextLine();

                boolean atualizado = service.atualizarUsuario(id, nome, email);
                if (atualizado) {
                    System.out.println("Usuário atualizado com sucesso!");
                    break;
                }
                    System.out.println("Usuário não encontrado.");
                    break;
            }

            case 5: {
                System.out.print("Digite o ID do usuário a remover: ");
            
                long id;
                try {
                    id = Long.parseLong(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("ID inválido! Digite apenas números.");
                    break;
                }
            
                boolean removido = service.removerUsuario(id);
            
                if (removido) {
                    System.out.println("Usuário removido com sucesso!");
                } else {
                    System.out.println("Usuário não encontrado.");
                }
                break;
            }
        }
    }
    scanner.close();
}
}