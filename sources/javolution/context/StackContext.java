package javolution.context;

import com.oplus.aiunit.vision.bq0;
import com.oplus.aiunit.vision.br4;
import com.oplus.aiunit.vision.gsd;
import javolution.util.FastMap;
import javolution.util.FastTable;

/* loaded from: classes4.dex */
public abstract class StackContext extends AllocatorContext {
    public static final br4<Class<? extends StackContext>> DEFAULT = new a();

    /* loaded from: classes4.dex */
    public static class a extends br4 {
        public a() {
            super(c.class);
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
    public static final class d extends bq0 {
        public final gsd d;
        public boolean e;
        public int f;

        public d(gsd gsd) {
            this.d = gsd;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: T[] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [T[], java.lang.Object[], java.lang.Object] */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // com.oplus.aiunit.vision.bq0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object a() {
            /*
                r4 = this;
                int r0 = r4.f
                T[] r1 = r4.b
                int r2 = r1.length
                if (r0 < r2) goto L_0x0013
                int r0 = r1.length
                int r0 = r0 * 2
                java.lang.Object[] r0 = new java.lang.Object[r0]
                r2 = 0
                int r3 = r1.length
                java.lang.System.arraycopy(r1, r2, r0, r2, r3)
                r4.b = r0
            L_0x0013:
                com.oplus.aiunit.vision.gsd r0 = r4.d
                java.lang.Object r0 = r0.b()
                T[] r1 = r4.b
                int r2 = r4.f
                int r3 = r2 + 1
                r4.f = r3
                r1[r2] = r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: javolution.context.StackContext.d.a():java.lang.Object");
        }

        @Override // com.oplus.aiunit.vision.bq0
        public final void b(Object obj) {
            gsd gsd = this.d;
            if (gsd.f4725a) {
                gsd.a(obj);
            }
            for (int i = this.c; i < this.f; i++) {
                Object[] objArr = this.b;
                if (objArr[i] == obj) {
                    int i2 = this.c;
                    objArr[i] = objArr[i2];
                    this.c = i2 + 1;
                    objArr[i2] = obj;
                    return;
                }
            }
            throw new UnsupportedOperationException("Cannot recycle to the stack an object which has not been allocated from the stack");
        }

        public final void c() {
            int i;
            this.e = false;
            while (true) {
                gsd gsd = this.d;
                if (!gsd.f4725a || (i = this.c) == this.f) {
                    break;
                }
                Object[] objArr = this.b;
                this.c = i + 1;
                gsd.a(objArr[i]);
            }
            this.c = this.f;
        }

        public final String toString() {
            return "Stack allocator for " + this.d.getClass();
        }
    }

    static {
        gsd.f(new b(), c.class);
    }

    public static void enter() {
        Context.enter(DEFAULT.f2475a);
    }

    public static void exit() {
        Context.exit(StackContext.class);
    }

    public static void exit(boolean z) {
        if (z) {
            exit();
        }
    }

    public static void enter(boolean z) {
        if (z) {
            enter();
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends StackContext {
        private final ThreadLocal _activeAllocators;
        private final ThreadLocal _factoryToAllocator;
        private final FastTable _nonOwnerUsedAllocators;
        private final FastTable _ownerUsedAllocators;

        /* loaded from: classes4.dex */
        public class a extends ThreadLocal {
            @Override // java.lang.ThreadLocal
            public final Object initialValue() {
                return new FastMap();
            }
        }

        /* loaded from: classes4.dex */
        public class b extends ThreadLocal {
            @Override // java.lang.ThreadLocal
            public final Object initialValue() {
                return new FastTable();
            }
        }

        private c() {
            this._factoryToAllocator = new a();
            this._activeAllocators = new b();
            this._ownerUsedAllocators = new FastTable();
            this._nonOwnerUsedAllocators = new FastTable();
        }

        @Override // javolution.context.AllocatorContext
        public void deactivate() {
            FastTable fastTable = (FastTable) this._activeAllocators.get();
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
            for (int i = 0; i < this._ownerUsedAllocators.size(); i++) {
                ((d) this._ownerUsedAllocators.get(i)).c();
            }
            this._ownerUsedAllocators.clear();
            for (int i2 = 0; i2 < this._nonOwnerUsedAllocators.size(); i2++) {
                ((d) this._nonOwnerUsedAllocators.get(i2)).c();
            }
            this._nonOwnerUsedAllocators.clear();
        }

        @Override // javolution.context.AllocatorContext
        public bq0 getAllocator(gsd gsd) {
            FastMap fastMap = (FastMap) this._factoryToAllocator.get();
            d dVar = (d) fastMap.get(gsd);
            if (dVar == null) {
                dVar = new d(gsd);
                fastMap.put(gsd, dVar);
            }
            if (dVar.f2465a == null) {
                dVar.f2465a = Thread.currentThread();
                ((FastTable) this._activeAllocators.get()).add(dVar);
            }
            if (!dVar.e) {
                dVar.e = true;
                if (Thread.currentThread() == getOwner()) {
                    this._ownerUsedAllocators.add(dVar);
                } else {
                    synchronized (this._nonOwnerUsedAllocators) {
                        this._nonOwnerUsedAllocators.add(dVar);
                    }
                }
            }
            return dVar;
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }
}
