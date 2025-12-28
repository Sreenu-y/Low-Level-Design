//class Logger {
//    private static Logger instance = null;
//
//    private Logger () {}
//
//    public static  Logger getInstance() {
//        if(instance == null) {
//            instance = new Logger();
//        }
//        return instance;
//    }
//
//    public void log(String message) {
//        System.out.println("Log: " + message);
//    }
//}


//public class SingletonDesignPatternExample {
//    public static void main(String[] args) {
//        Logger logger = Logger.getInstance();
//        logger.log("Logging");
//    }
//}

//synchronized singleton pattern
//class Logger {
//    private static Logger instance = null;
//
//    private Logger () {}
//
//    public static synchronized   Logger getInstance() {
//        if(instance == null) {
//            instance = new Logger();
//        }
//        return instance;
//    }
//
//    public void log(String message) {
//        System.out.println("Log: " + message);
//    }
//}
//
//
//public class SingletonDesignPatternExample {
//    public static void main(String[] args) {
//        Logger logger = Logger.getInstance();
//        logger.log("Logging");
//    }
//}



//Double-Checked locking using volatile and synchronize block singleton pattern
class Logger {
    private static volatile Logger instance = null;

    private Logger () {}

    public static Logger getInstance() {  //DOUBLE CHECKING USING SYNCHRONIZED
        if(instance == null) {
            synchronized (Logger.class) {
                if(instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    public void log(String message) {
        System.out.println("Log: " + message);
    }
}


public class SingletonDesignPatternExample {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();
        logger.log("Logging");

    }
}
