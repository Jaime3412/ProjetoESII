package records;

import java.time.format.DateTimeFormatter;

import enums.LogLevel;

public class WarningLogRecord extends LogRecord{
    
    public WarningLogRecord(String mensagem){
        super(mensagem, LogLevel.WARNING);
    }

    @Override
    public String format(){
        return "["+timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))+"] " + " ["+nivel.getLabel()+"] " + mensagem;
    }
}
