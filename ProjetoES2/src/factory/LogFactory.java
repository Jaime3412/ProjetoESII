package factory;

import records.LogRecord;

public abstract class LogFactory {
    public abstract LogRecord createLog(String mensagem);
}
