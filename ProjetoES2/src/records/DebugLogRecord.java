package records;

import java.time.format.DateTimeFormatter;

import enums.LogLevel;

public class DebugLogRecord extends LogRecord{
    
    public DebugLogRecord(String mensagem){
        super(mensagem, LogLevel.DEBUG);
    }

    @Override
    public String format(){
        return "["+timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))+"] " + " ["+nivel.getLabel()+"] " + mensagem;
    }
}
