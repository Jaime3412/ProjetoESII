package factory;
import records.LogRecord;
import records.WarningLogRecord;

public class WarningLogFactory extends LogFactory{
    @Override
    public LogRecord createLog(String mensagem){
        return new WarningLogRecord(mensagem);
    }
}
