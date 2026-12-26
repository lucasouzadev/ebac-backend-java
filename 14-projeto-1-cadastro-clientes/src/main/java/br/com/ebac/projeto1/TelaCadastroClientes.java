package br.com.ebac.projeto1;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.Optional;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

final class TelaCadastroClientes extends JFrame {
    private final CadastroClientes cadastro;
    private final JTextField cpf = new JTextField(22);
    private final JTextField nome = new JTextField(22);
    private final JTextField email = new JTextField(22);
    private final JLabel mensagem = new JLabel("Informe os dados para cadastrar um cliente.");
    private final DefaultTableModel modelo = new DefaultTableModel(new String[]{"CPF", "Nome", "E-mail"}, 0) {
        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };
    private final JTable tabela = new JTable(modelo);

    TelaCadastroClientes(CadastroClientes cadastro) {
        super("Cadastro de clientes");
        this.cadastro = cadastro;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel formulario = new JPanel(new GridLayout(3, 2, 8, 6));
        adicionarCampo(formulario, "CPF", cpf);
        adicionarCampo(formulario, "Nome", nome);
        adicionarCampo(formulario, "E-mail", email);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEADING));
        adicionarBotao(botoes, "Cadastrar", this::cadastrar);
        adicionarBotao(botoes, "Buscar", this::buscar);
        adicionarBotao(botoes, "Atualizar", this::atualizar);
        adicionarBotao(botoes, "Excluir", this::excluir);
        adicionarBotao(botoes, "Limpar", this::limpar);

        JPanel cabecalho = new JPanel(new BorderLayout(0, 4));
        cabecalho.add(formulario, BorderLayout.CENTER);
        cabecalho.add(botoes, BorderLayout.SOUTH);

        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getSelectionModel().addListSelectionListener(evento -> {
            int linha = tabela.getSelectedRow();
            if (!evento.getValueIsAdjusting() && linha >= 0) {
                preencherCampos((String) modelo.getValueAt(linha, 0));
            }
        });

        JPanel conteudo = new JPanel(new BorderLayout(0, 8));
        conteudo.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        conteudo.add(cabecalho, BorderLayout.NORTH);
        conteudo.add(new JScrollPane(tabela), BorderLayout.CENTER);
        conteudo.add(mensagem, BorderLayout.SOUTH);
        add(conteudo);
        atualizarTabela();
        setSize(620, 390);
        setLocationRelativeTo(null);
    }

    private void adicionarCampo(JPanel painel, String texto, JTextField campo) {
        JLabel rotulo = new JLabel(texto);
        rotulo.setLabelFor(campo);
        painel.add(rotulo);
        painel.add(campo);
    }

    private void adicionarBotao(JPanel painel, String texto, Runnable acao) {
        JButton botao = new JButton(texto);
        botao.addActionListener(evento -> acao.run());
        painel.add(botao);
    }

    private void cadastrar() {
        if (!validarFormulario()) {
            return;
        }
        Cliente cliente = new Cliente(cpf.getText().trim(), nome.getText().trim(), email.getText().trim());
        if (cadastro.cadastrar(cliente)) {
            atualizarTabela();
            mensagem.setText("Cliente cadastrado.");
        } else {
            mensagem.setText("Já existe um cliente com este CPF.");
        }
    }

    private void buscar() {
        String valor = cpf.getText().trim();
        if (valor.isEmpty()) {
            mensagem.setText("Informe o CPF para buscar.");
            return;
        }
        mensagem.setText(preencherCampos(valor) ? "Cliente encontrado." : "Cliente não encontrado.");
    }

    private void atualizar() {
        if (!validarFormulario()) {
            return;
        }
        if (cadastro.atualizar(cpf.getText().trim(), nome.getText().trim(), email.getText().trim())) {
            atualizarTabela();
            mensagem.setText("Cliente atualizado.");
        } else {
            mensagem.setText("Cliente não encontrado.");
        }
    }

    private void excluir() {
        String valor = cpf.getText().trim();
        if (valor.isEmpty()) {
            mensagem.setText("Informe o CPF para excluir.");
            return;
        }
        if (cadastro.excluir(valor)) {
            atualizarTabela();
            limpar();
            mensagem.setText("Cliente excluído.");
        } else {
            mensagem.setText("Cliente não encontrado.");
        }
    }

    private boolean validarFormulario() {
        if (cpf.getText().isBlank() || nome.getText().isBlank() || email.getText().isBlank()) {
            mensagem.setText("Preencha o CPF, o nome e o e-mail.");
            return false;
        }
        return true;
    }

    private boolean preencherCampos(String valor) {
        Optional<Cliente> resultado = cadastro.buscar(valor);
        resultado.ifPresent(cliente -> {
            cpf.setText(cliente.getCpf());
            nome.setText(cliente.getNome());
            email.setText(cliente.getEmail());
        });
        return resultado.isPresent();
    }

    private void atualizarTabela() {
        modelo.setRowCount(0);
        for (Cliente cliente : cadastro.listar()) {
            modelo.addRow(new String[]{cliente.getCpf(), cliente.getNome(), cliente.getEmail()});
        }
    }

    private void limpar() {
        cpf.setText("");
        nome.setText("");
        email.setText("");
        tabela.clearSelection();
        mensagem.setText("Campos limpos.");
        cpf.requestFocusInWindow();
    }
}
