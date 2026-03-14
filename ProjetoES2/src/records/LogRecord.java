package records;
import java.time.LocalDateTime;
import enums.LogLevel;

public abstract class LogRecord {
    
    protected LocalDateTime timestamp;
    protected String mensagem;
    protected LogLevel nivel;

    protected LogRecord(String mensagem, LogLevel nivel){
        this.timestamp = LocalDateTime.now();
        this.mensagem = mensagem;
        this.nivel = nivel;
    }

    public String getMensagem(){
        return mensagem;
    }

    public LogLevel getNivel(){
        return nivel;
    }

    public LocalDateTime getTimeStamp(){
        return timestamp;
    }

    public abstract String format();
}
