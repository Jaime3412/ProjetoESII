package enums;
public enum LogLevel {
    DEBUG("[DEBUG]"), 
    INFO("[INFO]"), 
    WARNING("[WARNING]"), 
    ERROR("[ERROR]");

    private final String label;

    LogLevel(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }
}