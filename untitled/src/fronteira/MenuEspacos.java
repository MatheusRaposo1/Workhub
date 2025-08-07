package untitled.src.fronteira;

import untitled.src.controle.AdministradorSistema;
import untitled.src.entidades.Espaco;

import java.util.List;
import java.util.Scanner;

public class MenuEspacos {

    private final AdministradorSistema administradorSistema;

    public MenuEspacos(AdministradorSistema administradorSistema){
        this.administradorSistema = administradorSistema;
    }

    private void exibirMenu(){
        System.out.println("Menu do espaco");
        System.out.println("opcão 1: Cadastrar espaco");
        System.out.println("opcão 2: Deletar o espaco");
        System.out.println("Opcão 3: Buscar o espaco");
        System.out.println("opcão 4: Listar os Espacos");
        System.out.println("Opcão 5: Sair");
        System.out.println("Escolha uma opcão");
    }


    private void exibirSalas(){
        System.out.println("Escolha uma opcão");
        System.out.println("Opcão 1: Sala de reunião");
        System.out.println("opcão 2: sala Privada");
        System.out.println("opcão 3: Estacão de trabalho");
        System.out.println("opcão 4: Auditorio");
    }


    private void cadastrarEspaco(Scanner scan){
        System.out.println("Digite o ID:");
        Integer id = scan.nextInt();
        scan.nextLine();
        System.out.println("Digite o nome:");
        String nome  = scan.nextLine();
        System.out.println("Digite o valor da hora:");
        Double valorHora  = scan.nextDouble();
        scan.nextLine();
        System.out.println("Escreva a descricão do espaco");
        String descricao = scan.nextLine();
        int numero;
        exibirSalas();
        numero = scan.nextInt();
        scan.nextLine();
        switch (numero){
            case 1:
                administradorSistema.cadastrarEspaco(id,nome,valorHora,"Sala de reunião", descricao);
                break;
            case 2:
                administradorSistema.cadastrarEspaco(id,nome,valorHora,"Sala Privada", descricao);
                break;
            case 3:
                administradorSistema.cadastrarEspaco(id,nome,valorHora,"Estacão de trabalho",descricao);
                break;
            case 4:
                administradorSistema.cadastrarEspaco(id,nome,valorHora,"Auditorio",descricao);
                break;
            default:
                System.out.println("Opcão invalida");
                break;
        }
    }


    public void deletarEspaco(Scanner scan){
        System.out.println("Digite o ID:");
        Integer id  = scan.nextInt();
        scan.nextLine();
        administradorSistema.deletarEspaco(id);
    }


    public void buscarEspaco(Scanner scan){
        System.out.println("Digite o ID:");
        Integer id  = scan.nextInt();
        scan.nextLine();
        Espaco espaco = administradorSistema.buscarEspaco(id);
        System.out.println(espaco);
    }

    public void listarEspaco(){
        List<Espaco> espacos = administradorSistema.buscarEspacos();
        espacos.forEach(System.out::println);
    }



    public void execute(Scanner scan){
        {        int x = 0;
            while(x!=1){
                int numero;
                exibirMenu();
                numero = scan.nextInt();
                scan.nextLine();
                switch(numero){
                    case 1:
                        cadastrarEspaco(scan);
                        break;

                    case 2:
                        deletarEspaco(scan);
                        break;

                    case 3:
                        buscarEspaco(scan);
                        break;
                    case 4:
                        listarEspaco();
                        break;
                    case 5:
                        x = 1;
                        break;
                    default:
                        System.out.println("Opcão inválida!!!");
                        break;
                }
            }


        }
    }

}
