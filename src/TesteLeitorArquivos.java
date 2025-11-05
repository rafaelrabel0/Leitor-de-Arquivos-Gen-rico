public class TesteLeitorArquivos {

    public static void main(String[] args) {
        System.out.println("========= PROCESSADOR DE ARQUIVOS GENÉRICO =========");
        ProcessadorArquivos processador = new ProcessadorArquivos();
        LeitorArquivo leitorTxt = new LeitorTXT();
        LeitorArquivo leitorCsv = new LeitorCSV();
        LeitorArquivo leitorJson = new LeitorJSON();
        processador.processar(leitorTxt, "C:/documentos/meu_diario.txt");
        processador.processar(leitorCsv, "C:/data/relatorio_vendas_2025.csv");
        processador.processar(leitorJson, "/etc/config/app_settings.json");

        System.out.println("====================================");
        System.out.println("========= TESTES CONCLUÍDOS =========");
    }
}