package com.oplus.aiunit.vision;

import com.adobe.internal.xmp.XMPException;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import okhttp3.HttpUrl;

/* compiled from: XMPNode.java */
/* loaded from: classes.dex */
public final class o6o implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public String f7913a;
    public String b;
    public o6o c;
    public ArrayList d;
    public ArrayList e;
    public n7i f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;

    /* compiled from: XMPNode.java */
    /* loaded from: classes.dex */
    public class a implements Iterator {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Iterator f7914a;

        public a(Iterator it) {
            this.f7914a = it;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f7914a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            return this.f7914a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("remove() is not allowed due to the internal contraints");
        }
    }

    public o6o() {
        throw null;
    }

    public o6o(String str, String str2, n7i n7i) {
        this.d = null;
        this.e = null;
        this.f7913a = str;
        this.b = str2;
        this.f = n7i;
    }

    public static o6o g(String str, List list) {
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            o6o o6o = (o6o) it.next();
            if (o6o.f7913a.equals(str)) {
                return o6o;
            }
        }
        return null;
    }

    public final void a(int i, o6o o6o) {
        e(o6o.f7913a);
        o6o.c = this;
        ((ArrayList) i()).add(i - 1, o6o);
    }

    public final void b(o6o o6o) {
        e(o6o.f7913a);
        o6o.c = this;
        i().add(o6o);
    }

    @Override // java.lang.Object
    public final Object clone() {
        return f();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        if (l().c(Integer.MIN_VALUE)) {
            return this.b.compareTo(((o6o) obj).b);
        }
        return this.f7913a.compareTo(((o6o) obj).f7913a);
    }

    public final void d(o6o o6o) {
        String str = o6o.f7913a;
        if (HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(str) || g(str, this.e) == null) {
            o6o.c = this;
            o6o.l().e(32, true);
            l().e(16, true);
            if ("xml:lang".equals(o6o.f7913a)) {
                this.f.e(64, true);
                ((ArrayList) o()).add(0, o6o);
            } else if ("rdf:type".equals(o6o.f7913a)) {
                this.f.e(128, true);
                ((ArrayList) o()).add(this.f.f() ? 1 : 0, o6o);
            } else {
                ((ArrayList) o()).add(o6o);
            }
        } else {
            throw new XMPException(if3.a("Duplicate '", str, "' qualifier"), EventType.SCENE_MODE_AUDIO_IN);
        }
    }

    public final void e(String str) {
        if (!HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(str) && g(str, i()) != null) {
            throw new XMPException(if3.a("Duplicate property or field node '", str, "'"), EventType.SCENE_MODE_AUDIO_IN);
        }
    }

    public final o6o f() {
        n7i n7i;
        try {
            n7i = new n7i(l().f11278a);
        } catch (XMPException unused) {
            n7i = new n7i();
        }
        o6o o6o = new o6o(this.f7913a, this.b, n7i);
        try {
            Iterator t = t();
            while (t.hasNext()) {
                o6o f = ((o6o) t.next()).f();
                if (f != null) {
                    o6o.b(f);
                }
            }
            Iterator u = u();
            while (u.hasNext()) {
                o6o f2 = ((o6o) u.next()).f();
                if (f2 != null) {
                    o6o.d(f2);
                }
            }
        } catch (XMPException unused2) {
        }
        return o6o;
    }

    public final o6o h(int i) {
        return (o6o) i().get(i - 1);
    }

    public final List i() {
        if (this.d == null) {
            this.d = new ArrayList(0);
        }
        return this.d;
    }

    public final int j() {
        ArrayList arrayList = this.d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final n7i l() {
        if (this.f == null) {
            this.f = new n7i();
        }
        return this.f;
    }

    public final o6o n(int i) {
        return (o6o) o().get(i - 1);
    }

    public final List o() {
        if (this.e == null) {
            this.e = new ArrayList(0);
        }
        return this.e;
    }

    public final int p() {
        ArrayList arrayList = this.e;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final boolean q() {
        ArrayList arrayList = this.d;
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        return true;
    }

    public final boolean r() {
        ArrayList arrayList = this.e;
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        return true;
    }

    public final Iterator t() {
        if (this.d != null) {
            return ((ArrayList) i()).iterator();
        }
        return Collections.EMPTY_LIST.listIterator();
    }

    public final Iterator u() {
        if (this.e != null) {
            return new a(((ArrayList) o()).iterator());
        }
        return Collections.EMPTY_LIST.iterator();
    }

    public final void v(o6o o6o) {
        n7i l = l();
        if ("xml:lang".equals(o6o.f7913a)) {
            l.e(64, false);
        } else if ("rdf:type".equals(o6o.f7913a)) {
            l.e(128, false);
        }
        ((ArrayList) o()).remove(o6o);
        if (this.e.isEmpty()) {
            l.e(16, false);
            this.e = null;
        }
    }

    public final void w() {
        if (r()) {
            o6o[] o6oArr = (o6o[]) ((ArrayList) o()).toArray(new o6o[p()]);
            int i = 0;
            while (o6oArr.length > i && ("xml:lang".equals(o6oArr[i].f7913a) || "rdf:type".equals(o6oArr[i].f7913a))) {
                o6oArr[i].w();
                i++;
            }
            Arrays.sort(o6oArr, i, o6oArr.length);
            ListIterator listIterator = this.e.listIterator();
            for (int i2 = 0; i2 < o6oArr.length; i2++) {
                listIterator.next();
                listIterator.set(o6oArr[i2]);
                o6oArr[i2].w();
            }
        }
        if (q()) {
            if (!l().g()) {
                Collections.sort(this.d);
            }
            Iterator t = t();
            while (t.hasNext()) {
                ((o6o) t.next()).w();
            }
        }
    }
}
