package javolution.util;

import com.oplus.aiunit.vision.b5j;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.gsd;
import com.oplus.aiunit.vision.sgc;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import javolution.context.PersistentContext;
import javolution.util.FastCollection;

/* loaded from: classes4.dex */
public class FastTable<E> extends FastCollection<E> implements List<E>, b5j, RandomAccess {
    private static final int B0 = 4;
    private static final int B1 = 10;
    private static final int C0 = 16;
    private static final int C1 = 1024;
    private static final int M1 = 1023;
    private static final long serialVersionUID = 1;
    private transient int _capacity;
    private transient E[][] _high;
    private transient E[] _low;
    private transient int _size;
    private transient FastComparator<? super E> _valueComparator;
    private static final gsd FACTORY = new a();
    private static final Object[] NULL_BLOCK = new Object[1024];

    /* loaded from: classes4.dex */
    public static class a extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new FastTable();
        }
    }

    /* loaded from: classes4.dex */
    public class b extends PersistentContext.b {
        public b(String str, Object obj) {
            super(str, obj);
        }

        @Override // javolution.context.PersistentContext.b
        public final void a() {
            FastTable fastTable = FastTable.this;
            fastTable.clear();
            fastTable.addAll((FastList) this.b);
        }
    }

    /* loaded from: classes4.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FastTable fastTable = FastTable.this;
            if (fastTable._capacity < 1024) {
                FastTable.access$060(fastTable, 1);
                Object[] objArr = new Object[fastTable._capacity];
                System.arraycopy(fastTable._low, 0, objArr, 0, fastTable._size);
                fastTable._low = objArr;
                fastTable._high[0] = objArr;
                return;
            }
            int i = fastTable._capacity >> 10;
            if (i >= fastTable._high.length) {
                Object[][] objArr2 = new Object[fastTable._high.length * 2];
                System.arraycopy(fastTable._high, 0, objArr2, 0, fastTable._high.length);
                fastTable._high = objArr2;
            }
            fastTable._high[i] = new Object[1024];
            FastTable.access$012(fastTable, 1024);
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements ListIterator {
        public static final a h = new a();

        /* renamed from: a  reason: collision with root package name */
        public FastTable f16360a;
        public int b;
        public int c;
        public int d;
        public int e;
        public Object[] f;
        public Object[][] g;

        /* loaded from: classes4.dex */
        public static class a extends gsd {
            @Override // com.oplus.aiunit.vision.gsd
            public final void a(Object obj) {
                d dVar = (d) obj;
                dVar.f16360a = null;
                dVar.f = null;
                dVar.g = null;
            }

            @Override // com.oplus.aiunit.vision.gsd
            public final Object b() {
                return new d();
            }
        }

        public static d a(FastTable fastTable, int i, int i2, int i3) {
            d dVar = (d) h.d();
            dVar.f16360a = fastTable;
            dVar.c = i2;
            dVar.d = i3;
            dVar.e = i;
            dVar.f = fastTable._low;
            dVar.g = fastTable._high;
            dVar.b = -1;
            return dVar;
        }

        @Override // java.util.ListIterator
        public final void add(Object obj) {
            FastTable fastTable = this.f16360a;
            int i = this.e;
            this.e = i + 1;
            fastTable.add(i, obj);
            this.d++;
            this.b = -1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            if (this.e != this.d) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            if (this.e != this.c) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            int i = this.e;
            if (i != this.d) {
                this.e = i + 1;
                this.b = i;
                if (i < 1024) {
                    return this.f[i];
                }
                return this.g[i >> 10][i & 1023];
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.e;
        }

        @Override // java.util.ListIterator
        public final Object previous() {
            int i = this.e;
            if (i != this.c) {
                int i2 = i - 1;
                this.e = i2;
                this.b = i2;
                if (i2 < 1024) {
                    return this.f[i2];
                }
                return this.g[i2 >> 10][i2 & 1023];
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.e - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            int i = this.b;
            if (i >= 0) {
                this.f16360a.remove(i);
                this.d--;
                int i2 = this.b;
                int i3 = this.e;
                if (i2 < i3) {
                    this.e = i3 - 1;
                }
                this.b = -1;
                return;
            }
            throw new IllegalStateException();
        }

        @Override // java.util.ListIterator
        public final void set(Object obj) {
            int i = this.b;
            if (i >= 0) {
                this.f16360a.set(i, obj);
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* loaded from: classes4.dex */
    public static final class e extends FastCollection implements List, RandomAccess {
        private static final gsd FACTORY = new a();
        private int _offset;
        private int _size;
        private FastTable _table;

        /* loaded from: classes4.dex */
        public static class a extends gsd {
            @Override // com.oplus.aiunit.vision.gsd
            public final void a(Object obj) {
                ((e) obj)._table = null;
            }

            @Override // com.oplus.aiunit.vision.gsd
            public final Object b() {
                return new e(null);
            }
        }

        private e() {
        }

        public static e valueOf(FastTable fastTable, int i, int i2) {
            e eVar = (e) FACTORY.d();
            eVar._table = fastTable;
            eVar._offset = i;
            eVar._size = i2;
            return eVar;
        }

        @Override // java.util.List
        public void add(int i, Object obj) {
            throw new UnsupportedOperationException("Insertion not supported, thread-safe collections.");
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection collection) {
            throw new UnsupportedOperationException("Insertion not supported, thread-safe collections.");
        }

        @Override // javolution.util.FastCollection
        public void delete(FastCollection.b bVar) {
            throw new UnsupportedOperationException("Deletion not supported, thread-safe collections.");
        }

        @Override // java.util.List
        public Object get(int i) {
            if (i >= 0 && i < this._size) {
                return this._table.get(i + this._offset);
            }
            throw new IndexOutOfBoundsException(bic.a("index: ", i));
        }

        @Override // javolution.util.FastCollection
        public FastCollection.b head() {
            return Index.valueOf(-1);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            FastComparator<? super E> valueComparator = this._table.getValueComparator();
            int i = -1;
            do {
                i++;
                if (i >= this._size) {
                    return -1;
                }
            } while (!valueComparator.areEqual(obj, (Object) this._table.get(this._offset + i)));
            return i;
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            FastComparator<? super E> valueComparator = this._table.getValueComparator();
            int i = this._size;
            do {
                i--;
                if (i < 0) {
                    return -1;
                }
            } while (!valueComparator.areEqual(obj, (Object) this._table.get(this._offset + i)));
            return i;
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // java.util.List
        public Object remove(int i) {
            throw new UnsupportedOperationException("Deletion not supported, thread-safe collections.");
        }

        @Override // java.util.List
        public Object set(int i, Object obj) {
            if (i >= 0 && i < this._size) {
                return this._table.set(i + this._offset, obj);
            }
            throw new IndexOutOfBoundsException(bic.a("index: ", i));
        }

        @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
        public int size() {
            return this._size;
        }

        @Override // java.util.List
        public List subList(int i, int i2) {
            if (i >= 0 && i2 <= this._size && i <= i2) {
                return valueOf(this._table, this._offset + i, i2 - i);
            }
            StringBuilder a2 = bl2.a("fromIndex: ", i, ", toIndex: ", i2, " for list of size: ");
            a2.append(this._size);
            throw new IndexOutOfBoundsException(a2.toString());
        }

        @Override // javolution.util.FastCollection
        public FastCollection.b tail() {
            return Index.valueOf(this._size);
        }

        public /* synthetic */ e(a aVar) {
            this();
        }

        @Override // java.util.List
        public ListIterator listIterator(int i) {
            int i2;
            if (i < 0 || i > (i2 = this._size)) {
                StringBuilder a2 = be8.a("index: ", i, " for table of size: ");
                a2.append(this._size);
                throw new IndexOutOfBoundsException(a2.toString());
            }
            FastTable fastTable = this._table;
            int i3 = this._offset;
            return d.a(fastTable, i + i3, i3, i2 + i3);
        }

        @Override // javolution.util.FastCollection
        public Object valueOf(FastCollection.b bVar) {
            return this._table.get(((Index) bVar).intValue() + this._offset);
        }
    }

    public FastTable() {
        this._valueComparator = FastComparator.DEFAULT;
        this._capacity = 16;
        E[] eArr = (E[]) new Object[16];
        this._low = eArr;
        E[][] eArr2 = (E[][]) new Object[1];
        this._high = eArr2;
        eArr2[0] = eArr;
    }

    public static /* synthetic */ int access$012(FastTable fastTable, int i) {
        int i2 = fastTable._capacity + i;
        fastTable._capacity = i2;
        return i2;
    }

    public static /* synthetic */ int access$060(FastTable fastTable, int i) {
        int i2 = fastTable._capacity << i;
        fastTable._capacity = i2;
        return i2;
    }

    private static boolean defaultEquals(Object obj, Object obj2) {
        if (obj == null) {
            if (obj2 != null) {
                return false;
            }
        } else if (obj != obj2 && !obj.equals(obj2)) {
            return false;
        }
        return true;
    }

    private void increaseCapacity() {
        new c().run();
    }

    public static <E> FastTable<E> newInstance() {
        return (FastTable) FACTORY.d();
    }

    private int partition(int i, int i2, FastComparator fastComparator) {
        E e2 = get(i);
        int i3 = i;
        int i4 = i2;
        while (true) {
            if (fastComparator.compare(get(i3), e2) > 0 || i3 >= i2) {
                while (fastComparator.compare(get(i4), e2) > 0 && i4 > i) {
                    i4--;
                }
                if (i3 < i4) {
                    E e3 = get(i3);
                    set(i3, get(i4));
                    set(i4, e3);
                }
                if (i4 <= i3) {
                    set(i, get(i4));
                    set(i4, e2);
                    return i4;
                }
            } else {
                i3++;
            }
        }
    }

    private void quicksort(int i, int i2, FastComparator fastComparator) {
        if (i < i2) {
            int partition = partition(i, i2, fastComparator);
            quicksort(i, partition - 1, fastComparator);
            quicksort(partition + 1, i2, fastComparator);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: javolution.util.FastTable<E> */
    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) {
        int i;
        setValueComparator((FastComparator) objectInputStream.readObject());
        int readInt = objectInputStream.readInt();
        this._capacity = 16;
        while (true) {
            i = this._capacity;
            if (i >= this._size || i >= 1024) {
                break;
            }
            this._capacity = i << 1;
        }
        E[] eArr = (E[]) new Object[i];
        this._low = eArr;
        E[][] eArr2 = (E[][]) new Object[1];
        this._high = eArr2;
        eArr2[0] = eArr;
        for (int i2 = 0; i2 < readInt; i2++) {
            addLast(objectInputStream.readObject());
        }
    }

    public static void recycle(FastTable fastTable) {
        FACTORY.e(fastTable);
    }

    private void shiftLeft(int i, int i2) {
        while (i < this._size) {
            int i3 = i - i2;
            E[][] eArr = this._high;
            eArr[i3 >> 10][i3 & 1023] = eArr[i >> 10][i & 1023];
            i++;
        }
    }

    private void shiftRight(int i, int i2) {
        int i3;
        while (true) {
            i3 = this._size;
            if (i3 + i2 >= this._capacity) {
                increaseCapacity();
            }
        }
        while (true) {
            i3--;
            if (i3 >= i) {
                int i4 = i3 + i2;
                E[][] eArr = this._high;
                eArr[i4 >> 10][i4 & 1023] = eArr[i3 >> 10][i3 & 1023];
            } else {
                return;
            }
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeObject(getValueComparator());
        int i = this._size;
        objectOutputStream.writeInt(i);
        for (int i2 = 0; i2 < i; i2++) {
            objectOutputStream.writeObject(get(i2));
        }
    }

    @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
    public final boolean add(E e2) {
        if (this._size >= this._capacity) {
            increaseCapacity();
        }
        E[][] eArr = this._high;
        int i = this._size;
        eArr[i >> 10][i & 1023] = e2;
        this._size = i + 1;
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: E[][] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends E> collection) {
        if (i < 0 || i > this._size) {
            throw new IndexOutOfBoundsException(bic.a("index: ", i));
        }
        int size = collection.size();
        shiftRight(i, size);
        Iterator<? extends E> it = collection.iterator();
        int i2 = i + size;
        while (i < i2) {
            ((E[][]) this._high)[i >> 10][i & 1023] = it.next();
            i++;
        }
        this._size += size;
        if (size != 0) {
            return true;
        }
        return false;
    }

    public final void addLast(E e2) {
        add(e2);
    }

    @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
    public final void clear() {
        int i = 0;
        while (true) {
            int i2 = this._size;
            if (i < i2) {
                int i3 = i2 - i;
                byte[] bArr = sgc.f9919a;
                if (i3 >= 1024) {
                    i3 = 1024;
                }
                System.arraycopy(NULL_BLOCK, 0, this._high[i >> 10], 0, i3);
                i += 1024;
            } else {
                this._size = 0;
                return;
            }
        }
    }

    @Override // javolution.util.FastCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // javolution.util.FastCollection
    public final void delete(FastCollection.b bVar) {
        remove(((Index) bVar).intValue());
    }

    @Override // java.util.List
    public final E get(int i) {
        if (i >= this._size) {
            throw new IndexOutOfBoundsException();
        } else if (i < 1024) {
            return this._low[i];
        } else {
            return this._high[i >> 10][i & 1023];
        }
    }

    public final int getCapacity() {
        return this._capacity;
    }

    public final E getFirst() {
        if (this._size != 0) {
            return this._low[0];
        }
        throw new NoSuchElementException();
    }

    public final E getLast() {
        int i = this._size;
        if (i != 0) {
            return get(i - 1);
        }
        throw new NoSuchElementException();
    }

    @Override // javolution.util.FastCollection
    public FastComparator<? super E> getValueComparator() {
        return this._valueComparator;
    }

    @Override // javolution.util.FastCollection
    public final FastCollection.b head() {
        return Index.valueOf(-1);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i;
        FastComparator<? super E> valueComparator = getValueComparator();
        int i2 = 0;
        loop0: while (true) {
            int i3 = this._size;
            if (i2 >= i3) {
                return -1;
            }
            Object[] objArr = this._high[i2 >> 10];
            int length = objArr.length;
            int i4 = i3 - i2;
            byte[] bArr = sgc.f9919a;
            if (length >= i4) {
                length = i4;
            }
            i = 0;
            while (i < length) {
                if (valueComparator == FastComparator.DEFAULT) {
                    if (defaultEquals(obj, objArr[i])) {
                        break loop0;
                    }
                    i++;
                } else if (valueComparator.areEqual(obj, objArr[i])) {
                    break loop0;
                } else {
                    i++;
                }
            }
            i2 += length;
        }
        return i2 + i;
    }

    @Override // javolution.util.FastCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return d.a(this, 0, 0, this._size);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0033, code lost:
        r1 = r1 - r4;
     */
    @Override // java.util.List
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int lastIndexOf(java.lang.Object r8) {
        /*
            r7 = this;
            javolution.util.FastComparator r0 = r7.getValueComparator()
            int r1 = r7._size
            int r1 = r1 + -1
        L_0x0008:
            r2 = -1
            if (r1 < 0) goto L_0x0035
            E[][] r3 = r7._high
            int r4 = r1 >> 10
            r3 = r3[r4]
            r4 = r1 & 1023(0x3ff, float:1.434E-42)
            int r4 = r4 + 1
            r5 = r4
        L_0x0016:
            int r5 = r5 + r2
            if (r5 < 0) goto L_0x0033
            javolution.util.FastComparator<java.lang.Object> r6 = javolution.util.FastComparator.DEFAULT
            if (r0 != r6) goto L_0x0026
            r6 = r3[r5]
            boolean r6 = defaultEquals(r8, r6)
            if (r6 == 0) goto L_0x0016
            goto L_0x002e
        L_0x0026:
            r6 = r3[r5]
            boolean r6 = r0.areEqual(r8, r6)
            if (r6 == 0) goto L_0x0016
        L_0x002e:
            int r1 = r1 + r5
            int r1 = r1 - r4
            int r1 = r1 + 1
            return r1
        L_0x0033:
            int r1 = r1 - r4
            goto L_0x0008
        L_0x0035:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: javolution.util.FastTable.lastIndexOf(java.lang.Object):int");
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return d.a(this, 0, 0, this._size);
    }

    @Override // java.util.List
    public final E remove(int i) {
        E e2 = get(i);
        shiftLeft(i + 1, 1);
        int i2 = this._size - 1;
        this._size = i2;
        this._high[i2 >> 10][i2 & 1023] = null;
        return e2;
    }

    public final E removeLast() {
        int i = this._size;
        if (i != 0) {
            int i2 = i - 1;
            this._size = i2;
            E[] eArr = this._high[i2 >> 10];
            E e2 = eArr[i2 & 1023];
            eArr[i2 & 1023] = null;
            return e2;
        }
        throw new NoSuchElementException();
    }

    public final void removeRange(int i, int i2) {
        if (i < 0 || i2 < 0 || i > i2 || i2 > this._size) {
            StringBuilder a2 = bl2.a("FastTable removeRange(", i, ", ", i2, ") index out of bounds, size: ");
            a2.append(this._size);
            throw new IndexOutOfBoundsException(a2.toString());
        }
        int i3 = i2 - i;
        shiftLeft(i2, i3);
        int i4 = this._size - i3;
        this._size = i4;
        int i5 = i3 + i4;
        while (i4 < i5) {
            this._high[i4 >> 10][i4 & 1023] = null;
            i4++;
        }
    }

    @Override // com.oplus.aiunit.vision.b5j
    public void reset() {
        clear();
        setValueComparator(FastComparator.DEFAULT);
    }

    @Override // java.util.List
    public final E set(int i, E e2) {
        if (i < this._size) {
            E[] eArr = this._high[i >> 10];
            int i2 = i & 1023;
            E e3 = eArr[i2];
            eArr[i2] = e2;
            return e3;
        }
        throw new IndexOutOfBoundsException();
    }

    public void setSize(int i) {
        while (this._size < i) {
            addLast(null);
        }
        while (this._size > i) {
            removeLast();
        }
    }

    public FastTable<E> setValueComparator(FastComparator<? super E> fastComparator) {
        this._valueComparator = fastComparator;
        return this;
    }

    @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this._size;
    }

    public final FastTable<E> sort() {
        int i = this._size;
        if (i > 1) {
            quicksort(0, i - 1, getValueComparator());
        }
        return this;
    }

    @Override // java.util.List
    public final List<E> subList(int i, int i2) {
        if (i >= 0 && i2 <= this._size && i <= i2) {
            return e.valueOf(this, i, i2 - i);
        }
        StringBuilder a2 = bl2.a("fromIndex: ", i, ", toIndex: ", i2, " for list of size: ");
        a2.append(this._size);
        throw new IndexOutOfBoundsException(a2.toString());
    }

    @Override // javolution.util.FastCollection
    public final FastCollection.b tail() {
        return Index.valueOf(this._size);
    }

    public final void trimToSize() {
        while (true) {
            int i = this._capacity;
            if (i - this._size > 1024) {
                int i2 = i - 1024;
                this._capacity = i2;
                this._high[i2 >> 10] = null;
            } else {
                return;
            }
        }
    }

    @Override // javolution.util.FastCollection
    public final E valueOf(FastCollection.b bVar) {
        return get(((Index) bVar).intValue());
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i) {
        int i2;
        if (i >= 0 && i <= (i2 = this._size)) {
            return d.a(this, i, 0, i2);
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // javolution.util.FastCollection
    public List<E> unmodifiable() {
        return (List) super.unmodifiable();
    }

    @Override // java.util.List
    public final void add(int i, E e2) {
        if (i < 0 || i > this._size) {
            throw new IndexOutOfBoundsException(bic.a("index: ", i));
        }
        shiftRight(i, 1);
        this._high[i >> 10][i & 1023] = e2;
        this._size++;
    }

    public FastTable(String str) {
        this();
        new b(str, this);
    }

    public FastTable(int i) {
        this();
        while (i > this._capacity) {
            increaseCapacity();
        }
    }

    public FastTable(Collection<? extends E> collection) {
        this(collection.size());
        addAll(collection);
    }
}
