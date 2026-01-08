package javolution.context;

import com.oplus.aiunit.vision.br4;
import com.oplus.aiunit.vision.gsd;
import javolution.text.Text;
import javolution.text.TextBuilder;
import javolution.util.StandardLog;

/* loaded from: classes4.dex */
public abstract class LogContext extends Context {
    private static volatile LogContext _Default = new StandardLog();
    public static final Class<? extends LogContext> STANDARD = StandardLog.class;
    public static final Class<? extends LogContext> NULL = f.class;
    public static final Class<? extends LogContext> SYSTEM_OUT = g.class;
    public static final Class<? extends LogContext> CONSOLE = e.class;
    public static final br4<Class<? extends LogContext>> DEFAULT = new a();

    /* loaded from: classes4.dex */
    public static class a extends br4 {
        public a() {
            super(StandardLog.class);
        }
    }

    /* loaded from: classes4.dex */
    public static class b extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new e(null);
        }
    }

    /* loaded from: classes4.dex */
    public static class c extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new f(null);
        }
    }

    /* loaded from: classes4.dex */
    public static class d extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new g(null);
        }
    }

    /* loaded from: classes4.dex */
    public static class e extends g {
        private e() {
            super(null);
        }

        public /* synthetic */ e(a aVar) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class f extends g {
        private f() {
            super(null);
        }

        @Override // javolution.context.LogContext
        public boolean isLogged(String str) {
            return false;
        }

        public /* synthetic */ f(a aVar) {
            this();
        }

        @Override // javolution.context.LogContext.g, javolution.context.LogContext
        public void logMessage(String str, CharSequence charSequence) {
        }
    }

    /* loaded from: classes4.dex */
    public static class g extends LogContext {
        private g() {
        }

        @Override // javolution.context.LogContext
        public void logMessage(String str, CharSequence charSequence) {
            System.out.print("[");
            System.out.print(str);
            System.out.print("] ");
            System.out.println(charSequence);
        }

        public /* synthetic */ g(a aVar) {
            this();
        }
    }

    static {
        gsd.f(new b(), e.class);
        gsd.f(new c(), f.class);
        gsd.f(new d(), g.class);
    }

    public static void debug(CharSequence charSequence) {
        getCurrentLogContext().logDebug(charSequence);
    }

    public static void error(Throwable th) {
        getCurrentLogContext().logError(th, null);
    }

    public static LogContext getCurrentLogContext() {
        for (Context currentContext = Context.getCurrentContext(); currentContext != null; currentContext = currentContext.getOuter()) {
            if (currentContext instanceof LogContext) {
                return (LogContext) currentContext;
            }
        }
        return _Default;
    }

    public static LogContext getDefault() {
        return _Default;
    }

    public static void info(CharSequence charSequence) {
        getCurrentLogContext().logInfo(charSequence);
    }

    public static boolean isDebugLogged() {
        return getCurrentLogContext().isLogged("debug");
    }

    public static boolean isErrorLogged() {
        return getCurrentLogContext().isLogged("error");
    }

    public static boolean isInfoLogged() {
        return getCurrentLogContext().isLogged("info");
    }

    public static boolean isWarningLogged() {
        return getCurrentLogContext().isLogged("warning");
    }

    public static void warning(CharSequence charSequence) {
        getCurrentLogContext().logWarning(charSequence);
    }

    public boolean isLogged(String str) {
        return true;
    }

    public void logDebug(CharSequence charSequence) {
        logMessage("debug", charSequence);
    }

    public void logError(Throwable th, CharSequence charSequence) {
        TextBuilder newInstance = TextBuilder.newInstance();
        if (th != null) {
            try {
                newInstance.append(th.getClass().getName());
                newInstance.append(" - ");
            } catch (Throwable th2) {
                TextBuilder.recycle(newInstance);
                throw th2;
            }
        }
        if (charSequence != null) {
            newInstance.append(charSequence);
        } else if (th != null) {
            newInstance.append(th.getMessage());
        }
        if (th != null) {
            for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                newInstance.append("\n\tat ");
                newInstance.append(stackTraceElement);
            }
        }
        logMessage("error", newInstance);
        TextBuilder.recycle(newInstance);
    }

    public void logInfo(CharSequence charSequence) {
        logMessage("info", charSequence);
    }

    public abstract void logMessage(String str, CharSequence charSequence);

    public void logWarning(CharSequence charSequence) {
        logMessage("warning", charSequence);
    }

    public static void debug(Object obj) {
        LogContext currentLogContext = getCurrentLogContext();
        if (currentLogContext.isLogged("debug")) {
            currentLogContext.logDebug(Text.valueOf(obj));
        }
    }

    public static void error(Throwable th, CharSequence charSequence) {
        getCurrentLogContext().logError(th, charSequence);
    }

    public static void info(Object obj) {
        LogContext currentLogContext = getCurrentLogContext();
        if (currentLogContext.isLogged("info")) {
            currentLogContext.logInfo(Text.valueOf(obj));
        }
    }

    public static void warning(Object obj) {
        LogContext currentLogContext = getCurrentLogContext();
        if (currentLogContext.isLogged("warning")) {
            currentLogContext.logWarning(Text.valueOf(obj));
        }
    }

    public static void error(Throwable th, Object obj) {
        LogContext currentLogContext = getCurrentLogContext();
        if (currentLogContext.isLogged("error")) {
            currentLogContext.logError(th, Text.valueOf(obj));
        }
    }

    public static void debug(Object... objArr) {
        LogContext currentLogContext = getCurrentLogContext();
        if (currentLogContext.isLogged("debug")) {
            Text valueOf = Text.valueOf(objArr[0]);
            for (int i = 1; i < objArr.length; i++) {
                valueOf = valueOf.plus(objArr[i]);
            }
            currentLogContext.logDebug(valueOf);
        }
    }

    public static void info(Object... objArr) {
        LogContext currentLogContext = getCurrentLogContext();
        if (currentLogContext.isLogged("info")) {
            Text valueOf = Text.valueOf(objArr[0]);
            for (int i = 1; i < objArr.length; i++) {
                valueOf = valueOf.plus(objArr[i]);
            }
            currentLogContext.logInfo(valueOf);
        }
    }

    public static void warning(Object... objArr) {
        LogContext currentLogContext = getCurrentLogContext();
        if (currentLogContext.isLogged("warning")) {
            Text valueOf = Text.valueOf(objArr[0]);
            for (int i = 1; i < objArr.length; i++) {
                valueOf = valueOf.plus(objArr[i]);
            }
            currentLogContext.logWarning(valueOf);
        }
    }

    public static void error(Throwable th, Object... objArr) {
        LogContext currentLogContext = getCurrentLogContext();
        if (currentLogContext.isLogged("error")) {
            Text valueOf = Text.valueOf(objArr[0]);
            for (int i = 1; i < objArr.length; i++) {
                valueOf = valueOf.plus(objArr[i]);
            }
            currentLogContext.logError(th, valueOf);
        }
    }

    public static void error(CharSequence charSequence) {
        getCurrentLogContext().logError(null, charSequence);
    }

    public static void error(Object obj) {
        LogContext currentLogContext = getCurrentLogContext();
        if (currentLogContext.isLogged("error")) {
            currentLogContext.logError(null, Text.valueOf(obj));
        }
    }

    public static void error(Object... objArr) {
        LogContext currentLogContext = getCurrentLogContext();
        if (currentLogContext.isLogged("error")) {
            Text valueOf = Text.valueOf(objArr[0]);
            for (int i = 1; i < objArr.length; i++) {
                valueOf = valueOf.plus(objArr[i]);
            }
            currentLogContext.logError(null, valueOf);
        }
    }

    @Override // javolution.context.Context
    public void enterAction() {
    }

    @Override // javolution.context.Context
    public void exitAction() {
    }
}
