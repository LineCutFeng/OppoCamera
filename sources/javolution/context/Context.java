package javolution.context;

import com.oplus.aiunit.vision.gsd;
import com.oplus.aiunit.vision.wmi;
import javolution.xml.XMLSerializable;

/* loaded from: classes4.dex */
public abstract class Context implements XMLSerializable {
    private AllocatorContext _allocator;
    private gsd _factory;
    private Context _outer;
    private Thread _owner;
    public static final Context ROOT = new b(null);
    private static final ThreadLocal CURRENT = new a();

    /* loaded from: classes4.dex */
    public static class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        public final Object initialValue() {
            return Context.ROOT;
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends Context {
        private b() {
        }

        @Override // javolution.context.Context
        public void enterAction() {
            throw new UnsupportedOperationException("Cannot enter the root context");
        }

        @Override // javolution.context.Context
        public void exitAction() {
            throw new UnsupportedOperationException("Cannot enter the root context");
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    public static final void enter(Context context) {
        if (context._owner == null) {
            Context currentContext = getCurrentContext();
            context._outer = currentContext;
            context._owner = Thread.currentThread();
            context._allocator = context instanceof AllocatorContext ? (AllocatorContext) context : currentContext._allocator;
            CURRENT.set(context);
            context.enterAction();
            return;
        }
        throw new IllegalStateException("Context is currently in use");
    }

    public static final void exit(Context context) {
        if (getCurrentContext() == context) {
            exit((Class<? extends Context>) context.getClass());
            return;
        }
        throw new IllegalArgumentException("The specified context is not the current context");
    }

    public static Context getCurrentContext() {
        return (Context) CURRENT.get();
    }

    public static void setConcurrentContext(ConcurrentContext concurrentContext) {
        CURRENT.set(concurrentContext);
    }

    public abstract void enterAction();

    public abstract void exitAction();

    public final AllocatorContext getAllocatorContext() {
        AllocatorContext allocatorContext = this._allocator;
        if (allocatorContext == null) {
            return AllocatorContext.getDefault();
        }
        return allocatorContext;
    }

    public final Context getOuter() {
        return this._outer;
    }

    public final Thread getOwner() {
        return this._owner;
    }

    @Override // java.lang.Object
    public String toString() {
        return "Instance of ".concat(getClass().getName());
    }

    public static void exit(Class<? extends Context> cls) {
        Context currentContext = getCurrentContext();
        Context context = currentContext._outer;
        if (context == null) {
            throw new IllegalStateException("Cannot exit root context");
        } else if (currentContext._owner != Thread.currentThread()) {
            throw new IllegalStateException("The current thread is not the context owner");
        } else if (cls.isInstance(currentContext)) {
            try {
                currentContext.exitAction();
                CURRENT.set(context);
                currentContext._outer = null;
                currentContext._owner = null;
                currentContext._allocator = null;
                gsd gsd = currentContext._factory;
                if (gsd != null) {
                    gsd.e(currentContext);
                    currentContext._factory = null;
                }
            } catch (Throwable th) {
                CURRENT.set(context);
                currentContext._outer = null;
                currentContext._owner = null;
                currentContext._allocator = null;
                if (currentContext._factory != null) {
                    currentContext._factory.e(currentContext);
                    currentContext._factory = null;
                }
                throw th;
            }
        } else {
            throw new ClassCastException("Current context is an instance of ".concat(currentContext.getClass().getName()));
        }
    }

    public static final void enter(Class<? extends Context> cls) {
        gsd.a aVar = gsd.d;
        gsd gsd = (gsd) wmi.f11764a.f(cls, gsd.class, false);
        if (gsd == null) {
            gsd = new gsd.c(cls);
        }
        Context context = (Context) gsd.d();
        context._factory = gsd;
        enter(context);
    }
}
