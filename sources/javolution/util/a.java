package javolution.util;

import com.oplus.aiunit.vision.gsd;
import java.util.Iterator;
import java.util.NoSuchElementException;
import javolution.util.FastCollection;

/* compiled from: FastIterator.java */
/* loaded from: classes4.dex */
public final class a implements Iterator {
    public static final C1075a e = new C1075a();

    /* renamed from: a  reason: collision with root package name */
    public FastCollection f16361a;
    public FastCollection.b b;
    public FastCollection.b c;
    public FastCollection.b d;

    /* compiled from: FastIterator.java */
    /* renamed from: javolution.util.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C1075a extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final void a(Object obj) {
            a aVar = (a) obj;
            aVar.f16361a = null;
            aVar.b = null;
            aVar.c = null;
            aVar.d = null;
        }

        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new a();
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
        FastCollection.b bVar = this.c;
        if (bVar != this.d) {
            this.b = bVar;
            this.c = bVar.getNext();
            return this.f16361a.valueOf(this.b);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        FastCollection.b bVar = this.b;
        if (bVar != null) {
            FastCollection.b previous = bVar.getPrevious();
            this.f16361a.delete(this.b);
            this.b = null;
            this.c = previous.getNext();
            return;
        }
        throw new IllegalStateException();
    }
}
