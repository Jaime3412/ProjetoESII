package config;

import java.util.ArrayList;
import java.util.List;
import enums.LogLevel;

public enum LogConfig {
    
    INSTANCE;
    private LogLevel level = LogLevel.INFO;
    private List<String> destinos = new ArrayList<>();
    private String mensagemFormato = "";

    public LogLevel getLogLevel() { return level; }
    public void setLogLevel(LogLevel level) { this.level = level; }

    public List<String> getDestinos() { return destinos; }
    public void addDestino(String destino) { destinos.add(destino); }

    public String getMensagemFormato() { return mensagemFormato; }
    public void setMensagemFormato(String formato) { this.mensagemFormato = formato; }
}
