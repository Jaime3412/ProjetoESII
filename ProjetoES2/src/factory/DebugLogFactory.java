package factory;
import records.LogRecord;
import records.DebugLogRecord;


public class DebugLogFactory extends LogFactory{
    @Override
    public LogRecord createLog(String mensagem){
        return new DebugLogRecord(mensagem);
    }
}
