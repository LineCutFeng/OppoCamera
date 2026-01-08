package javolution.context;

import com.oplus.aiunit.vision.b6o;
import java.util.Map;
import javolution.util.FastMap;

/* loaded from: classes4.dex */
public class PersistentContext extends Context {
    private final FastMap _idToValue = new FastMap();
    private static PersistentContext _PersistentContext = new PersistentContext();
    static final b6o PERSISTENT_CONTEXT_XML = new a();

    /* loaded from: classes4.dex */
    public static class a extends b6o {
        public a() {
            super(PersistentContext.class);
        }
    }

    public static PersistentContext getCurrentPersistentContext() {
        return _PersistentContext;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Object] */
    public static void setCurrentPersistentContext(PersistentContext persistentContext) {
        _PersistentContext = persistentContext;
        FastMap fastMap = b.c;
        synchronized (fastMap) {
            FastMap.d head = fastMap.head();
            FastMap.d tail = fastMap.tail();
            while (true) {
                head = head.f16355a;
                if (head != tail) {
                    b bVar = (b) head.d;
                    if (persistentContext._idToValue.containsKey(bVar.f16347a)) {
                        bVar.b = persistentContext._idToValue.get(bVar.f16347a);
                        bVar.a();
                    }
                }
            }
        }
    }

    @Override // javolution.context.Context
    public void enterAction() {
        throw new UnsupportedOperationException("Cannot enter persistent context (already in)");
    }

    @Override // javolution.context.Context
    public void exitAction() {
        throw new UnsupportedOperationException("Cannot exit persistent context (always in)");
    }

    public Map<String, Object> getIdToValue() {
        return this._idToValue;
    }

    /* loaded from: classes4.dex */
    public static class b<T> {
        public static final FastMap c = new FastMap();

        /* renamed from: a  reason: collision with root package name */
        public final String f16347a;
        public T b;

        public b(String str, T t) {
            this.f16347a = str;
            this.b = t;
            FastMap fastMap = c;
            synchronized (fastMap) {
                if (!fastMap.containsKey(str)) {
                    fastMap.put(str, this);
                } else {
                    throw new IllegalArgumentException("Identifier " + str + " already in use");
                }
            }
            if (PersistentContext._PersistentContext._idToValue.containsKey(str)) {
                this.b = (T) PersistentContext._PersistentContext._idToValue.get(str);
                a();
                return;
            }
            PersistentContext._PersistentContext._idToValue.put(str, t);
        }

        public final String toString() {
            return String.valueOf(this.b);
        }

        public void a() {
        }
    }
}
