package javolution.util;

import com.oplus.aiunit.vision.b5j;
import com.oplus.aiunit.vision.gsd;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Iterator;
import java.util.Set;
import javolution.util.FastCollection;
import javolution.util.FastMap;

/* loaded from: classes4.dex */
public class FastSet<E> extends FastCollection<E> implements Set<E>, b5j {
    private static final gsd FACTORY = new a();
    private static final long serialVersionUID = 1;
    private transient FastMap _map;

    /* loaded from: classes4.dex */
    public static class a extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new FastSet();
        }
    }

    public FastSet() {
        this(new FastMap());
    }

    public static <E> FastSet<E> newInstance() {
        return (FastSet) FACTORY.d();
    }

    private void readObject(ObjectInputStream objectInputStream) {
        int readInt = objectInputStream.readInt();
        this._map = new FastMap(readInt);
        setValueComparator((FastComparator) objectInputStream.readObject());
        while (true) {
            int i = readInt - 1;
            if (readInt != 0) {
                Object readObject = objectInputStream.readObject();
                this._map.put(readObject, readObject);
                readInt = i;
            } else {
                return;
            }
        }
    }

    public static void recycle(FastSet fastSet) {
        FACTORY.e(fastSet);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeObject(getValueComparator());
        objectOutputStream.writeInt(size());
        FastMap.d head = this._map.head();
        FastMap.d tail = this._map.tail();
        while (true) {
            head = head.f16355a;
            if (head != tail) {
                objectOutputStream.writeObject(head.c);
            } else {
                return;
            }
        }
    }

    @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
    public final boolean add(E e) {
        if (this._map.put(e, e) == null) {
            return true;
        }
        return false;
    }

    @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this._map.clear();
    }

    @Override // javolution.util.FastCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this._map.containsKey(obj);
    }

    @Override // javolution.util.FastCollection
    public final void delete(FastCollection.b bVar) {
        this._map.remove(((FastMap.d) bVar).c);
    }

    @Override // javolution.util.FastCollection
    public FastComparator<? super E> getValueComparator() {
        return this._map.getKeyComparator();
    }

    @Override // javolution.util.FastCollection
    public final FastCollection.b head() {
        return this._map.head();
    }

    @Override // javolution.util.FastCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return this._map.keySet().iterator();
    }

    @Override // javolution.util.FastCollection, java.util.Collection
    public final boolean remove(Object obj) {
        if (this._map.remove(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.b5j
    public void reset() {
        this._map.reset();
    }

    public FastSet<E> setValueComparator(FastComparator<? super E> fastComparator) {
        this._map.setKeyComparator(fastComparator);
        return this;
    }

    @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this._map.size();
    }

    @Override // javolution.util.FastCollection
    public final FastCollection.b tail() {
        return this._map.tail();
    }

    @Override // javolution.util.FastCollection
    public final E valueOf(FastCollection.b bVar) {
        return (E) ((FastMap.d) bVar).c;
    }

    public FastSet(String str) {
        this(new FastMap(str));
    }

    @Override // javolution.util.FastCollection
    public Set<E> unmodifiable() {
        return (Set) super.unmodifiable();
    }

    public FastSet(int i) {
        this(new FastMap(i));
    }

    public FastSet(Set<? extends E> set) {
        this(new FastMap(set.size()));
        addAll(set);
    }

    private FastSet(FastMap fastMap) {
        this._map = fastMap;
    }
}
