package untitled.src.persistencia;

import untitled.src.controle.RepositorioClientes;
import untitled.src.controle.RepositorioEspacos;
import untitled.src.controle.RepositorioReservas;
import untitled.src.excecoes.FalhaPersistenciaException;

import java.io.*;

public class GerenciadorPersistencia {
    private static final String ARQUIVO_CLIENTES = "dados/clientes.dat";
    private static final String ARQUIVO_ESPACOS = "dados/espacos.dat";
    private static final String ARQUIVO_RESERVAS = "dados/reservas.dat";

    public static void salvarDados(RepositorioClientes repoClientes, RepositorioEspacos repoEspacos, RepositorioReservas repoReservas) throws FalhaPersistenciaException {
        criarDiretorio();
        salvarClientes(repoClientes);
        salvarEspacos(repoEspacos);
        salvarReservas(repoReservas);
    }

    public static void carregarDados(RepositorioClientes repoClientes, RepositorioEspacos repoEspacos, RepositorioReservas repoReservas) throws FalhaPersistenciaException {
        carregarClientes(repoClientes);
        carregarEspacos(repoEspacos);
        carregarReservas(repoReservas);
    }

    private static void criarDiretorio() throws FalhaPersistenciaException {
        File diretorio = new File("dados");
        if (!diretorio.exists() && !diretorio.mkdirs()) {
            throw new FalhaPersistenciaException("Não foi possível criar o diretório de dados.");
        }
    }

    private static void salvarClientes(RepositorioClientes repo) throws FalhaPersistenciaException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO_CLIENTES))) {
            oos.writeObject(repo);
            System.out.println("Clientes salvos com sucesso!");
        } catch (IOException e) {
            throw new FalhaPersistenciaException("salvar", ARQUIVO_CLIENTES, e);
        }
    }

    private static void salvarEspacos(RepositorioEspacos repo) throws FalhaPersistenciaException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO_ESPACOS))) {
            oos.writeObject(repo);
            System.out.println("Espaços salvos com sucesso!");
        } catch (IOException e) {
            throw new FalhaPersistenciaException("salvar", ARQUIVO_ESPACOS, e);
        }
    }

    private static void salvarReservas(RepositorioReservas repo) throws FalhaPersistenciaException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO_RESERVAS))) {
            oos.writeObject(repo);
            System.out.println("Reservas salvas com sucesso!");
        } catch (IOException e) {
            throw new FalhaPersistenciaException("salvar", ARQUIVO_RESERVAS, e);
        }
    }

    private static void carregarClientes(RepositorioClientes repo) throws FalhaPersistenciaException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARQUIVO_CLIENTES))) {
            RepositorioClientes repoCarregado = (RepositorioClientes) ois.readObject();
            repo.getClientes().clear();
            repo.getClientes().putAll(repoCarregado.getClientes());
            System.out.println("Clientes carregados com sucesso!");
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo de clientes não encontrado. Iniciando com repositório vazio.");
        } catch (IOException | ClassNotFoundException e) {
            throw new FalhaPersistenciaException("carregar", ARQUIVO_CLIENTES, e);
        }
    }

    private static void carregarEspacos(RepositorioEspacos repo) throws FalhaPersistenciaException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARQUIVO_ESPACOS))) {
            RepositorioEspacos repoCarregado = (RepositorioEspacos) ois.readObject();
            repo.getEspacos().clear();
            repo.getEspacos().putAll(repoCarregado.getEspacos());
            System.out.println("Espaços carregados com sucesso!");
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo de espaços não encontrado");
        } catch (IOException | ClassNotFoundException e) {
            throw new FalhaPersistenciaException("carregar", ARQUIVO_ESPACOS, e);
        }
    }

    private static void carregarReservas(RepositorioReservas repo) throws FalhaPersistenciaException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARQUIVO_RESERVAS))) {
            RepositorioReservas repoCarregado = (RepositorioReservas) ois.readObject();
            repo.getReservas().clear();
            repo.getReservas().putAll(repoCarregado.getReservas());
            System.out.println("Reservas carregadas com sucesso!");
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo de reservas não encontrado.");
        } catch (IOException | ClassNotFoundException e) {
            throw new FalhaPersistenciaException("carregar", ARQUIVO_RESERVAS, e);
        }
    }
}
