package javolution.context;

import com.oplus.aiunit.vision.bq0;
import com.oplus.aiunit.vision.gsd;
import javolution.util.FastMap;
import javolution.util.FastTable;

/* loaded from: classes4.dex */
public final class ImmortalContext extends AllocatorContext {
    private static final ThreadLocal FACTORY_TO_ALLOCATOR = new a();
    private static final ThreadLocal ACTIVE_ALLOCATORS = new b();

    /* loaded from: classes4.dex */
    public static class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        public final Object initialValue() {
            return new FastMap();
        }
    }

    /* loaded from: classes4.dex */
    public static class b extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        public final Object initialValue() {
            return new FastTable();
        }
    }

    /* loaded from: classes4.dex */
    public static class c extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new ImmortalContext(null);
        }
    }

    /* loaded from: classes4.dex */
    public static final class d extends bq0 {
        public final gsd d;
        public Object e;
        public final a f = new a();
        public final b g = new b();

        /* loaded from: classes4.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                d dVar = d.this;
                dVar.e = dVar.d.b();
            }
        }

        /* loaded from: classes4.dex */
        public class b implements Runnable {
            public b() {
            }

            /* JADX WARN: Type inference failed for: r1v2, types: [T[], java.lang.Object[], java.lang.Object] */
            /* JADX WARNING: Unknown variable types count: 1 */
            @Override // java.lang.Runnable
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void run() {
                /*
                    r4 = this;
                    javolution.context.ImmortalContext$d r4 = javolution.context.ImmortalContext.d.this
                    T[] r0 = r4.b
                    int r1 = r0.length
                    int r1 = r1 * 2
                    java.lang.Object[] r1 = new java.lang.Object[r1]
                    r2 = 0
                    int r3 = r0.length
                    java.lang.System.arraycopy(r0, r2, r1, r2, r3)
                    r4.b = r1
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: javolution.context.ImmortalContext.d.b.run():void");
            }
        }

        public d(gsd gsd) {
            this.d = gsd;
        }

        @Override // com.oplus.aiunit.vision.bq0
        public final Object a() {
            this.f.run();
            return this.e;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: T[] */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.bq0
        public final void b(Object obj) {
            gsd gsd = this.d;
            if (gsd.f4725a) {
                gsd.a(obj);
            }
            if (this.c >= this.b.length) {
                this.g.run();
            }
            T[] tArr = this.b;
            int i = this.c;
            this.c = i + 1;
            tArr[i] = obj;
        }

        public final String toString() {
            return "Immortal allocator for " + this.d.getClass();
        }
    }

    static {
        gsd.f(new c(), ImmortalContext.class);
    }

    public /* synthetic */ ImmortalContext(a aVar) {
        this();
    }

    public static void enter() {
        Context.enter(ImmortalContext.class);
    }

    public static void exit() {
        Context.exit(ImmortalContext.class);
    }

    @Override // javolution.context.AllocatorContext
    public void deactivate() {
        FastTable fastTable = (FastTable) ACTIVE_ALLOCATORS.get();
        int size = fastTable.size();
        for (int i = 0; i < size; i++) {
            ((bq0) fastTable.get(i)).f2465a = null;
        }
        fastTable.clear();
    }

    @Override // javolution.context.Context
    public void enterAction() {
        getOuter().getAllocatorContext().deactivate();
    }

    @Override // javolution.context.Context
    public void exitAction() {
        deactivate();
    }

    @Override // javolution.context.AllocatorContext
    public bq0 getAllocator(gsd gsd) {
        FastMap fastMap = (FastMap) FACTORY_TO_ALLOCATOR.get();
        d dVar = (d) fastMap.get(gsd);
        if (dVar == null) {
            dVar = new d(gsd);
            fastMap.put(gsd, dVar);
        }
        if (dVar.f2465a == null) {
            dVar.f2465a = Thread.currentThread();
            ((FastTable) ACTIVE_ALLOCATORS.get()).add(dVar);
        }
        return dVar;
    }

    private ImmortalContext() {
    }
}
