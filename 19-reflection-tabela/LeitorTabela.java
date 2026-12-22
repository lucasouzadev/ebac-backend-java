public class LeitorTabela {
    public static void main(String[] args) {
        Tabela tabela = Cliente.class.getAnnotation(Tabela.class);
        if (tabela == null) {
            throw new IllegalStateException("A entidade Cliente não declara @Tabela");
        }
        System.out.println(tabela.value());
    }
}
