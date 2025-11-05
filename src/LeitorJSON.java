public class LeitorJSON implements LeitorArquivo {

    @Override
    public void lerArquivo(String caminhoArquivo) {
        System.out.println("Lendo arquivo JSON: " + caminhoArquivo);
        System.out.println("--- Início do Parsing JSON ---");
        System.out.println("Objeto Raiz {");
        System.out.println("  'usuario': 'Carlos',");
        System.out.println("  'id': 1024,");
        System.out.println("  'config': { 'tema': 'escuro', 'ativo': true }");
        System.out.println("}");
        System.out.println("--- Fim do Conteúdo ---");
    }

    @Override
    public String getFormato() {
        return "JSON";
    }
}