import config.LogConfig;
import enums.LogLevel;
import factory.DebugLogFactory;
import factory.ErrorLogFactory;
import factory.InfoLogFactory;
import factory.LogFactory;
import factory.WarningLogFactory;
import records.LogRecord;

public class App {
    public static void main(String[] args) throws Exception {
        // ══════════════════════════════════
        // M1 — Teste do Singleton (LogConfig)
        // ══════════════════════════════════
        System.out.println("=== M1 - Singleton ===");
 
        // Obter a instância
        LogConfig config = LogConfig.INSTANCE;
        config.setLogLevel(LogLevel.DEBUG);
        config.addDestino("consola");
        config.addDestino("ficheiro");
 
        System.out.println("Nível de log: " + config.getLogLevel().getLabel());
        System.out.println("Destinos: " + config.getDestinos());
 
        // Provar que é Singleton — a mesma instância
        LogConfig config2 = LogConfig.INSTANCE;
        System.out.println("É o mesmo objeto? " + (config == config2));
 
        System.out.println();
 
        // ══════════════════════════════════
        // M2 — Teste do Factory Method
        // ══════════════════════════════════
        System.out.println("=== M2 - Factory Method ===");
 
        // Criar as factories
        LogFactory infoFactory    = new InfoLogFactory();
        LogFactory warningFactory = new WarningLogFactory();
        LogFactory errorFactory   = new ErrorLogFactory();
        LogFactory debugFactory   = new DebugLogFactory();
 
        // Criar logs com cada factory
        LogRecord infoLog    = infoFactory.createLog("Servidor iniciado com sucesso");
        LogRecord warningLog = warningFactory.createLog("Memória acima de 80%");
        LogRecord errorLog   = errorFactory.createLog("Falha na ligação à base de dados");
        LogRecord debugLog   = debugFactory.createLog("Variável x = 42");
 
        // Imprimir os logs formatados
        System.out.println(infoLog.format());
        System.out.println(warningLog.format());
        System.out.println(errorLog.format());
        System.out.println(debugLog.format());
    }
}

