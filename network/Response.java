package network;

import java.util.List;

public class Response {
    private boolean sucesso;
    private String mensagem;
    private double valorTotal;
    private String dados;

    public Response() {}

    public Response(boolean sucesso, String mensagem, double valorTotal, String dados) {
        this.sucesso = sucesso;
        this.mensagem = mensagem;
        this.valorTotal = valorTotal;
        this.dados = dados;
    }

    public boolean isSucesso() { return sucesso; }
    public String getMensagem() { return mensagem; }
    public double getValorTotal() { return valorTotal; }
    public String getDados() { return dados; }

    private static String esc(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    public String toJson() {
        return "{" +
                "\"sucesso\":" + sucesso + "," +
                "\"mensagem\":\"" + esc(mensagem) + "\"," +
                "\"valorTotal\":" + valorTotal + "," +
                "\"dados\":\"" + esc(dados) + "\"" +
                "}";
    }

    private static String extractString(String json, String key) {
        int start = json.indexOf('"' + key + '"');
        if (start < 0) return "";
        start = json.indexOf(':', start);
        if (start < 0) return "";
        start++;
        while (start < json.length() && Character.isWhitespace(json.charAt(start))) start++;
        if (start >= json.length() || json.charAt(start) != '"') return "";
        start++;
        StringBuilder sb = new StringBuilder();
        boolean escape = false;
        for (int i = start; i < json.length(); i++) {
            char c = json.charAt(i);
            if (escape) {
                sb.append(c);
                escape = false;
            } else if (c == '\\') {
                escape = true;
            } else if (c == '"') {
                return sb.toString();
            } else {
                sb.append(c);
            }
        }
        return "";
    }

    private static boolean extractBoolean(String json, String key) {
        int start = json.indexOf('"' + key + '"');
        if (start < 0) return false;
        start = json.indexOf(':', start);
        if (start < 0) return false;
        start++;
        while (start < json.length() && Character.isWhitespace(json.charAt(start))) start++;
        return json.startsWith("true", start);
    }

    private static double extractDouble(String json, String key) {
        int start = json.indexOf('"' + key + '"');
        if (start < 0) return 0.0;
        start = json.indexOf(':', start);
        if (start < 0) return 0.0;
        start++;
        while (start < json.length() && Character.isWhitespace(json.charAt(start))) start++;
        int end = start;
        while (end < json.length() && (Character.isDigit(json.charAt(end)) || json.charAt(end) == '.' || json.charAt(end) == '-')) end++;
        try {
            return Double.parseDouble(json.substring(start, end));
        } catch (Exception e) {
            return 0.0;
        }
    }

    public static Response fromJson(String json) {
        return new Response(
                extractBoolean(json, "sucesso"),
                extractString(json, "mensagem"),
                extractDouble(json, "valorTotal"),
                extractString(json, "dados")
        );
    }

    public static String joinLines(List<String> items) {
        return String.join(" | ", items);
    }
}
