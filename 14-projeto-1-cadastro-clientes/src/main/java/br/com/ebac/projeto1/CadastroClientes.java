package br.com.ebac.projeto1;
import java.util.*;
public class CadastroClientes {
 private final Map<String,Cliente> clientes=new LinkedHashMap<>();
 public boolean cadastrar(Cliente cliente){return clientes.putIfAbsent(cliente.getCpf(),cliente)==null;}
 public Optional<Cliente> buscar(String cpf){return Optional.ofNullable(clientes.get(cpf));}
 public boolean atualizar(String cpf,String nome,String email){Cliente c=clientes.get(cpf);if(c==null)return false;c.atualizar(nome,email);return true;}
 public boolean excluir(String cpf){return clientes.remove(cpf)!=null;}
 public List<Cliente> listar(){return List.copyOf(clientes.values());}
 public static void main(String[] args){var cadastro=new CadastroClientes();try(var sc=new Scanner(System.in)){while(true){System.out.println("\n1 Cadastrar | 2 Buscar | 3 Listar | 4 Atualizar | 5 Excluir | 0 Sair");String opcao=sc.nextLine().trim();switch(opcao){case "1"->{System.out.print("CPF: ");String cpf=sc.nextLine();System.out.print("Nome: ");String nome=sc.nextLine();System.out.print("E-mail: ");String email=sc.nextLine();System.out.println(cadastro.cadastrar(new Cliente(cpf,nome,email))?"Cadastrado":"CPF já existe");}case "2"->{System.out.print("CPF: ");System.out.println(cadastro.buscar(sc.nextLine()).orElse(null));}case "3"->cadastro.listar().forEach(System.out::println);case "4"->{System.out.print("CPF: ");String cpf=sc.nextLine();System.out.print("Novo nome: ");String nome=sc.nextLine();System.out.print("Novo e-mail: ");String email=sc.nextLine();System.out.println(cadastro.atualizar(cpf,nome,email)?"Atualizado":"Cliente não encontrado");}case "5"->{System.out.print("CPF: ");System.out.println(cadastro.excluir(sc.nextLine())?"Excluído":"Cliente não encontrado");}case "0"->{return;}default->System.out.println("Opção inválida");}}}}
}
