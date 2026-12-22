package br.com.ebac.projeto1;
import java.util.Objects;
public class Cliente {
 private final String cpf; private String nome; private String email;
 public Cliente(String cpf,String nome,String email){this.cpf=Objects.requireNonNull(cpf);this.nome=Objects.requireNonNull(nome);this.email=Objects.requireNonNull(email);}
 public String getCpf(){return cpf;} public String getNome(){return nome;} public String getEmail(){return email;}
 public void atualizar(String nome,String email){this.nome=Objects.requireNonNull(nome);this.email=Objects.requireNonNull(email);}
 @Override public String toString(){return "Cliente{cpf='"+cpf+"', nome='"+nome+"', email='"+email+"'}";}
}
