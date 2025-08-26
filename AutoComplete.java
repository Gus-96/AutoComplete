import java.util.ArrayList;
import java.util.List;

public class AutoComplete {
    public static void main(String[] args) {

        // Váriavel enviada pelo frontend
        String cidadeDigitada = "alt";

        // Lista de Cidades do Paraná
        String[] cidades = {"Abatiá", "Adrianópolis", "Agudos do Sul", "Almirante Tamandaré", "Altamira do Paraná",
                "Alto Paraíso", "Alto Paraná", "Alto Piquiri", "Altônia", "Alvorada do Sul",
                "Amaporã", "Ampére", "Anahy", "Andirá", "Antonina",
                "Apucarana", "Arapongas", "Arapoti", "Arapuã", "Araruna",
                "Araucária", "Ariranha do Ivaí", "Assaí", "Assis Chateaubriand", "Astorga",
                "Atalaia"};

        // Formatar textos antes de comparar
        String cidadeDigitadaMaiuscula = cidadeDigitada.toUpperCase();

        List<String> cidadesMaiuscula = new ArrayList<>();

        for (String texto : cidades) {
            cidadesMaiuscula.add(texto.toUpperCase());
        }

        // Compara o texto com o array de cidades e gera um array de cidades compativeis
        List<String> cidadesCompativeis = new ArrayList<>();

        for (String cidade : cidadesMaiuscula) {
            if (cidade.startsWith(cidadeDigitadaMaiuscula)) {
                cidadesCompativeis.add(cidade);
            }
        }

        System.out.println("Cidades do Paraná que começam com '" + cidadeDigitada + "': " + cidadesCompativeis);
    }
}