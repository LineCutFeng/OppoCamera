package javolution.util;

import com.oplus.aiunit.vision.b5j;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.gsd;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import javolution.context.PersistentContext;
import javolution.util.FastCollection;

/* loaded from: classes4.dex */
public class FastList<E> extends FastCollection<E> implements List<E>, b5j {
    private static final gsd FACTORY = new a();
    private static final long serialVersionUID = 1;
    private transient Node<E> _head;
    private transient int _size;
    private transient Node<E> _tail;
    private transient FastComparator<? super E> _valueComparator;

    /* loaded from: classes4.dex */
    public static class Node<E> implements FastCollection.b, Serializable {
        private Node<E> _next;
        private Node<E> _previous;
        private E _value;

        public final E getValue() {
            return this._value;
        }

        @Override // javolution.util.FastCollection.b
        public final Node<E> getNext() {
            return this._next;
        }

        @Override // javolution.util.FastCollection.b
        public final Node<E> getPrevious() {
            return this._previous;
        }
    }

    /* loaded from: classes4.dex */
    public static class a extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new FastList();
        }
    }

    /* loaded from: classes4.dex */
    public class b extends PersistentContext.b {
        public b(String str, Object obj) {
            super(str, obj);
        }

        @Override // javolution.context.PersistentContext.b
        public final void a() {
            FastList fastList = FastList.this;
            fastList.clear();
            fastList.addAll((FastList) this.b);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements ListIterator {
        public static final a f = new a();

        /* renamed from: a  reason: collision with root package name */
        public FastList f16353a;
        public Node b;
        public Node c;
        public int d;
        public int e;

        /* loaded from: classes4.dex */
        public static class a extends gsd {
            @Override // com.oplus.aiunit.vision.gsd
            public final void a(Object obj) {
                c cVar = (c) obj;
                cVar.f16353a = null;
                cVar.c = null;
                cVar.b = null;
            }

            @Override // com.oplus.aiunit.vision.gsd
            public final Object b() {
                return new c();
            }
        }

        public static c a(FastList fastList, Node node, int i, int i2) {
            c cVar = (c) f.d();
            cVar.f16353a = fastList;
            cVar.b = node;
            cVar.e = i;
            cVar.d = i2;
            return cVar;
        }

        @Override // java.util.ListIterator
        public final void add(Object obj) {
            this.f16353a.addBefore(this.b, obj);
            this.c = null;
            this.d++;
            this.e++;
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
            if (this.e != 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            int i = this.e;
            if (i != this.d) {
                this.e = i + 1;
                Node node = this.b;
                this.c = node;
                this.b = node._next;
                return this.c._value;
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
            if (i != 0) {
                this.e = i - 1;
                Node node = this.b._previous;
                this.b = node;
                this.c = node;
                return node._value;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.e - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            Node node = this.c;
            if (node != null) {
                Node node2 = this.b;
                if (node2 == node) {
                    this.b = node2._next;
                } else {
                    this.e--;
                }
                this.f16353a.delete(this.c);
                this.c = null;
                this.d--;
                return;
            }
            throw new IllegalStateException();
        }

        @Override // java.util.ListIterator
        public final void set(Object obj) {
            Node node = this.c;
            if (node != null) {
                node._value = obj;
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* loaded from: classes4.dex */
    public static final class d extends FastCollection implements List, Serializable {
        private static final gsd FACTORY = new a();
        private Node _head;
        private FastList _list;
        private int _size;
        private Node _tail;

        /* loaded from: classes4.dex */
        public static class a extends gsd {
            @Override // com.oplus.aiunit.vision.gsd
            public final void a(Object obj) {
                d dVar = (d) obj;
                dVar._list = null;
                dVar._head = null;
                dVar._tail = null;
            }

            @Override // com.oplus.aiunit.vision.gsd
            public final Object b() {
                return new d(null);
            }
        }

        private d() {
        }

        private final Node nodeAt(int i) {
            int i2 = this._size;
            if (i <= (i2 >> 1)) {
                Node node = this._head;
                while (true) {
                    int i3 = i - 1;
                    if (i < 0) {
                        return node;
                    }
                    node = node._next;
                    i = i3;
                }
            } else {
                Node node2 = this._tail;
                int i4 = i2 - i;
                while (true) {
                    int i5 = i4 - 1;
                    if (i4 <= 0) {
                        return node2;
                    }
                    node2 = node2._previous;
                    i4 = i5;
                }
            }
        }

        public static d valueOf(FastList fastList, Node node, Node node2, int i) {
            d dVar = (d) FACTORY.d();
            dVar._list = fastList;
            dVar._head = node;
            dVar._tail = node2;
            dVar._size = i;
            return dVar;
        }

        @Override // java.util.List
        public void add(int i, Object obj) {
            if (i < 0 || i > this._size) {
                throw new IndexOutOfBoundsException(bic.a("index: ", i));
            }
            this._list.addBefore(nodeAt(i), obj);
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection collection) {
            if (i < 0 || i > this._size) {
                throw new IndexOutOfBoundsException(bic.a("index: ", i));
            }
            Node<E> nodeAt = nodeAt(i);
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this._list.addBefore(nodeAt, it.next());
            }
            if (collection.size() != 0) {
                return true;
            }
            return false;
        }

        @Override // javolution.util.FastCollection
        public void delete(FastCollection.b bVar) {
            this._list.delete(bVar);
        }

        @Override // java.util.List
        public Object get(int i) {
            if (i >= 0 && i < this._size) {
                return nodeAt(i)._value;
            }
            throw new IndexOutOfBoundsException(bic.a("index: ", i));
        }

        @Override // javolution.util.FastCollection
        public FastCollection.b head() {
            return this._head;
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            FastComparator<? super E> valueComparator = this._list.getValueComparator();
            Node node = this._head;
            Node node2 = this._tail;
            int i = 0;
            while (true) {
                node = node._next;
                if (node == node2) {
                    return -1;
                }
                if (valueComparator.areEqual(obj, (Object) node._value)) {
                    return i;
                }
                i++;
            }
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            FastComparator<? super E> valueComparator = getValueComparator();
            int size = size() - 1;
            Node node = this._tail;
            Node node2 = this._head;
            while (true) {
                node = node._previous;
                if (node == node2) {
                    return -1;
                }
                if (valueComparator.areEqual(obj, (Object) node._value)) {
                    return size;
                }
                size--;
            }
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // java.util.List
        public Object remove(int i) {
            if (i < 0 || i >= this._size) {
                throw new IndexOutOfBoundsException(bic.a("index: ", i));
            }
            Node nodeAt = nodeAt(i);
            Object obj = nodeAt._value;
            this._list.delete(nodeAt);
            return obj;
        }

        @Override // java.util.List
        public Object set(int i, Object obj) {
            if (i < 0 || i >= this._size) {
                throw new IndexOutOfBoundsException(bic.a("index: ", i));
            }
            Node nodeAt = nodeAt(i);
            Object obj2 = nodeAt._value;
            nodeAt._value = obj;
            return obj2;
        }

        @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
        public int size() {
            return this._size;
        }

        @Override // java.util.List
        public List subList(int i, int i2) {
            if (i >= 0 && i2 <= this._size && i <= i2) {
                return valueOf(this._list, nodeAt(i)._previous, nodeAt(i2), i2 - i);
            }
            StringBuilder a2 = bl2.a("fromIndex: ", i, ", toIndex: ", i2, " for list of size: ");
            a2.append(this._size);
            throw new IndexOutOfBoundsException(a2.toString());
        }

        @Override // javolution.util.FastCollection
        public FastCollection.b tail() {
            return this._tail;
        }

        public /* synthetic */ d(a aVar) {
            this();
        }

        @Override // java.util.List
        public ListIterator listIterator(int i) {
            if (i >= 0 && i <= this._size) {
                return c.a(this._list, nodeAt(i), i, this._size);
            }
            StringBuilder a2 = be8.a("index: ", i, " for list of size: ");
            a2.append(this._size);
            throw new IndexOutOfBoundsException(a2.toString());
        }

        @Override // javolution.util.FastCollection
        public Object valueOf(FastCollection.b bVar) {
            return this._list.valueOf(bVar);
        }
    }

    public FastList() {
        this(4);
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
        Node<E> newNode = newNode();
        this._tail._next = newNode;
        ((Node) newNode)._previous = this._tail;
        Node<E> newNode2 = newNode();
        ((Node) newNode)._next = newNode2;
        ((Node) newNode2)._previous = newNode;
        Node<E> newNode3 = newNode();
        ((Node) newNode2)._next = newNode3;
        ((Node) newNode3)._previous = newNode2;
        Node<E> newNode4 = newNode();
        ((Node) newNode3)._next = newNode4;
        ((Node) newNode4)._previous = newNode3;
    }

    public static <E> FastList<E> newInstance() {
        return (FastList) FACTORY.d();
    }

    private final Node<E> nodeAt(int i) {
        Node<E> node = this._head;
        while (true) {
            int i2 = i - 1;
            if (i < 0) {
                return node;
            }
            node = ((Node) node)._next;
            i = i2;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: javolution.util.FastList<E> */
    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) {
        this._head = new Node<>();
        Node<E> node = new Node<>();
        this._tail = node;
        ((Node) this._head)._next = node;
        ((Node) this._tail)._previous = this._head;
        setValueComparator((FastComparator) objectInputStream.readObject());
        int readInt = objectInputStream.readInt();
        while (true) {
            int i = readInt - 1;
            if (readInt != 0) {
                addLast(objectInputStream.readObject());
                readInt = i;
            } else {
                return;
            }
        }
    }

    public static void recycle(FastList fastList) {
        FACTORY.e(fastList);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeObject(getValueComparator());
        objectOutputStream.writeInt(this._size);
        Node<E> node = this._head;
        int i = this._size;
        while (true) {
            int i2 = i - 1;
            if (i != 0) {
                node = ((Node) node)._next;
                objectOutputStream.writeObject(((Node) node)._value);
                i = i2;
            } else {
                return;
            }
        }
    }

    @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
    public final boolean add(E e) {
        addLast(e);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: javolution.util.FastList<E> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends E> collection) {
        if (i < 0 || i > this._size) {
            throw new IndexOutOfBoundsException(bic.a("index: ", i));
        }
        Node nodeAt = nodeAt(i);
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            addBefore(nodeAt, it.next());
        }
        if (collection.size() != 0) {
            return true;
        }
        return false;
    }

    public final void addBefore(Node<E> node, E e) {
        if (((Node) this._tail)._next == null) {
            increaseCapacity();
        }
        Node node2 = ((Node) this._tail)._next;
        Node node3 = ((Node) this._tail)._next = node2._next;
        if (node3 != null) {
            node3._previous = this._tail;
        }
        Node node4 = ((Node) node)._previous;
        node4._next = node2;
        ((Node) node)._previous = node2;
        node2._next = node;
        node2._previous = node4;
        node2._value = e;
        this._size++;
    }

    public final void addFirst(E e) {
        addBefore(((Node) this._head)._next, e);
    }

    public void addLast(E e) {
        if (((Node) this._tail)._next == null) {
            increaseCapacity();
        }
        ((Node) this._tail)._value = e;
        this._tail = ((Node) this._tail)._next;
        this._size++;
    }

    @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this._size = 0;
        Node<E> node = this._head;
        Node<E> node2 = this._tail;
        while (true) {
            node = ((Node) node)._next;
            if (node != node2) {
                ((Node) node)._value = null;
            } else {
                this._tail = ((Node) this._head)._next;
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
        Node node = (Node) bVar;
        this._size--;
        node._value = null;
        node._previous._next = node._next;
        node._next._previous = node._previous;
        Node node2 = ((Node) this._tail)._next;
        node._previous = this._tail;
        node._next = node2;
        ((Node) this._tail)._next = node;
        if (node2 != null) {
            node2._previous = node;
        }
    }

    @Override // java.util.List
    public final E get(int i) {
        if (i >= 0 && i < this._size) {
            return (E) ((Node) nodeAt(i))._value;
        }
        throw new IndexOutOfBoundsException(bic.a("index: ", i));
    }

    public final E getFirst() {
        Node<E> node = ((Node) this._head)._next;
        if (node != this._tail) {
            return (E) ((Node) node)._value;
        }
        throw new NoSuchElementException();
    }

    public final E getLast() {
        Node<E> node = ((Node) this._tail)._previous;
        if (node != this._head) {
            return (E) ((Node) node)._value;
        }
        throw new NoSuchElementException();
    }

    @Override // javolution.util.FastCollection
    public FastComparator<? super E> getValueComparator() {
        return this._valueComparator;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0028, code lost:
        return r2;
     */
    @Override // java.util.List
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int indexOf(java.lang.Object r5) {
        /*
            r4 = this;
            javolution.util.FastComparator r0 = r4.getValueComparator()
            javolution.util.FastList$Node<E> r1 = r4._head
            javolution.util.FastList$Node<E> r4 = r4._tail
            r2 = 0
        L_0x0009:
            javolution.util.FastList$Node r1 = javolution.util.FastList.Node.access$000(r1)
            if (r1 == r4) goto L_0x002c
            javolution.util.FastComparator<java.lang.Object> r3 = javolution.util.FastComparator.DEFAULT
            if (r0 != r3) goto L_0x001e
            java.lang.Object r3 = javolution.util.FastList.Node.access$200(r1)
            boolean r3 = defaultEquals(r5, r3)
            if (r3 == 0) goto L_0x0029
            goto L_0x0028
        L_0x001e:
            java.lang.Object r3 = javolution.util.FastList.Node.access$200(r1)
            boolean r3 = r0.areEqual(r5, r3)
            if (r3 == 0) goto L_0x0029
        L_0x0028:
            return r2
        L_0x0029:
            int r2 = r2 + 1
            goto L_0x0009
        L_0x002c:
            r4 = -1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: javolution.util.FastList.indexOf(java.lang.Object):int");
    }

    @Override // javolution.util.FastCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        FastComparator<? super E> valueComparator = getValueComparator();
        int size = size() - 1;
        Node<E> node = this._tail;
        Node<E> node2 = this._head;
        while (true) {
            node = ((Node) node)._previous;
            if (node == node2) {
                return -1;
            }
            if (valueComparator == FastComparator.DEFAULT) {
                if (defaultEquals(obj, ((Node) node)._value)) {
                    break;
                }
                size--;
            } else if (valueComparator.areEqual(obj, (Object) ((Node) node)._value)) {
                break;
            } else {
                size--;
            }
        }
        return size;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return c.a(this, ((Node) this._head)._next, 0, this._size);
    }

    public Node<E> newNode() {
        return new Node<>();
    }

    @Override // java.util.List
    public final E remove(int i) {
        if (i < 0 || i >= this._size) {
            throw new IndexOutOfBoundsException(bic.a("index: ", i));
        }
        Node<E> nodeAt = nodeAt(i);
        E e = (E) ((Node) nodeAt)._value;
        delete(nodeAt);
        return e;
    }

    public final E removeFirst() {
        Node<E> node = ((Node) this._head)._next;
        if (node != this._tail) {
            E e = (E) ((Node) node)._value;
            delete(node);
            return e;
        }
        throw new NoSuchElementException();
    }

    public final E removeLast() {
        int i = this._size;
        if (i != 0) {
            this._size = i - 1;
            Node<E> node = ((Node) this._tail)._previous;
            E e = (E) ((Node) node)._value;
            this._tail = node;
            ((Node) node)._value = null;
            return e;
        }
        throw new NoSuchElementException();
    }

    @Override // com.oplus.aiunit.vision.b5j
    public void reset() {
        clear();
        setValueComparator(FastComparator.DEFAULT);
    }

    @Override // java.util.List
    public final E set(int i, E e) {
        if (i < 0 || i >= this._size) {
            throw new IndexOutOfBoundsException(bic.a("index: ", i));
        }
        Node<E> nodeAt = nodeAt(i);
        E e2 = (E) ((Node) nodeAt)._value;
        ((Node) nodeAt)._value = e;
        return e2;
    }

    public FastList<E> setValueComparator(FastComparator<? super E> fastComparator) {
        this._valueComparator = fastComparator;
        return this;
    }

    @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this._size;
    }

    @Override // java.util.List
    public final List<E> subList(int i, int i2) {
        if (i >= 0 && i2 <= this._size && i <= i2) {
            return d.valueOf(this, ((Node) nodeAt(i))._previous, nodeAt(i2), i2 - i);
        }
        StringBuilder a2 = bl2.a("fromIndex: ", i, ", toIndex: ", i2, " for list of size: ");
        a2.append(this._size);
        throw new IndexOutOfBoundsException(a2.toString());
    }

    @Override // javolution.util.FastCollection
    public final E valueOf(FastCollection.b bVar) {
        return (E) ((Node) bVar)._value;
    }

    public FastList(String str) {
        this();
        new b(str, this);
    }

    @Override // java.util.List
    public final void add(int i, E e) {
        if (i < 0 || i > this._size) {
            throw new IndexOutOfBoundsException(bic.a("index: ", i));
        }
        addBefore(nodeAt(i), e);
    }

    @Override // javolution.util.FastCollection
    public final Node<E> head() {
        return this._head;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i) {
        if (i >= 0 && i <= this._size) {
            return c.a(this, nodeAt(i), i, this._size);
        }
        throw new IndexOutOfBoundsException(bic.a("index: ", i));
    }

    @Override // javolution.util.FastCollection
    public final Node<E> tail() {
        return this._tail;
    }

    @Override // javolution.util.FastCollection
    public List<E> unmodifiable() {
        return (List) super.unmodifiable();
    }

    public FastList(int i) {
        this._head = newNode();
        Node<E> newNode = newNode();
        this._tail = newNode;
        this._valueComparator = FastComparator.DEFAULT;
        ((Node) this._head)._next = newNode;
        ((Node) this._tail)._previous = this._head;
        Node<E> node = this._tail;
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i2 < i) {
                Node<E> newNode2 = newNode();
                ((Node) newNode2)._previous = node;
                ((Node) node)._next = newNode2;
                node = newNode2;
                i2 = i3;
            } else {
                return;
            }
        }
    }

    public FastList(Collection<? extends E> collection) {
        this(collection.size());
        addAll(collection);
    }
}
