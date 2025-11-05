public class LeitorCSV implements LeitorArquivo {

    @Override
    public void lerArquivo(String caminhoArquivo) {
        System.out.println("Lendo arquivo CSV: " + caminhoArquivo);
        System.out.println("--- Início do Parsing CSV ---");
        System.out.println("Cabeçalho: nome;email;idade");
        System.out.println("Linha 1: 'Ana';'ana@email.com';'30'");
        System.out.println("Linha 2: 'Bruno';'bruno@email.com';'25'");
        System.out.println("--- Fim do Conteúdo ---");
    }

    @Override
    public String getFormato() {
        return "CSV";
    }
}