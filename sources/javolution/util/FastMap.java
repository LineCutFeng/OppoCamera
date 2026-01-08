package javolution.util;

import com.oplus.aiunit.vision.b5j;
import com.oplus.aiunit.vision.g61;
import com.oplus.aiunit.vision.gsd;
import com.oplus.aiunit.vision.mgi;
import com.oplus.aiunit.vision.sgc;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import javolution.context.LogContext;
import javolution.context.PersistentContext;
import javolution.text.Text;
import javolution.util.FastCollection;
import javolution.xml.XMLSerializable;

/* loaded from: classes4.dex */
public class FastMap<K, V> implements Map<K, V>, b5j, XMLSerializable, mgi {
    private static final int B0 = 4;
    private static final int B1 = 10;
    private static final int B2 = 6;
    private static final int C0 = 16;
    private static final int C1 = 1024;
    private static final int C2 = 64;
    private static final gsd FACTORY = new c();
    private static final d[] NULL_ENTRIES = new d[1024];
    static volatile int ONE_VOLATILE = 1;
    private static final long serialVersionUID = 1;
    private transient d<K, V>[] _entries;
    private transient int _entryCount;
    private transient FastMap<K, V>.f _entrySet;
    private transient d<K, V> _head;
    private transient boolean _isDirectKeyComparator;
    private transient boolean _isShared;
    private transient FastComparator _keyComparator;
    private transient FastMap<K, V>.h _keySet;
    private transient int _keyShift;
    private transient int _nullCount;
    private transient FastMap[] _subMaps;
    private transient d<K, V> _tail;
    private transient Map<K, V> _unmodifiable;
    private transient boolean _useSubMaps;
    private transient FastComparator _valueComparator;
    private transient FastMap<K, V>.k _values;

    /* loaded from: classes4.dex */
    public class a extends PersistentContext.b {
        public a(String str, Object obj) {
            super(str, obj);
        }

        @Override // javolution.context.PersistentContext.b
        public final void a() {
            FastMap fastMap = FastMap.this;
            fastMap.clear();
            fastMap.putAll((FastMap) this.b);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f16354a;

        public b(boolean z) {
            this.f16354a = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object obj;
            int i = FastMap.this._nullCount;
            boolean z = false;
            FastMap.this._nullCount = 0;
            if (i <= FastMap.this._entryCount) {
                int length = FastMap.this._entries.length << 1;
                if (length <= 1024) {
                    d[] dVarArr = new d[length];
                    FastMap fastMap = FastMap.this;
                    fastMap.copyEntries(fastMap._entries, dVarArr, FastMap.this._entries.length);
                    FastMap.this._entries = dVarArr;
                    return;
                }
                if (FastMap.this._subMaps == null) {
                    FastMap fastMap2 = FastMap.this;
                    fastMap2._subMaps = fastMap2.newSubMaps(length >> 5);
                }
                int i2 = 0;
                while (i2 < FastMap.this._entries.length) {
                    int i3 = i2 + 1;
                    d dVar = FastMap.this._entries[i2];
                    if (!(dVar == null || dVar == d.f)) {
                        FastMap fastMap3 = FastMap.this._subMaps[(dVar.e >> FastMap.this._keyShift) & 63];
                        fastMap3.mapEntry(dVar);
                        if (((fastMap3._nullCount + fastMap3._entryCount) << 1) >= fastMap3._entries.length) {
                            LogContext.warning((CharSequence) "Unevenly distributed hash code - Degraded Performance");
                            d[] dVarArr2 = new d[length];
                            FastMap fastMap4 = FastMap.this;
                            fastMap4.copyEntries(fastMap4._entries, dVarArr2, FastMap.this._entries.length);
                            FastMap.this._entries = dVarArr2;
                            FastMap.this._subMaps = null;
                            return;
                        }
                    }
                    i2 = i3;
                }
                if (this.f16354a) {
                    FastMap.reset(FastMap.this._entries);
                    FastMap.this._nullCount = 0;
                    FastMap.this._entryCount = 0;
                }
                FastMap fastMap5 = FastMap.this;
                if (FastMap.ONE_VOLATILE == 1) {
                    z = true;
                }
                fastMap5._useSubMaps = z;
            } else if (this.f16354a) {
                d[] dVarArr3 = new d[FastMap.this._entries.length];
                FastMap fastMap6 = FastMap.this;
                fastMap6.copyEntries(fastMap6._entries, dVarArr3, FastMap.this._entries.length);
                FastMap.this._entries = dVarArr3;
            } else {
                g61.x xVar = g61.p;
                int length2 = FastMap.this._entries.length;
                if (length2 <= 4) {
                    obj = xVar.f4435a.d();
                } else if (length2 <= 8) {
                    obj = xVar.b.d();
                } else if (length2 <= 16) {
                    obj = xVar.c.d();
                } else if (length2 <= 32) {
                    obj = xVar.d.d();
                } else if (length2 <= 64) {
                    obj = xVar.e.d();
                } else if (length2 <= 128) {
                    obj = xVar.f.d();
                } else if (length2 <= 256) {
                    obj = xVar.g.d();
                } else if (length2 <= 512) {
                    obj = xVar.h.d();
                } else if (length2 <= 1024) {
                    obj = xVar.i.d();
                } else if (length2 <= 2048) {
                    obj = xVar.j.d();
                } else if (length2 <= 4096) {
                    obj = xVar.k.d();
                } else if (length2 <= 8192) {
                    obj = xVar.l.d();
                } else if (length2 <= 16384) {
                    obj = xVar.m.d();
                } else if (length2 <= 32768) {
                    obj = xVar.n.d();
                } else if (length2 <= 65536) {
                    obj = xVar.o.d();
                } else {
                    xVar.getClass();
                    obj = new Object[length2];
                }
                Object[] objArr = (Object[]) obj;
                System.arraycopy(FastMap.this._entries, 0, objArr, 0, FastMap.this._entries.length);
                FastMap.reset(FastMap.this._entries);
                FastMap fastMap7 = FastMap.this;
                fastMap7.copyEntries(objArr, fastMap7._entries, FastMap.this._entries.length);
                FastMap.reset(objArr);
                xVar.getClass();
                xVar.b(objArr.length, objArr);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static class c extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new FastMap();
        }
    }

    /* loaded from: classes4.dex */
    public static class d<K, V> implements Map.Entry<K, V>, FastCollection.b, mgi {
        public static final d f = new d();

        /* renamed from: a  reason: collision with root package name */
        public d<K, V> f16355a;
        public d<K, V> b;
        public K c;
        public V d;
        public int e;

        @Override // java.util.Map.Entry, java.lang.Object
        public final boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            FastComparator<Object> fastComparator = FastComparator.DEFAULT;
            if (!fastComparator.areEqual(this.c, entry.getKey()) || !fastComparator.areEqual(this.d, entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.c;
        }

        @Override // javolution.util.FastCollection.b
        public final FastCollection.b getNext() {
            return this.f16355a;
        }

        @Override // javolution.util.FastCollection.b
        public final FastCollection.b getPrevious() {
            return this.b;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.d;
        }

        @Override // java.util.Map.Entry, java.lang.Object
        public final int hashCode() {
            int i;
            K k = this.c;
            int i2 = 0;
            if (k != null) {
                i = k.hashCode();
            } else {
                i = 0;
            }
            V v = this.d;
            if (v != null) {
                i2 = v.hashCode();
            }
            return i ^ i2;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v) {
            V v2 = this.d;
            this.d = v;
            return v2;
        }

        @Override // com.oplus.aiunit.vision.mgi
        public final Text toText() {
            return Text.valueOf(this.c).plus("=").plus(this.d);
        }
    }

    /* loaded from: classes4.dex */
    public static final class e implements Iterator {
        public static final a e = new a();

        /* renamed from: a  reason: collision with root package name */
        public FastMap f16356a;
        public d b;
        public d c;
        public d d;

        /* loaded from: classes4.dex */
        public static class a extends gsd {
            @Override // com.oplus.aiunit.vision.gsd
            public final void a(Object obj) {
                e eVar = (e) obj;
                eVar.f16356a = null;
                eVar.b = null;
                eVar.c = null;
                eVar.d = null;
            }

            @Override // com.oplus.aiunit.vision.gsd
            public final Object b() {
                return new e();
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.c != this.d) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            d dVar = this.c;
            if (dVar != this.d) {
                this.b = dVar;
                this.c = dVar.f16355a;
                return dVar;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            d dVar = this.b;
            if (dVar != null) {
                this.c = dVar.f16355a;
                this.f16356a.remove(dVar.c);
                this.b = null;
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* loaded from: classes4.dex */
    public static final class g implements Iterator {
        public static final a e = new a();

        /* renamed from: a  reason: collision with root package name */
        public FastMap f16357a;
        public d b;
        public d c;
        public d d;

        /* loaded from: classes4.dex */
        public static class a extends gsd {
            @Override // com.oplus.aiunit.vision.gsd
            public final void a(Object obj) {
                g gVar = (g) obj;
                gVar.f16357a = null;
                gVar.b = null;
                gVar.c = null;
                gVar.d = null;
            }

            @Override // com.oplus.aiunit.vision.gsd
            public final Object b() {
                return new g();
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.c != this.d) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            d dVar = this.c;
            if (dVar != this.d) {
                this.b = dVar;
                this.c = dVar.f16355a;
                return dVar.c;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            d dVar = this.b;
            if (dVar != null) {
                this.c = dVar.f16355a;
                this.f16357a.remove(dVar.c);
                this.b = null;
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* loaded from: classes4.dex */
    public final class h extends FastCollection implements Set {
        private h() {
        }

        @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
        public void clear() {
            FastMap.this.clear();
        }

        @Override // javolution.util.FastCollection, java.util.Collection
        public boolean contains(Object obj) {
            return FastMap.this.containsKey(obj);
        }

        @Override // javolution.util.FastCollection
        public void delete(FastCollection.b bVar) {
            FastMap.this.remove(((d) bVar).c);
        }

        @Override // javolution.util.FastCollection
        public FastComparator getValueComparator() {
            return FastMap.this._keyComparator;
        }

        @Override // javolution.util.FastCollection
        public FastCollection.b head() {
            return FastMap.this._head;
        }

        @Override // javolution.util.FastCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            FastMap fastMap = FastMap.this;
            g gVar = (g) g.e.d();
            gVar.f16357a = fastMap;
            gVar.c = fastMap._head.f16355a;
            gVar.d = fastMap._tail;
            return gVar;
        }

        @Override // javolution.util.FastCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (FastMap.this.remove(obj) != null) {
                return true;
            }
            return false;
        }

        @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
        public int size() {
            return FastMap.this.size();
        }

        @Override // javolution.util.FastCollection
        public FastCollection.b tail() {
            return FastMap.this._tail;
        }

        @Override // javolution.util.FastCollection
        public Object valueOf(FastCollection.b bVar) {
            return ((d) bVar).c;
        }

        public /* synthetic */ h(FastMap fastMap, a aVar) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public final class i implements Map, Serializable {
        private i() {
        }

        @Override // java.util.Map
        public void clear() {
            throw new UnsupportedOperationException("Unmodifiable map");
        }

        @Override // java.util.Map
        public boolean containsKey(Object obj) {
            return FastMap.this.containsKey(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return FastMap.this.containsValue(obj);
        }

        @Override // java.util.Map
        public Set entrySet() {
            throw new UnsupportedOperationException("Direct view over unmodifiable map entries is not supported  (to prevent access to Entry.setValue(Object) method). To iterate over unmodifiable map entries, applications may use the keySet() and values() fast collection views in conjonction.");
        }

        @Override // java.util.Map, java.lang.Object
        public boolean equals(Object obj) {
            return FastMap.this.equals(obj);
        }

        @Override // java.util.Map
        public Object get(Object obj) {
            return FastMap.this.get(obj);
        }

        @Override // java.util.Map, java.lang.Object
        public int hashCode() {
            return FastMap.this.hashCode();
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return FastMap.this.isEmpty();
        }

        @Override // java.util.Map
        public Set keySet() {
            return (Set) ((h) FastMap.this.keySet()).unmodifiable();
        }

        @Override // java.util.Map
        public Object put(Object obj, Object obj2) {
            throw new UnsupportedOperationException("Unmodifiable map");
        }

        @Override // java.util.Map
        public void putAll(Map map) {
            throw new UnsupportedOperationException("Unmodifiable map");
        }

        @Override // java.util.Map
        public Object remove(Object obj) {
            throw new UnsupportedOperationException("Unmodifiable map");
        }

        @Override // java.util.Map
        public int size() {
            return FastMap.this.size();
        }

        public Text toText() {
            return FastMap.this.toText();
        }

        @Override // java.util.Map
        public Collection values() {
            return ((k) FastMap.this.values()).unmodifiable();
        }

        public /* synthetic */ i(FastMap fastMap, a aVar) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class j implements Iterator {
        public static final a e = new a();

        /* renamed from: a  reason: collision with root package name */
        public FastMap f16358a;
        public d b;
        public d c;
        public d d;

        /* loaded from: classes4.dex */
        public static class a extends gsd {
            @Override // com.oplus.aiunit.vision.gsd
            public final void a(Object obj) {
                j jVar = (j) obj;
                jVar.f16358a = null;
                jVar.b = null;
                jVar.c = null;
                jVar.d = null;
            }

            @Override // com.oplus.aiunit.vision.gsd
            public final Object b() {
                return new j();
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.c != this.d) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            d dVar = this.c;
            if (dVar != this.d) {
                this.b = dVar;
                this.c = dVar.f16355a;
                return dVar.d;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            d dVar = this.b;
            if (dVar != null) {
                this.c = dVar.f16355a;
                this.f16358a.remove(dVar.c);
                this.b = null;
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* loaded from: classes4.dex */
    public final class k extends FastCollection {
        private k() {
        }

        @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
        public void clear() {
            FastMap.this.clear();
        }

        @Override // javolution.util.FastCollection
        public void delete(FastCollection.b bVar) {
            FastMap.this.remove(((d) bVar).c);
        }

        @Override // javolution.util.FastCollection
        public FastComparator getValueComparator() {
            return FastMap.this._valueComparator;
        }

        @Override // javolution.util.FastCollection
        public FastCollection.b head() {
            return FastMap.this._head;
        }

        @Override // javolution.util.FastCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            FastMap fastMap = FastMap.this;
            j jVar = (j) j.e.d();
            jVar.f16358a = fastMap;
            jVar.c = fastMap._head.f16355a;
            jVar.d = fastMap._tail;
            return jVar;
        }

        @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
        public int size() {
            return FastMap.this.size();
        }

        @Override // javolution.util.FastCollection
        public FastCollection.b tail() {
            return FastMap.this._tail;
        }

        @Override // javolution.util.FastCollection
        public Object valueOf(FastCollection.b bVar) {
            return ((d) bVar).d;
        }

        public /* synthetic */ k(FastMap fastMap, a aVar) {
            this();
        }
    }

    public FastMap() {
        this(4);
    }

    private synchronized void clearShared() {
        d<K, V> dVar = this._head;
        d<K, V> dVar2 = this._tail;
        dVar.f16355a = dVar2;
        dVar2.b = dVar;
        this._entries = new d[16];
        if (this._useSubMaps) {
            this._useSubMaps = false;
            this._subMaps = newSubMaps(16);
        }
        this._entryCount = 0;
        this._nullCount = 0;
    }

    private void clearTables() {
        if (this._useSubMaps) {
            for (int i2 = 0; i2 < 64; i2++) {
                this._subMaps[i2].clearTables();
            }
            this._useSubMaps = false;
        }
        reset(this._entries);
        this._nullCount = 0;
        this._entryCount = 0;
    }

    /* access modifiers changed from: private */
    public void copyEntries(Object[] objArr, d[] dVarArr, int i2) {
        int i3;
        int length = dVarArr.length - 1;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = i4 + 1;
            d dVar = (d) objArr[i4];
            if (!(dVar == null || dVar == d.f)) {
                int i6 = dVar.e >> this._keyShift;
                while (true) {
                    i3 = i6 & length;
                    if (dVarArr[i3] == null) {
                        break;
                    }
                    i6++;
                }
                dVarArr[i3] = dVar;
            }
            i4 = i5;
        }
    }

    private void createNewEntries() {
        d<K, V> dVar = this._tail;
        int i2 = 0;
        while (i2 < 8) {
            d<K, V> newEntry = newEntry();
            newEntry.b = dVar;
            dVar.f16355a = newEntry;
            i2++;
            dVar = newEntry;
        }
    }

    private int getCapacity() {
        d<K, V> dVar = this._head;
        int i2 = 0;
        while (true) {
            dVar = dVar.f16355a;
            if (dVar == null) {
                return i2 - 1;
            }
            i2++;
        }
    }

    private int getMaximumDistance() {
        int i2 = 0;
        if (this._useSubMaps) {
            int i3 = 0;
            while (i2 < 64) {
                int maximumDistance = this._subMaps[i2].getMaximumDistance();
                byte[] bArr = sgc.f9919a;
                if (i3 < maximumDistance) {
                    i3 = maximumDistance;
                }
                i2++;
            }
            return i3;
        }
        int i4 = 0;
        while (true) {
            d<K, V>[] dVarArr = this._entries;
            if (i2 >= dVarArr.length) {
                return i4;
            }
            d<K, V> dVar = dVarArr[i2];
            if (!(dVar == null || dVar == d.f)) {
                int length = i2 - ((dVar.e >> this._keyShift) & (dVarArr.length - 1));
                if (length < 0) {
                    length += dVarArr.length;
                }
                if (length > i4) {
                    i4 = length;
                }
            }
            i2++;
        }
    }

    private final FastMap getSubMap(int i2) {
        if (this._useSubMaps) {
            return this._subMaps[i2 & 63].getSubMap(i2 >> 6);
        }
        return this;
    }

    private int getSubMapDepth() {
        if (!this._useSubMaps) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 64; i3++) {
            int subMapDepth = this._subMaps[i3].getSubMapDepth();
            byte[] bArr = sgc.f9919a;
            if (i2 < subMapDepth) {
                i2 = subMapDepth;
            }
        }
        return i2 + 1;
    }

    private long getSumDistance() {
        int i2 = 0;
        long j2 = 0;
        if (this._useSubMaps) {
            while (i2 < 64) {
                j2 += this._subMaps[i2].getSumDistance();
                i2++;
            }
            return j2;
        }
        while (true) {
            d<K, V>[] dVarArr = this._entries;
            if (i2 >= dVarArr.length) {
                return j2;
            }
            d<K, V> dVar = dVarArr[i2];
            if (!(dVar == null || dVar == d.f)) {
                int length = i2 - ((dVar.e >> this._keyShift) & (dVarArr.length - 1));
                if (length < 0) {
                    length += dVarArr.length;
                }
                j2 += (long) length;
            }
            i2++;
        }
    }

    private int getTableLength() {
        if (!this._useSubMaps) {
            return this._entries.length;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 64; i3++) {
            i2 += this._subMaps[i3].getTableLength();
        }
        return i2;
    }

    /* access modifiers changed from: private */
    public void mapEntry(d dVar) {
        int length = this._entries.length - 1;
        int i2 = dVar.e >> this._keyShift;
        while (true) {
            d<K, V>[] dVarArr = this._entries;
            int i3 = i2 & length;
            if (dVarArr[i3] == null) {
                dVarArr[i3] = dVar;
                this._entryCount++;
                return;
            }
            i2++;
        }
    }

    public static <K, V> FastMap<K, V> newInstance() {
        return (FastMap) FACTORY.d();
    }

    /* access modifiers changed from: private */
    public FastMap[] newSubMaps(int i2) {
        FastMap[] fastMapArr = new FastMap[64];
        for (int i3 = 0; i3 < 64; i3++) {
            FastMap fastMap = new FastMap(new d[i2]);
            fastMap._keyShift = this._keyShift + 6;
            fastMapArr[i3] = fastMap;
        }
        return fastMapArr;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: javolution.util.FastMap<K, V> */
    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) {
        setKeyComparator((FastComparator) objectInputStream.readObject());
        setValueComparator((FastComparator) objectInputStream.readObject());
        this._isShared = objectInputStream.readBoolean();
        int readInt = objectInputStream.readInt();
        setup(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    public static void recycle(FastMap fastMap) {
        FACTORY.e(fastMap);
    }

    private void resizeTable(boolean z) {
        new b(z).run();
    }

    private void setup(int i2) {
        int i3 = 16;
        while (i3 < i2) {
            i3 <<= 1;
        }
        this._entries = new d[i3 << 1];
        this._head = newEntry();
        d<K, V> newEntry = newEntry();
        this._tail = newEntry;
        d<K, V> dVar = this._head;
        dVar.f16355a = newEntry;
        newEntry.b = dVar;
        int i4 = 0;
        while (true) {
            int i5 = i4 + 1;
            if (i4 < i2) {
                d<K, V> newEntry2 = newEntry();
                newEntry2.b = newEntry;
                newEntry.f16355a = newEntry2;
                newEntry = newEntry2;
                i4 = i5;
            } else {
                return;
            }
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeObject(getKeyComparator());
        objectOutputStream.writeObject(getValueComparator());
        objectOutputStream.writeBoolean(this._isShared);
        objectOutputStream.writeInt(size());
        d<K, V> dVar = this._head;
        d<K, V> dVar2 = this._tail;
        while (true) {
            dVar = dVar.f16355a;
            if (dVar != dVar2) {
                objectOutputStream.writeObject(dVar.c);
                objectOutputStream.writeObject(dVar.d);
            } else {
                return;
            }
        }
    }

    @Override // java.util.Map
    public final void clear() {
        if (this._isShared) {
            clearShared();
            return;
        }
        d<K, V> dVar = this._head;
        d<K, V> dVar2 = this._tail;
        while (true) {
            dVar = dVar.f16355a;
            if (dVar != dVar2) {
                dVar.c = null;
                dVar.d = null;
            } else {
                this._tail = this._head.f16355a;
                clearTables();
                return;
            }
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (getEntry(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this._entrySet == null) {
            this._entrySet = new f(this, null);
        }
        return this._entrySet;
    }

    @Override // java.util.Map, java.lang.Object
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public final V get(Object obj) {
        d<K, V> entry = getEntry(obj);
        if (entry != null) {
            return entry.d;
        }
        return null;
    }

    public final d<K, V> getEntry(Object obj) {
        return getEntry(obj, this._isDirectKeyComparator ? obj.hashCode() : this._keyComparator.hashCodeOf(obj));
    }

    public FastComparator<? super K> getKeyComparator() {
        return this._keyComparator;
    }

    public FastComparator<? super V> getValueComparator() {
        return this._valueComparator;
    }

    @Override // java.util.Map, java.lang.Object
    public int hashCode() {
        d<K, V> dVar = this._head;
        d<K, V> dVar2 = this._tail;
        int i2 = 0;
        while (true) {
            dVar = dVar.f16355a;
            if (dVar == dVar2) {
                return i2;
            }
            i2 += dVar.hashCode();
        }
    }

    public final d<K, V> head() {
        return this._head;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (this._head.f16355a == this._tail) {
            return true;
        }
        return false;
    }

    public boolean isShared() {
        return this._isShared;
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        if (this._keySet == null) {
            this._keySet = new h(this, null);
        }
        return this._keySet;
    }

    public d<K, V> newEntry() {
        return new d<>();
    }

    public void printStatistics(PrintStream printStream) {
        int i2;
        long sumDistance = getSumDistance();
        int size = size();
        if (size != 0) {
            i2 = (int) ((sumDistance * 100) / ((long) size));
        } else {
            i2 = 0;
        }
        synchronized (printStream) {
            printStream.print("SIZE: " + size);
            printStream.print(", ENTRIES: " + getCapacity());
            printStream.print(", SLOTS: " + getTableLength());
            printStream.print(", USE SUB-MAPS: " + this._useSubMaps);
            printStream.print(", SUB-MAPS DEPTH: " + getSubMapDepth());
            printStream.print(", NULL COUNT: " + this._nullCount);
            printStream.print(", IS SHARED: " + this._isShared);
            printStream.print(", AVG DISTANCE: " + i2 + "%");
            StringBuilder sb = new StringBuilder(", MAX DISTANCE: ");
            sb.append(getMaximumDistance());
            printStream.print(sb.toString());
            printStream.println();
        }
    }

    @Override // java.util.Map
    public final V put(K k2, V v) {
        return (V) put(k2, v, this._isDirectKeyComparator ? k2.hashCode() : this._keyComparator.hashCodeOf(k2), this._isShared, false, false);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: javolution.util.FastMap<K, V> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public final d<K, V> putEntry(K k2, V v) {
        int i2;
        if (this._isDirectKeyComparator) {
            i2 = k2.hashCode();
        } else {
            i2 = this._keyComparator.hashCodeOf(k2);
        }
        return (d) put(k2, v, i2, this._isShared, false, true);
    }

    @Override // java.util.Map
    public final V putIfAbsent(K k2, V v) {
        int i2;
        if (this._isDirectKeyComparator) {
            i2 = k2.hashCode();
        } else {
            i2 = this._keyComparator.hashCodeOf(k2);
        }
        return (V) put(k2, v, i2, this._isShared, true, false);
    }

    @Override // java.util.Map
    public final V remove(Object obj) {
        return (V) remove(obj, this._isDirectKeyComparator ? obj.hashCode() : this._keyComparator.hashCodeOf(obj), this._isShared);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: javolution.util.FastMap<K, V> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.b5j
    public void reset() {
        this._isShared = false;
        clear();
        FastComparator<Object> fastComparator = FastComparator.DEFAULT;
        setKeyComparator(fastComparator);
        setValueComparator(fastComparator);
    }

    public final FastMap<V, K> reverse() {
        FastMap<V, K> fastMap = (FastMap) FACTORY.d();
        d<K, V> dVar = this._head;
        d<K, V> dVar2 = this._tail;
        while (true) {
            dVar = dVar.f16355a;
            if (dVar == dVar2) {
                return fastMap;
            }
            fastMap.put(dVar.d, dVar.c);
        }
    }

    public FastMap<K, V> setKeyComparator(FastComparator<? super K> fastComparator) {
        boolean z;
        this._keyComparator = fastComparator;
        if (fastComparator == FastComparator.DIRECT || (fastComparator == FastComparator.DEFAULT && !FastComparator.REHASH_SYSTEM_HASHCODE.f2475a.booleanValue())) {
            z = true;
        } else {
            z = false;
        }
        this._isDirectKeyComparator = z;
        return this;
    }

    public FastMap<K, V> setShared(boolean z) {
        this._isShared = z;
        return this;
    }

    public FastMap<K, V> setValueComparator(FastComparator<? super V> fastComparator) {
        this._valueComparator = fastComparator;
        return this;
    }

    public FastMap<K, V> shared() {
        this._isShared = true;
        return this;
    }

    @Override // java.util.Map
    public final int size() {
        if (!this._useSubMaps) {
            return this._entryCount;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            FastMap[] fastMapArr = this._subMaps;
            if (i2 >= fastMapArr.length) {
                return i3;
            }
            i3 += fastMapArr[i2].size();
            i2++;
        }
    }

    public final d<K, V> tail() {
        return this._tail;
    }

    @Override // java.lang.Object
    public final String toString() {
        return toText().toString();
    }

    @Override // com.oplus.aiunit.vision.mgi
    public Text toText() {
        return Text.valueOf(entrySet());
    }

    public final Map<K, V> unmodifiable() {
        if (this._unmodifiable == null) {
            this._unmodifiable = new i(this, null);
        }
        return this._unmodifiable;
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        if (this._values == null) {
            this._values = new k(this, null);
        }
        return this._values;
    }

    /* loaded from: classes4.dex */
    public final class f extends FastCollection implements Set {
        private final FastComparator _entryComparator;

        /* loaded from: classes4.dex */
        public class a extends FastComparator {
            public a() {
            }

            @Override // javolution.util.FastComparator
            public boolean areEqual(Object obj, Object obj2) {
                if ((obj instanceof Map.Entry) && (obj2 instanceof Map.Entry)) {
                    Map.Entry entry = (Map.Entry) obj;
                    Map.Entry entry2 = (Map.Entry) obj2;
                    if (!FastMap.this._keyComparator.areEqual(entry.getKey(), entry2.getKey()) || !FastMap.this._valueComparator.areEqual(entry.getValue(), entry2.getValue())) {
                        return false;
                    }
                    return true;
                } else if (obj == null && obj2 == null) {
                    return true;
                } else {
                    return false;
                }
            }

            @Override // javolution.util.FastComparator, java.util.Comparator
            public int compare(Object obj, Object obj2) {
                return FastMap.this._keyComparator.compare(obj, obj2);
            }

            @Override // javolution.util.FastComparator
            public int hashCodeOf(Object obj) {
                Map.Entry entry = (Map.Entry) obj;
                return FastMap.this._valueComparator.hashCodeOf(entry.getValue()) + FastMap.this._keyComparator.hashCodeOf(entry.getKey());
            }
        }

        private f() {
            this._entryComparator = new a();
        }

        @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
        public void clear() {
            FastMap.this.clear();
        }

        @Override // javolution.util.FastCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            d<K, V> entry2 = FastMap.this.getEntry(entry.getKey());
            if (entry2 == null) {
                return false;
            }
            return FastMap.this._valueComparator.areEqual(entry2.d, entry.getValue());
        }

        @Override // javolution.util.FastCollection
        public void delete(FastCollection.b bVar) {
            FastMap.this.remove(((d) bVar).c);
        }

        @Override // javolution.util.FastCollection
        public FastComparator getValueComparator() {
            return this._entryComparator;
        }

        @Override // javolution.util.FastCollection
        public FastCollection.b head() {
            return FastMap.this._head;
        }

        @Override // javolution.util.FastCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            FastMap fastMap = FastMap.this;
            e eVar = (e) e.e.d();
            eVar.f16356a = fastMap;
            eVar.c = fastMap._head.f16355a;
            eVar.d = fastMap._tail;
            return eVar;
        }

        @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
        public int size() {
            return FastMap.this.size();
        }

        @Override // javolution.util.FastCollection
        public FastCollection.b tail() {
            return FastMap.this._tail;
        }

        @Override // javolution.util.FastCollection
        public Object valueOf(FastCollection.b bVar) {
            return (Map.Entry) bVar;
        }

        public /* synthetic */ f(FastMap fastMap, a aVar) {
            this();
        }
    }

    public FastMap(String str) {
        this();
        new a(str, this);
    }

    private final d getEntry(Object obj, int i2) {
        d<K, V> dVar;
        FastMap subMap = getSubMap(i2);
        d<K, V>[] dVarArr = subMap._entries;
        int length = dVarArr.length - 1;
        int i3 = i2 >> subMap._keyShift;
        while (true) {
            dVar = dVarArr[i3 & length];
            if (dVar == null) {
                return null;
            }
            K k2 = dVar.c;
            if (obj == k2) {
                break;
            }
            if (i2 == dVar.e) {
                if (this._isDirectKeyComparator) {
                    if (obj.equals(k2)) {
                        break;
                    }
                } else if (this._keyComparator.areEqual(obj, k2)) {
                    break;
                }
            }
            i3++;
        }
        return dVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r13v0, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r14v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    private final Object put(Object obj, Object obj2, int i2, boolean z, boolean z2, boolean z3) {
        d<K, V> dVar;
        d<K, V> dVar2;
        Object put;
        FastMap subMap = getSubMap(i2);
        d<K, V>[] dVarArr = subMap._entries;
        int length = dVarArr.length - 1;
        int i3 = i2 >> subMap._keyShift;
        int i4 = -1;
        while (true) {
            int i5 = i3 & length;
            dVar = dVarArr[i5];
            if (dVar == null) {
                if (i4 < 0) {
                    i4 = i5;
                }
                if (z) {
                    synchronized (this) {
                        put = put(obj, obj2, i2, false, z2, z3);
                    }
                    return put;
                }
                if (!this._isShared) {
                    dVar2 = this._tail;
                    dVar2.c = obj;
                    dVar2.d = obj2;
                    dVar2.e = i2;
                    if (dVar2.f16355a == null) {
                        createNewEntries();
                    }
                    dVarArr[i4] = dVar2;
                    subMap._entryCount += ONE_VOLATILE;
                    this._tail = this._tail.f16355a;
                } else {
                    if (this._tail.f16355a == null) {
                        createNewEntries();
                    }
                    d<K, V> dVar3 = this._tail;
                    d<K, V> dVar4 = dVar3.f16355a;
                    dVar3.f16355a = dVar4.f16355a;
                    dVar4.c = obj;
                    dVar4.d = obj2;
                    dVar4.e = i2;
                    dVar4.f16355a = dVar3;
                    dVar4.b = dVar3.b;
                    dVarArr[i4] = dVar4;
                    subMap._entryCount += ONE_VOLATILE;
                    dVar4.f16355a.b = dVar4;
                    dVar4.b.f16355a = dVar4;
                    dVar2 = dVar4;
                }
                if (subMap._entryCount + subMap._nullCount > (dVarArr.length >> 1)) {
                    subMap.resizeTable(this._isShared);
                }
                if (z3) {
                    return dVar2;
                }
                return null;
            }
            if (dVar != d.f) {
                K k2 = dVar.c;
                if (obj == k2) {
                    break;
                } else if (i2 != dVar.e) {
                    continue;
                } else if (this._isDirectKeyComparator) {
                    if (obj.equals(k2)) {
                        break;
                    }
                } else if (this._keyComparator.areEqual(obj, k2)) {
                    break;
                }
            } else if (i4 < 0) {
                i4 = i5;
            }
            i3++;
        }
        if (z2) {
            return z3 ? dVar : dVar.d;
        }
        V v = dVar.d;
        dVar.d = obj2;
        return z3 ? dVar : v;
    }

    private final Object remove(Object obj, int i2, boolean z) {
        int i3;
        d<K, V> dVar;
        Object remove;
        FastMap subMap = getSubMap(i2);
        d<K, V>[] dVarArr = subMap._entries;
        int length = dVarArr.length - 1;
        int i4 = i2 >> subMap._keyShift;
        while (true) {
            i3 = i4 & length;
            dVar = dVarArr[i3];
            if (dVar == null) {
                return null;
            }
            K k2 = dVar.c;
            if (obj == k2) {
                break;
            }
            if (i2 == dVar.e) {
                if (this._isDirectKeyComparator) {
                    if (obj.equals(k2)) {
                        break;
                    }
                } else if (this._keyComparator.areEqual(obj, k2)) {
                    break;
                }
            }
            i4++;
        }
        if (z) {
            synchronized (this) {
                remove = remove(obj, i2, false);
            }
            return remove;
        }
        d<K, V> dVar2 = dVar.b;
        dVar2.f16355a = dVar.f16355a;
        dVar.f16355a.b = dVar2;
        dVarArr[i3] = d.f;
        subMap._nullCount++;
        subMap._entryCount--;
        V v = dVar.d;
        if (!this._isShared) {
            dVar.c = null;
            dVar.d = null;
            d<K, V> dVar3 = this._tail;
            d<K, V> dVar4 = dVar3.f16355a;
            dVar.b = dVar3;
            dVar.f16355a = dVar4;
            dVar3.f16355a = dVar;
            if (dVar4 != null) {
                dVar4.b = dVar;
            }
        }
        return v;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: javolution.util.FastMap<K, V> */
    /* JADX WARN: Multi-variable type inference failed */
    public FastMap(int i2) {
        FastComparator<Object> fastComparator = FastComparator.DEFAULT;
        setKeyComparator(fastComparator);
        setValueComparator(fastComparator);
        setup(i2);
    }

    /* access modifiers changed from: private */
    public static void reset(Object[] objArr) {
        int i2 = 0;
        while (i2 < objArr.length) {
            int length = objArr.length - i2;
            byte[] bArr = sgc.f9919a;
            if (length >= 1024) {
                length = 1024;
            }
            System.arraycopy(NULL_ENTRIES, 0, objArr, i2, length);
            i2 += length;
        }
    }

    public FastMap(Map<? extends K, ? extends V> map) {
        this(map.size());
        putAll(map);
    }

    private FastMap(d[] dVarArr) {
        this._entries = dVarArr;
    }
}
