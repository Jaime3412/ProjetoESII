package records;

import java.time.format.DateTimeFormatter;

import enums.LogLevel;

public class ErrorLogRecord extends LogRecord{
    
    public ErrorLogRecord(String mensagem){
        super(mensagem, LogLevel.ERROR);
    }

    @Override
    public String format(){
        return "["+timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))+"] " + " ["+nivel.getLabel()+"] " + mensagem;
    }
}
