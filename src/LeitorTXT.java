public class LeitorTXT implements LeitorArquivo {

    @Override
    public void lerArquivo(String caminhoArquivo) {
        System.out.println("Lendo arquivo TXT: " + caminhoArquivo);
        System.out.println("--- Início do Conteúdo TXT ---");
        System.out.println("Esta é a linha 1 do arquivo de texto.");
        System.out.println("Esta é a linha 2, com dados simples.");
        System.out.println("--- Fim do Conteúdo ---");
    }

    @Override
    public String getFormato() {
        return "TXT";
    }
}