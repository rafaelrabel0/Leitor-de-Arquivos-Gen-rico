public class ProcessadorArquivos {
    public void processar(LeitorArquivo leitor, String caminho) {
        System.out.println("====================================");
        System.out.println("Processador: Iniciando processamento de arquivo...");
        System.out.println("Processador: Usando leitor para o formato: " + leitor.getFormato());
        System.out.println("Processador: Arquivo lido com sucesso.");
    }
}