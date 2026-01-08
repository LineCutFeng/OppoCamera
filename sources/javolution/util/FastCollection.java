package javolution.util;

import com.oplus.aiunit.vision.mgi;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import javolution.text.Text;
import javolution.xml.XMLSerializable;

/* loaded from: classes4.dex */
public abstract class FastCollection<E> implements Collection<E>, XMLSerializable, mgi {
    private static final Object NULL = new Object();

    /* loaded from: classes4.dex */
    public interface b {
        b getNext();

        b getPrevious();
    }

    /* loaded from: classes4.dex */
    public class c implements Collection, Serializable {

        /* loaded from: classes4.dex */
        public class a implements Iterator {

            /* renamed from: a  reason: collision with root package name */
            public final Object[] f16351a;
            public int b;
            public Object c;

            public a(Object[] objArr) {
                this.f16351a = objArr;
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                if (this.b < this.f16351a.length) {
                    return true;
                }
                return false;
            }

            @Override // java.util.Iterator
            public final Object next() {
                int i = this.b;
                this.b = i + 1;
                Object obj = this.f16351a[i];
                this.c = obj;
                return obj;
            }

            @Override // java.util.Iterator
            public final void remove() {
                Object obj = this.c;
                if (obj != null) {
                    c.this.remove(obj);
                    this.c = null;
                    return;
                }
                throw new IllegalStateException();
            }
        }

        /* loaded from: classes4.dex */
        public class b implements Iterator {

            /* renamed from: a  reason: collision with root package name */
            public final Object[] f16352a;
            public int b;
            public int c;

            public b(Object[] objArr) {
                this.f16352a = objArr;
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                if (this.b < this.f16352a.length) {
                    return true;
                }
                return false;
            }

            @Override // java.util.Iterator
            public final Object next() {
                int i = this.b;
                this.b = i + 1;
                return this.f16352a[i];
            }

            @Override // java.util.Iterator
            public final void remove() {
                int i = this.b;
                if (i == 0) {
                    throw new IllegalStateException();
                } else if (this.f16352a[i - 1] != FastCollection.NULL) {
                    this.f16352a[this.b - 1] = FastCollection.NULL;
                    this.c++;
                    synchronized (c.this) {
                        ((List) FastCollection.this).remove(this.b - this.c);
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        private c() {
        }

        private synchronized void writeObject(ObjectOutputStream objectOutputStream) {
            objectOutputStream.defaultWriteObject();
        }

        @Override // java.util.Collection
        public synchronized boolean add(Object obj) {
            return FastCollection.this.add(obj);
        }

        @Override // java.util.Collection
        public synchronized boolean addAll(Collection collection) {
            return FastCollection.this.addAll(collection);
        }

        @Override // java.util.Collection
        public synchronized void clear() {
            FastCollection.this.clear();
        }

        @Override // java.util.Collection
        public synchronized boolean contains(Object obj) {
            return FastCollection.this.contains(obj);
        }

        @Override // java.util.Collection
        public synchronized boolean containsAll(Collection collection) {
            return FastCollection.this.containsAll(collection);
        }

        @Override // java.util.Collection
        public synchronized boolean isEmpty() {
            return FastCollection.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public synchronized Iterator iterator() {
            FastCollection fastCollection = FastCollection.this;
            if (fastCollection instanceof List) {
                return new b(fastCollection.toArray());
            }
            return new a(fastCollection.toArray());
        }

        @Override // java.util.Collection
        public synchronized boolean remove(Object obj) {
            return FastCollection.this.remove(obj);
        }

        @Override // java.util.Collection
        public synchronized boolean removeAll(Collection collection) {
            return FastCollection.this.removeAll(collection);
        }

        @Override // java.util.Collection
        public synchronized boolean retainAll(Collection collection) {
            return FastCollection.this.retainAll(collection);
        }

        @Override // java.util.Collection
        public synchronized int size() {
            return FastCollection.this.size();
        }

        @Override // java.util.Collection
        public synchronized Object[] toArray() {
            return FastCollection.this.toArray();
        }

        @Override // java.lang.Object
        public synchronized String toString() {
            return FastCollection.this.toString();
        }

        @Override // java.util.Collection
        public synchronized Object[] toArray(Object[] objArr) {
            return FastCollection.this.toArray(objArr);
        }
    }

    /* loaded from: classes4.dex */
    public class d extends FastCollection implements List, Set {
        public d() {
        }

        @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
        public boolean add(Object obj) {
            throw new UnsupportedOperationException("Unmodifiable");
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection collection) {
            throw new UnsupportedOperationException("Unmodifiable");
        }

        @Override // javolution.util.FastCollection, java.util.Collection
        public boolean contains(Object obj) {
            return FastCollection.this.contains(obj);
        }

        @Override // javolution.util.FastCollection, java.util.Collection
        public boolean containsAll(Collection collection) {
            return FastCollection.this.containsAll(collection);
        }

        @Override // javolution.util.FastCollection
        public void delete(b bVar) {
            throw new UnsupportedOperationException("Unmodifiable");
        }

        @Override // java.util.List
        public Object get(int i) {
            return ((List) FastCollection.this).get(i);
        }

        @Override // javolution.util.FastCollection
        public FastComparator getValueComparator() {
            return FastCollection.this.getValueComparator();
        }

        @Override // javolution.util.FastCollection
        public b head() {
            return FastCollection.this.head();
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            return ((List) FastCollection.this).indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            return ((List) FastCollection.this).lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            throw new UnsupportedOperationException("List iterator not supported for unmodifiable collection");
        }

        @Override // java.util.List
        public Object remove(int i) {
            throw new UnsupportedOperationException("Unmodifiable");
        }

        @Override // java.util.List
        public Object set(int i, Object obj) {
            throw new UnsupportedOperationException("Unmodifiable");
        }

        @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
        public int size() {
            return FastCollection.this.size();
        }

        @Override // java.util.List
        public List subList(int i, int i2) {
            throw new UnsupportedOperationException("Sub-List not supported for unmodifiable collection");
        }

        @Override // javolution.util.FastCollection
        public b tail() {
            return FastCollection.this.tail();
        }

        @Override // javolution.util.FastCollection
        public Object valueOf(b bVar) {
            return FastCollection.this.valueOf(bVar);
        }

        @Override // java.util.List
        public void add(int i, Object obj) {
            throw new UnsupportedOperationException("Unmodifiable");
        }

        @Override // java.util.List
        public ListIterator listIterator(int i) {
            throw new UnsupportedOperationException("List iterator not supported for unmodifiable collection");
        }
    }

    /* JADX DEBUG: Type inference failed for r5v0. Raw type applied. Possible types: E, ? super E */
    /* JADX DEBUG: Type inference failed for r6v0. Raw type applied. Possible types: E, ? super E */
    private boolean equalsOrder(List list) {
        if (list == this) {
            return true;
        }
        if (size() != list.size()) {
            return false;
        }
        Iterator<E> it = list.iterator();
        FastComparator<? super E> valueComparator = getValueComparator();
        b head = head();
        b tail = tail();
        do {
            head = head.getNext();
            if (head == tail) {
                return true;
            }
        } while (valueComparator.areEqual((E) valueOf(head), (E) it.next()));
        return false;
    }

    /* JADX DEBUG: Type inference failed for r4v0. Raw type applied. Possible types: E, ? super E */
    private int hashCodeList() {
        FastComparator<? super E> valueComparator = getValueComparator();
        b head = head();
        b tail = tail();
        int i = 1;
        while (true) {
            head = head.getNext();
            if (head == tail) {
                return i;
            }
            i = (i * 31) + valueComparator.hashCodeOf((E) valueOf(head));
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e) {
        throw new UnsupportedOperationException();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: javolution.util.FastCollection<E> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (add(it.next())) {
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        b head = head();
        b tail = tail();
        while (true) {
            tail = tail.getPrevious();
            if (tail != head) {
                delete(tail);
            } else {
                return;
            }
        }
    }

    /* JADX DEBUG: Type inference failed for r3v0. Raw type applied. Possible types: E, ? super E */
    @Override // java.util.Collection
    public boolean contains(Object obj) {
        FastComparator<? super E> valueComparator = getValueComparator();
        b head = head();
        b tail = tail();
        do {
            head = head.getNext();
            if (head == tail) {
                return false;
            }
        } while (!valueComparator.areEqual(obj, (E) valueOf(head)));
        return true;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract void delete(b bVar);

    @Override // java.util.Collection, java.lang.Object, java.util.Set
    public boolean equals(Object obj) {
        if (this instanceof List) {
            if (obj instanceof List) {
                return equalsOrder((List) obj);
            }
            return false;
        } else if ((obj instanceof List) || !(obj instanceof Collection)) {
            return false;
        } else {
            Collection<?> collection = (Collection) obj;
            if (this == collection || (size() == collection.size() && containsAll(collection))) {
                return true;
            }
            return false;
        }
    }

    public FastComparator<? super E> getValueComparator() {
        return FastComparator.DEFAULT;
    }

    /* JADX DEBUG: Type inference failed for r4v0. Raw type applied. Possible types: E, ? super E */
    @Override // java.util.Collection, java.lang.Object, java.util.Set
    public int hashCode() {
        if (this instanceof List) {
            return hashCodeList();
        }
        FastComparator<? super E> valueComparator = getValueComparator();
        b head = head();
        b tail = tail();
        int i = 0;
        while (true) {
            head = head.getNext();
            if (head == tail) {
                return i;
            }
            i += valueComparator.hashCodeOf((E) valueOf(head));
        }
    }

    public abstract b head();

    @Override // java.util.Collection
    public final boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        a aVar = (a) a.e.d();
        aVar.f16361a = this;
        aVar.c = head().getNext();
        aVar.d = tail();
        return aVar;
    }

    /* JADX DEBUG: Type inference failed for r3v0. Raw type applied. Possible types: E, ? super E */
    @Override // java.util.Collection
    public boolean remove(Object obj) {
        FastComparator<? super E> valueComparator = getValueComparator();
        b head = head();
        b tail = tail();
        do {
            head = head.getNext();
            if (head == tail) {
                return false;
            }
        } while (!valueComparator.areEqual(obj, (E) valueOf(head)));
        delete(head);
        return true;
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        b head = head();
        b previous = tail().getPrevious();
        boolean z = false;
        while (previous != head) {
            b previous2 = previous.getPrevious();
            if (contains(collection, valueOf(previous), getValueComparator())) {
                delete(previous);
                z = true;
            }
            previous = previous2;
        }
        return z;
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        b head = head();
        b previous = tail().getPrevious();
        boolean z = false;
        while (previous != head) {
            b previous2 = previous.getPrevious();
            if (!contains(collection, valueOf(previous), getValueComparator())) {
                delete(previous);
                z = true;
            }
            previous = previous2;
        }
        return z;
    }

    public Collection<E> shared() {
        return new c();
    }

    @Override // java.util.Collection, java.util.Set
    public abstract int size();

    public abstract b tail();

    @Override // java.util.Collection
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @Override // java.lang.Object
    public final String toString() {
        return toText().toString();
    }

    @Override // com.oplus.aiunit.vision.mgi
    public Text toText() {
        Text valueOf = Text.valueOf((Object) "{");
        b head = head();
        b tail = tail();
        while (true) {
            head = head.getNext();
            if (head == tail) {
                return valueOf.plus("}");
            }
            valueOf = valueOf.plus(valueOf(head));
            if (head.getNext() != tail) {
                valueOf = valueOf.plus(", ");
            }
        }
    }

    public Collection<E> unmodifiable() {
        return new d();
    }

    public abstract E valueOf(b bVar);

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: T[] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        int size = size();
        if (tArr.length >= size) {
            if (tArr.length > size) {
                tArr[size] = 0;
            }
            b head = head();
            b tail = tail();
            int i = 0;
            while (true) {
                head = head.getNext();
                if (head == tail) {
                    return tArr;
                }
                tArr[i] = valueOf(head);
                i++;
            }
        } else {
            throw new UnsupportedOperationException("Destination array too small");
        }
    }

    private static boolean contains(Collection collection, Object obj, FastComparator fastComparator) {
        if ((collection instanceof FastCollection) && ((FastCollection) collection).getValueComparator().equals(fastComparator)) {
            return collection.contains(obj);
        }
        Iterator<E> it = collection.iterator();
        while (it.hasNext()) {
            if (fastComparator.areEqual(obj, it.next())) {
                return true;
            }
        }
        return false;
    }
}
