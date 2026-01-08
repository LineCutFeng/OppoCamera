package javolution.context;

import com.oplus.aiunit.vision.awc;
import com.oplus.aiunit.vision.br4;
import com.oplus.aiunit.vision.gsd;
import com.oplus.aiunit.vision.wmi;
import javolution.context.LocalContext;

/* loaded from: classes4.dex */
public abstract class ConcurrentContext extends Context {
    private static final LocalContext.a CONCURRENCY;
    public static final br4<Class<? extends ConcurrentContext>> DEFAULT = new b();
    public static final br4<Integer> MAXIMUM_CONCURRENCY;

    /* loaded from: classes4.dex */
    public static class a extends br4 {
        public a(Integer num) {
            super(num);
        }
    }

    /* loaded from: classes4.dex */
    public static class b extends br4 {
        public b() {
            super(d.class);
        }
    }

    /* loaded from: classes4.dex */
    public static class c extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new d();
        }
    }

    /* loaded from: classes4.dex */
    public static final class d extends ConcurrentContext {
        private static final a[] _Executors = new a[ConcurrentContext.MAXIMUM_CONCURRENCY.f2475a.intValue()];
        private int _completed;
        private int _concurrency;
        private volatile Throwable _error;
        private int _initiated;

        static {
            int i = 0;
            while (true) {
                a[] aVarArr = _Executors;
                if (i < aVarArr.length) {
                    a aVar = new a();
                    aVarArr[i] = aVar;
                    aVar.start();
                    i++;
                } else {
                    return;
                }
            }
        }

        public void completed() {
            synchronized (this) {
                this._completed++;
                notify();
            }
            AllocatorContext.getCurrentAllocatorContext().deactivate();
        }

        @Override // javolution.context.Context
        public void enterAction() {
            this._concurrency = ConcurrentContext.getConcurrency();
        }

        public void error(Throwable th) {
            synchronized (this) {
                if (this._error == null) {
                    this._error = th;
                }
            }
        }

        @Override // javolution.context.ConcurrentContext
        public void executeAction(Runnable runnable) {
            boolean z;
            if (this._error == null) {
                int i = this._concurrency;
                do {
                    i--;
                    if (i >= 0) {
                        a aVar = _Executors[i];
                        z = false;
                        if (aVar.f16348a == null) {
                            synchronized (aVar) {
                                if (aVar.f16348a != null) {
                                    continue;
                                } else {
                                    aVar.b = awc.f2121a;
                                    Thread currentThread = Thread.currentThread();
                                    aVar.f = currentThread;
                                    aVar.c = currentThread.getPriority();
                                    aVar.d = this;
                                    aVar.f16348a = runnable;
                                    aVar.notify();
                                    z = true;
                                    continue;
                                }
                            }
                        }
                    } else {
                        runnable.run();
                        return;
                    }
                } while (!z);
                this._initiated++;
            }
        }

        @Override // javolution.context.Context
        public void exitAction() {
            try {
                if (this._initiated != 0) {
                    synchronized (this) {
                        while (this._initiated != this._completed) {
                            try {
                                wait();
                            } catch (InterruptedException e) {
                                throw new ConcurrentException(e);
                            }
                        }
                    }
                }
                if (this._error == null) {
                    return;
                }
                if (this._error instanceof RuntimeException) {
                    throw ((RuntimeException) this._error);
                } else if (this._error instanceof Error) {
                    throw ((Error) this._error);
                } else {
                    throw new ConcurrentException(this._error);
                }
            } finally {
                this._error = null;
                this._initiated = 0;
                this._completed = 0;
            }
        }

        public void started() {
            Context.setConcurrentContext(this);
        }
    }

    static {
        Integer num = new Integer(availableProcessors() - 1);
        MAXIMUM_CONCURRENCY = new a(num);
        CONCURRENCY = new LocalContext.a(num);
        gsd.f(new c(), d.class);
    }

    private static int availableProcessors() {
        wmi.c.d h = wmi.f11764a.h("java.lang.Runtime.availableProcessors()");
        if (h != null) {
            return ((Integer) h.b(Runtime.getRuntime())).intValue();
        }
        return 1;
    }

    public static void enter() {
        Context.enter(DEFAULT.f2475a);
    }

    public static void execute(Runnable runnable) {
        ((ConcurrentContext) Context.getCurrentContext()).executeAction(runnable);
    }

    public static void exit() {
        Context.exit(ConcurrentContext.class);
    }

    public static int getConcurrency() {
        return ((Integer) CONCURRENCY.a()).intValue();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object, java.lang.Integer] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void setConcurrency(int r3) {
        /*
            byte[] r0 = com.oplus.aiunit.vision.sgc.f9919a
            if (r3 > 0) goto L_0x0005
            r3 = 0
        L_0x0005:
            com.oplus.aiunit.vision.br4<java.lang.Integer> r0 = javolution.context.ConcurrentContext.MAXIMUM_CONCURRENCY
            T r0 = r0.f2475a
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            if (r0 >= r3) goto L_0x0012
            r3 = r0
        L_0x0012:
            javolution.context.LocalContext$a r0 = javolution.context.ConcurrentContext.CONCURRENCY
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r3)
            r0.getClass()
            javolution.context.Context r3 = javolution.context.Context.getCurrentContext()
        L_0x0020:
            if (r3 == 0) goto L_0x002e
            boolean r2 = r3 instanceof javolution.context.LocalContext
            if (r2 == 0) goto L_0x0029
            javolution.context.LocalContext r3 = (javolution.context.LocalContext) r3
            goto L_0x002f
        L_0x0029:
            javolution.context.Context r3 = r3.getOuter()
            goto L_0x0020
        L_0x002e:
            r3 = 0
        L_0x002f:
            if (r3 == 0) goto L_0x003a
            javolution.util.FastMap r3 = r3._references
            r3.put(r0, r1)
            r3 = 1
            r0.b = r3
            goto L_0x003c
        L_0x003a:
            r0.f16346a = r1
        L_0x003c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: javolution.context.ConcurrentContext.setConcurrency(int):void");
    }

    public abstract void executeAction(Runnable runnable);

    public static void exit(boolean z) {
        if (z) {
            exit();
        }
    }

    public static void execute(Runnable... runnableArr) {
        enter();
        ConcurrentContext concurrentContext = (ConcurrentContext) Context.getCurrentContext();
        for (Runnable runnable : runnableArr) {
            try {
                concurrentContext.executeAction(runnable);
            } finally {
                exit();
            }
        }
    }

    public static void enter(boolean z) {
        if (z) {
            enter();
        }
    }
}
