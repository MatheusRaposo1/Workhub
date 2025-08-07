package untitled.src.fronteira;

import untitled.src.controle.AdministradorSistema;
import untitled.src.excecoes.FalhaPersistenciaException;

import java.util.Scanner;

public class MenuPrincipal {

    private final AdministradorSistema administradorSistema;

    public MenuPrincipal(AdministradorSistema administradorSistema){
        this.administradorSistema = administradorSistema;
    }


    private void exibirMenu(){
        System.out.println("Menu Principal");
        System.out.println("Opcão 1: Menu do Cliente");
        System.out.println("Opcão 2: Menu do Espaco");
        System.out.println("Opcão 3: Menu de Reserva");
        System.out.println("Opcão 4: menu de Relatorios");
        System.out.println("Opcão 5: Sair");
        System.out.println("Escolha uma opcão:");
    }


    public void execute(){

        Scanner scan = new Scanner(System.in);
        int x = 0;
        while(x!=1){
            int numero;
            exibirMenu();
            numero = scan.nextInt();
            scan.nextLine();
            switch(numero){
                case 1:
                    MenuCliente menuCliente = new MenuCliente(administradorSistema);
                    menuCliente.execute(scan);
                    break;

                case 2:
                    MenuEspacos menuEspacos = new MenuEspacos(administradorSistema);
                    menuEspacos.execute(scan);
                    break;

                case 3:
                    MenuReservas menuReservas = new MenuReservas(administradorSistema);
                    menuReservas.execute(scan);
                    break;
                case 4:
                    MenuRelatorios menuRelatorios = new MenuRelatorios(administradorSistema);
                    menuRelatorios.execute(scan);
                    break;
                case 5:
                    System.out.println("Salvando dados...");
                    try {
                        administradorSistema.salvarDados();
                        System.out.println("Dados salvos com sucesso!");
                    } catch (FalhaPersistenciaException e) {
                        System.err.println("Erro ao salvar dados: " + e.getMessage());
                    }
                    System.out.println("Obrigado por usar o WorkHub!");
                    x = 1;
                    break;
                default:
                    System.out.println("Opcão inválida!!!");
                    break;
            }
        }


    }

}
