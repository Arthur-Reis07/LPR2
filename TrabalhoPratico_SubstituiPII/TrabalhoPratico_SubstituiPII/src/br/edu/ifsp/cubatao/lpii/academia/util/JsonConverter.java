package br.edu.ifsp.cubatao.lpii.academia.util;

import br.edu.ifsp.cubatao.lpii.academia.model.AlunoAcademia;
import java.util.Locale;

/**
 * Classe utilitária responsável por converter um objeto AlunoAcademia
 * para sua representação formatada em JSON.
 */
public class JsonConverter {

    private JsonConverter() {
    }

    public static String toJson(AlunoAcademia aluno) {
        if (aluno == null) {
            return "{}";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        sb.append("  \"nome\": \"").append(escapeJson(aluno.getNome())).append("\",\n");
        sb.append("  \"idade\": ").append(aluno.getIdade()).append(",\n");
        sb.append("  \"peso\": ").append(String.format(Locale.US, "%.2f", aluno.getPeso())).append(",\n");
        sb.append("  \"altura\": ").append(String.format(Locale.US, "%.2f", aluno.getAltura())).append(",\n");
        sb.append("  \"objetivo\": \"").append(escapeJson(aluno.getObjetivo())).append("\"\n");
        sb.append("}");
        return sb.toString();
    }

    private static String escapeJson(String valor) {
        if (valor == null) {
            return "";
        }
        return valor
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
