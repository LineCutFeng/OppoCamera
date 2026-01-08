package javolution.context;

import com.oplus.aiunit.vision.bq0;
import com.oplus.aiunit.vision.br4;
import com.oplus.aiunit.vision.gsd;
import com.oplus.aiunit.vision.qan;

/* loaded from: classes4.dex */
public abstract class AllocatorContext extends Context {
    private static volatile AllocatorContext _Default = new HeapContext();
    public static final br4<Class<? extends AllocatorContext>> DEFAULT = new a();

    /* loaded from: classes4.dex */
    public static class a extends br4 {
        public a() {
            super(HeapContext.class);
        }
    }

    /* loaded from: classes4.dex */
    public static class b extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new c(null);
        }
    }

    /* loaded from: classes4.dex */
    public static class c extends AllocatorContext {
        private AllocatorContext _outer;
        private AllocatorContext _outerOuter;

        private c() {
        }

        @Override // javolution.context.AllocatorContext
        public void deactivate() {
            this._outerOuter.deactivate();
        }

        @Override // javolution.context.Context
        public void enterAction() {
            AllocatorContext allocatorContext = getOuter().getAllocatorContext();
            this._outer = allocatorContext;
            Context outer = allocatorContext.getOuter();
            if (outer == null) {
                this._outerOuter = this._outer;
                return;
            }
            this._outerOuter = outer.getAllocatorContext();
            this._outer.deactivate();
        }

        @Override // javolution.context.Context
        public void exitAction() {
            AllocatorContext allocatorContext = this._outer;
            AllocatorContext allocatorContext2 = this._outerOuter;
            if (allocatorContext != allocatorContext2) {
                allocatorContext2.deactivate();
            }
            this._outer = null;
            this._outerOuter = null;
        }

        @Override // javolution.context.AllocatorContext
        public bq0 getAllocator(gsd gsd) {
            return this._outerOuter.getAllocator(gsd);
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    static {
        gsd.f(new b(), c.class);
    }

    public static AllocatorContext getCurrentAllocatorContext() {
        return Context.getCurrentContext().getAllocatorContext();
    }

    public static AllocatorContext getDefault() {
        return _Default;
    }

    public static <T extends qan> T outerCopy(T t) {
        Context.enter(c.class);
        try {
            return (T) ((qan) t.copy());
        } finally {
            Context.exit(c.class);
        }
    }

    public static void outerExecute(Runnable runnable) {
        Context.enter(c.class);
        try {
            runnable.run();
        } finally {
            Context.exit(c.class);
        }
    }

    public abstract void deactivate();

    public abstract bq0 getAllocator(gsd gsd);

    public static void outerCopy(qan[] qanArr) {
        Context.enter(c.class);
        for (int i = 0; i < qanArr.length; i++) {
            try {
                qanArr[i] = (qan) qanArr[i].copy();
            } finally {
                Context.exit(c.class);
            }
        }
    }
}
