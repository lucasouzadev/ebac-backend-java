programa
{
    funcao inicio()
    {
        caracter opcao
        escreva("Despertador tocou? (s/n): ")
        leia(opcao)

        se (opcao == 's' ou opcao == 'S')
        {
            escreva("Desligar o despertador.\n")
            escreva("Sentar e levantar da cama.\n")
            escreva("Fazer a higiene pessoal.\n")
            escreva("Vestir-se e tomar café da manhã.\n")
            escreva("Conferir os itens necessários e começar o dia.\n")
        }
        senao
        {
            escreva("Continuar descansando.\n")
        }
    }
}
