package javolution.context;

import com.oplus.aiunit.vision.bq0;
import com.oplus.aiunit.vision.gsd;
import javolution.util.FastMap;
import javolution.util.FastTable;

/* loaded from: classes4.dex */
public class PoolContext extends AllocatorContext {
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
    public static final class c extends bq0 {
        public static final FastMap f = new FastMap();
        public final gsd d;
        public final FastTable e;

        public c(gsd gsd) {
            this.d = gsd;
            FastMap fastMap = f;
            synchronized (fastMap) {
                FastTable fastTable = (FastTable) fastMap.get(gsd);
                if (fastTable == null) {
                    fastTable = new FastTable();
                    fastMap.put(gsd, fastTable);
                }
                this.e = fastTable;
            }
        }

        @Override // com.oplus.aiunit.vision.bq0
        public final Object a() {
            Object removeLast;
            if (this.e.isEmpty()) {
                return this.d.b();
            }
            synchronized (this.e) {
                removeLast = this.e.removeLast();
            }
            return removeLast;
        }

        @Override // com.oplus.aiunit.vision.bq0
        public final void b(Object obj) {
            gsd gsd = this.d;
            if (gsd.f4725a) {
                gsd.a(obj);
            }
            synchronized (this.e) {
                this.e.addLast(obj);
            }
        }

        public final String toString() {
            return "Pool allocator for " + this.d.getClass();
        }
    }

    public static void enter() {
        Context.enter(PoolContext.class);
    }

    public static void exit() {
        Context.exit(PoolContext.class);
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
        c cVar = (c) fastMap.get(gsd);
        if (cVar == null) {
            cVar = new c(gsd);
            fastMap.put(gsd, cVar);
        }
        if (cVar.f2465a == null) {
            cVar.f2465a = Thread.currentThread();
            ((FastTable) ACTIVE_ALLOCATORS.get()).add(cVar);
        }
        return cVar;
    }
}
