package untitled.src;

import untitled.src.controle.AdministradorSistema;
import untitled.src.fronteira.MenuPrincipal;


public class Main {
    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("      BEM-VINDO AO WORKHUB SYSTEM      ");
        System.out.println("   Sistema de Gestão de Coworking      ");
        System.out.println("=====================================");

        try {

            AdministradorSistema administradorSistema = new AdministradorSistema();


            MenuPrincipal menuPrincipal = new MenuPrincipal(administradorSistema);


            menuPrincipal.execute();

        } catch (Exception e) {
            System.err.println("Erro crítico no sistema: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("Sistema finalizado.");
    }
}
