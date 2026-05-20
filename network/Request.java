package network;

public class Request {
    private String operacao;
    private int idHospedagem;
    private int idReserva;
    private String nomeCliente;
    private String cpfCliente;
    private String dataEntrada;
    private String dataSaida;

    public Request() {}

    public Request(String operacao, int idHospedagem, int idReserva, String nomeCliente, String cpfCliente, String dataEntrada, String dataSaida) {
        this.operacao = operacao;
        this.idHospedagem = idHospedagem;
        this.idReserva = idReserva;
        this.nomeCliente = nomeCliente;
        this.cpfCliente = cpfCliente;
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
    }

    public String getOperacao() { return operacao; }
    public int getIdHospedagem() { return idHospedagem; }
    public int getIdReserva() { return idReserva; }
    public String getNomeCliente() { return nomeCliente; }
    public String getCpfCliente() { return cpfCliente; }
    public String getDataEntrada() { return dataEntrada; }
    public String getDataSaida() { return dataSaida; }

    private static String esc(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private static String extractString(String json, String key) {
        String pattern = "\"" + key + "\"\\s*:\\s*\"";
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

    private static int extractInt(String json, String key) {
        int start = json.indexOf('"' + key + '"');
        if (start < 0) return 0;
        start = json.indexOf(':', start);
        if (start < 0) return 0;
        start++;
        while (start < json.length() && Character.isWhitespace(json.charAt(start))) start++;
        int end = start;
        while (end < json.length() && (Character.isDigit(json.charAt(end)) || json.charAt(end) == '-')) end++;
        try {
            return Integer.parseInt(json.substring(start, end));
        } catch (Exception e) {
            return 0;
        }
    }

    public String toJson() {
        return "{" +
                "\"operacao\":\"" + esc(operacao) + "\"," +
                "\"idHospedagem\":" + idHospedagem + "," +
                "\"idReserva\":" + idReserva + "," +
                "\"nomeCliente\":\"" + esc(nomeCliente) + "\"," +
                "\"cpfCliente\":\"" + esc(cpfCliente) + "\"," +
                "\"dataEntrada\":\"" + esc(dataEntrada) + "\"," +
                "\"dataSaida\":\"" + esc(dataSaida) + "\"" +
                "}";
    }

    public static Request fromJson(String json) {
        return new Request(
                extractString(json, "operacao"),
                extractInt(json, "idHospedagem"),
                extractInt(json, "idReserva"),
                extractString(json, "nomeCliente"),
                extractString(json, "cpfCliente"),
                extractString(json, "dataEntrada"),
                extractString(json, "dataSaida")
        );
    }
}
