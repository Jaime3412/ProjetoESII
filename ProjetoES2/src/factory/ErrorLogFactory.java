package factory;
import records.LogRecord;
import records.ErrorLogRecord;

public class ErrorLogFactory extends LogFactory{
    @Override
    public LogRecord createLog(String mensagem){
        return new ErrorLogRecord(mensagem);
    }
}
