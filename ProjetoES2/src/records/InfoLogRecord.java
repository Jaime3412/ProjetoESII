package records;

import java.time.format.DateTimeFormatter;

import enums.LogLevel;

public class InfoLogRecord extends LogRecord{
    
    public InfoLogRecord(String mensagem){
        super(mensagem, LogLevel.INFO);
    }

    @Override
    public String format(){
        return "["+timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))+"] " + " ["+nivel.getLabel()+"] " + mensagem;
    }
}
