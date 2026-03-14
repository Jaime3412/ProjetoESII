package factory;
import records.LogRecord;
import records.InfoLogRecord;


public class InfoLogFactory extends LogFactory{
    @Override
    public LogRecord createLog(String mensagem){
        return new InfoLogRecord(mensagem);
    }
}
