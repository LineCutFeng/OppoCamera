package javolution.util;

import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import javolution.context.LogContext;

/* loaded from: classes4.dex */
public class StandardLog extends LogContext {
    private Logger _logger;

    public StandardLog() {
        this(Logger.getLogger(""));
    }

    public static void config(String str) {
        LogContext currentLogContext = LogContext.getCurrentLogContext();
        if (currentLogContext instanceof StandardLog) {
            ((StandardLog) currentLogContext)._logger.config(str);
        }
    }

    public static void entering(String str, String str2) {
        LogContext currentLogContext = LogContext.getCurrentLogContext();
        if (currentLogContext instanceof StandardLog) {
            ((StandardLog) currentLogContext)._logger.entering(str, str2);
            return;
        }
        LogContext.debug((CharSequence) ("Entering " + str + "." + str2));
    }

    public static void exiting(String str, String str2) {
        LogContext currentLogContext = LogContext.getCurrentLogContext();
        if (currentLogContext instanceof StandardLog) {
            ((StandardLog) currentLogContext)._logger.exiting(str, str2);
            return;
        }
        LogContext.debug((CharSequence) ("Exiting " + str + "." + str2));
    }

    public static void fine(String str) {
        LogContext currentLogContext = LogContext.getCurrentLogContext();
        if (currentLogContext instanceof StandardLog) {
            ((StandardLog) currentLogContext)._logger.fine(str);
        }
    }

    public static void finer(String str) {
        LogContext currentLogContext = LogContext.getCurrentLogContext();
        if (currentLogContext instanceof StandardLog) {
            ((StandardLog) currentLogContext)._logger.finer(str);
        }
    }

    public static void finest(String str) {
        LogContext currentLogContext = LogContext.getCurrentLogContext();
        if (currentLogContext instanceof StandardLog) {
            ((StandardLog) currentLogContext)._logger.finest(str);
        }
    }

    public static boolean isLoggable(Level level) {
        LogContext currentLogContext = LogContext.getCurrentLogContext();
        if (currentLogContext instanceof StandardLog) {
            return ((StandardLog) currentLogContext)._logger.isLoggable(level);
        }
        if (level.intValue() >= Level.SEVERE.intValue()) {
            return LogContext.isErrorLogged();
        }
        if (level.intValue() >= Level.WARNING.intValue()) {
            return LogContext.isWarningLogged();
        }
        if (level.intValue() >= Level.INFO.intValue()) {
            return LogContext.isInfoLogged();
        }
        if (level.intValue() >= Level.FINE.intValue()) {
            return LogContext.isDebugLogged();
        }
        return false;
    }

    public static void log(LogRecord logRecord) {
        LogContext currentLogContext = LogContext.getCurrentLogContext();
        if (currentLogContext instanceof StandardLog) {
            ((StandardLog) currentLogContext)._logger.log(logRecord);
            return;
        }
        Throwable thrown = logRecord.getThrown();
        if (thrown != null) {
            LogContext.error(thrown, (CharSequence) logRecord.getMessage());
        } else if (logRecord.getLevel().intValue() >= Level.SEVERE.intValue()) {
            LogContext.error((CharSequence) logRecord.getMessage());
        } else if (logRecord.getLevel().intValue() >= Level.WARNING.intValue()) {
            LogContext.warning((CharSequence) logRecord.getMessage());
        } else if (logRecord.getLevel().intValue() >= Level.INFO.intValue()) {
            LogContext.info((CharSequence) logRecord.getMessage());
        } else if (logRecord.getLevel().intValue() > Level.FINE.intValue()) {
            LogContext.debug((CharSequence) logRecord.getMessage());
        }
    }

    public static void severe(String str) {
        LogContext currentLogContext = LogContext.getCurrentLogContext();
        if (currentLogContext instanceof StandardLog) {
            ((StandardLog) currentLogContext)._logger.severe(str);
        } else {
            LogContext.warning((CharSequence) str);
        }
    }

    public static void throwing(String str, String str2, Throwable th) {
        LogContext currentLogContext = LogContext.getCurrentLogContext();
        if (currentLogContext instanceof StandardLog) {
            ((StandardLog) currentLogContext)._logger.throwing(str, str2, th);
            return;
        }
        LogContext.error(th, (CharSequence) ("Thrown by " + str + "." + str2));
    }

    public final Logger getLogger() {
        return this._logger;
    }

    @Override // javolution.context.LogContext
    public boolean isLogged(String str) {
        if (str.equals("debug")) {
            return this._logger.isLoggable(Level.FINE);
        }
        if (str.equals("info")) {
            return this._logger.isLoggable(Level.INFO);
        }
        if (str.equals("warning")) {
            return this._logger.isLoggable(Level.WARNING);
        }
        if (str.equals("error")) {
            return this._logger.isLoggable(Level.SEVERE);
        }
        return true;
    }

    @Override // javolution.context.LogContext
    public void logDebug(CharSequence charSequence) {
        this._logger.fine(charSequence.toString());
    }

    @Override // javolution.context.LogContext
    public void logError(Throwable th, CharSequence charSequence) {
        String str;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = "";
        }
        if (th != null) {
            str = th.toString() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + str;
        }
        this._logger.severe(str);
    }

    @Override // javolution.context.LogContext
    public void logInfo(CharSequence charSequence) {
        this._logger.info(charSequence.toString());
    }

    @Override // javolution.context.LogContext
    public void logMessage(String str, CharSequence charSequence) {
        Logger logger = this._logger;
        logger.info("[" + str + "] " + ((Object) charSequence));
    }

    @Override // javolution.context.LogContext
    public void logWarning(CharSequence charSequence) {
        this._logger.warning(charSequence.toString());
    }

    public StandardLog(Logger logger) {
        this._logger = logger;
    }
}
