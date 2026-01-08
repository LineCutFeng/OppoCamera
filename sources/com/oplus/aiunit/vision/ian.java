package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: VVMBusImpl.kt */
@SourceDebugExtension({"SMAP\nVVMBusImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VVMBusImpl.kt\ncom/oplus/gallery/foundation/archv2/bus/VVMBusImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,385:1\n1855#2,2:386\n1855#2,2:389\n1855#2,2:391\n1855#2,2:393\n1855#2,2:395\n1855#2,2:397\n1855#2,2:399\n1855#2,2:401\n1855#2,2:403\n1855#2,2:405\n1#3:388\n*S KotlinDebug\n*F\n+ 1 VVMBusImpl.kt\ncom/oplus/gallery/foundation/archv2/bus/VVMBusImpl\n*L\n76#1:386,2\n201#1:389,2\n216#1:391,2\n233#1:393,2\n245#1:395,2\n259#1:397,2\n281#1:399,2\n293#1:401,2\n313#1:403,2\n343#1:405,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ian implements dan {

    /* renamed from: a  reason: collision with root package name */
    public final LifecycleOwner f5412a;
    public boolean b;
    public final HashMap c = new HashMap(0);
    public final HashMap d = new HashMap(0);
    public final Object e = new Object();
    public final HashMap f = new HashMap(0);
    public final CopyOnWriteArrayList<m8n> g = new CopyOnWriteArrayList<>();

    public ian(ean ean, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(ean, "broker");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        this.f5412a = lifecycleOwner;
    }

    @Override // com.oplus.aiunit.vision.xpa
    public final boolean a(String str) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(str, "topicOwner");
        synchronized (this.e) {
            Iterator it = this.c.entrySet().iterator();
            while (true) {
                z = true;
                if (!it.hasNext()) {
                    z2 = false;
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (StringsKt__StringsKt.contains$default((CharSequence) entry.getKey(), str, false, 2, (Object) null)) {
                    Integer num = (Integer) this.f.get(Integer.valueOf(entry.getValue().hashCode()));
                    if (num != null) {
                        i2 = num.intValue();
                    } else {
                        i2 = 0;
                    }
                    if (i2 > 0) {
                        z2 = true;
                        break;
                    }
                }
            }
            Iterator it2 = this.d.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = z2;
                    break;
                }
                Map.Entry entry2 = (Map.Entry) it2.next();
                if (StringsKt__StringsKt.contains$default((CharSequence) entry2.getKey(), str, false, 2, (Object) null)) {
                    Integer num2 = (Integer) this.f.get(Integer.valueOf(entry2.getValue().hashCode()));
                    if (num2 != null) {
                        i = num2.intValue();
                    } else {
                        i = 0;
                    }
                    if (i > 0) {
                        break;
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.y4a
    public final <R> void b(String str, kui<R> kui) {
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(kui, "channel");
        synchronized (this.e) {
            gmd gmd = (gmd) this.d.remove(str);
            if (gmd == null) {
                kg8.K("VVMBusImpl", "unregister: The topic is not exists, cannot unregister this replierChannel.", null);
            } else if (this.f.keySet().contains(Integer.valueOf(gmd.hashCode()))) {
                this.f.remove(Integer.valueOf(gmd.hashCode()));
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.xpa
    public final void c(EditingVM.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "listener");
        this.g.remove(hVar);
    }

    @Override // com.oplus.aiunit.vision.y4a
    public final <T, R> void d(String str, kui<R> kui, k8i<T> k8i) {
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(kui, "replierChannel");
        Intrinsics.checkNotNullParameter(k8i, "publisherChannel");
        b(str, kui);
        l(str, k8i);
    }

    @Override // com.oplus.aiunit.vision.z4a
    public final List e(String str) {
        Object obj;
        m8i m8i;
        s95 s95 = s95.f9809a;
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(s95, "config");
        synchronized (this.e) {
            Object obj2 = this.c.get(str);
            obj = null;
            if (obj2 instanceof m8i) {
                m8i = (m8i) obj2;
            } else {
                m8i = null;
            }
            if (m8i != null) {
                obj = m8i.b.getValue();
            }
        }
        if (obj != null) {
            return CollectionsKt.listOf(obj);
        }
        return CollectionsKt.emptyList();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r5v15, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.z4a
    public final gmd f(String str, Function1 function1) {
        int i;
        boolean z;
        m8i m8i;
        int i2;
        gmd gmd;
        T t;
        int i3;
        s95 s95 = s95.f9809a;
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(s95, "config");
        Intrinsics.checkNotNullParameter(function1, "observer");
        if (this.b) {
            kg8.K("VVMBusImpl", "subscribeDuplex: Bus is released, it's unable to subscribe now.", null);
            return null;
        }
        synchronized (this.e) {
            i = 0;
            if (!this.c.containsKey(str)) {
                if (!this.d.containsKey(str)) {
                    z = true;
                }
            }
            z = false;
        }
        if (z) {
            Iterator<m8n> it = this.g.iterator();
            while (it.hasNext()) {
                it.next().a(1, str);
            }
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.e) {
            Object obj = this.c.get(str);
            if (obj instanceof m8i) {
                m8i = (m8i) obj;
            } else {
                m8i = null;
            }
            if (m8i != null) {
                Intrinsics.checkNotNullParameter(function1, "observer");
                l8i l8i = new l8i(function1, 0);
                m8i.c.put(function1, l8i);
                Unit unit = Unit.INSTANCE;
                m8i.b.observe(m8i.f7081a, l8i);
                Integer num = (Integer) this.f.get(Integer.valueOf(m8i.hashCode()));
                if (num != null) {
                    i3 = num.intValue();
                } else {
                    i3 = 0;
                }
                i2 = i3 + 1;
                this.f.put(Integer.valueOf(m8i.hashCode()), Integer.valueOf(i2));
            } else {
                i2 = 1;
            }
            Object obj2 = this.d.get(str);
            if (obj2 instanceof gmd) {
                gmd = (gmd) obj2;
            } else {
                gmd = null;
            }
            if (gmd != null) {
                Integer num2 = (Integer) this.f.get(Integer.valueOf(gmd.hashCode()));
                if (num2 != null) {
                    i = num2.intValue();
                }
                int i4 = i + 1;
                this.f.put(Integer.valueOf(gmd.hashCode()), Integer.valueOf(i4));
                i2 += i4;
                t = gmd;
            } else {
                t = 0;
            }
            objectRef.element = t;
            Unit unit2 = Unit.INSTANCE;
        }
        if (t == 0) {
            nd8.a("subscribeDuplex: The topic ", str, " is not yet registered, please register the topic first.", "VVMBusImpl", null);
        } else if (i2 != 1) {
            Iterator<m8n> it2 = this.g.iterator();
            while (it2.hasNext()) {
                it2.next().a(i2, str);
            }
        }
        return (gmd) objectRef.element;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r5v8, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.z4a
    public final gmd g(String str) {
        int i;
        boolean z;
        gmd gmd;
        T t;
        int i2;
        s95 s95 = s95.f9809a;
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(s95, "config");
        if (this.b) {
            kg8.K("VVMBusImpl", "subscribe: Bus is released, it's unable to subscribe now.", null);
            return null;
        }
        synchronized (this.e) {
            i = 0;
            if (!this.c.containsKey(str)) {
                if (!this.d.containsKey(str)) {
                    z = true;
                }
            }
            z = false;
        }
        if (z) {
            Iterator<m8n> it = this.g.iterator();
            while (it.hasNext()) {
                it.next().a(1, str);
            }
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.e) {
            Object obj = this.d.get(str);
            if (obj instanceof gmd) {
                gmd = (gmd) obj;
            } else {
                gmd = null;
            }
            if (gmd != null) {
                Integer num = (Integer) this.f.get(Integer.valueOf(gmd.hashCode()));
                if (num != null) {
                    i = num.intValue();
                }
                int i3 = i + 1;
                this.f.put(Integer.valueOf(gmd.hashCode()), Integer.valueOf(i3));
                i2 = i3 + q(str);
                t = gmd;
            } else {
                t = 0;
                i2 = 1;
            }
            objectRef.element = t;
            Unit unit = Unit.INSTANCE;
        }
        if (t == 0) {
            nd8.a("subscribe: The topic ", str, " is not yet registered, please register the topic first.", "VVMBusImpl", null);
        } else if (i2 != 1) {
            Iterator<m8n> it2 = this.g.iterator();
            while (it2.hasNext()) {
                it2.next().a(i2, str);
            }
        }
        return (gmd) objectRef.element;
    }

    @Override // com.oplus.aiunit.vision.z4a
    public final <T> void h(String str, Function1<? super T, Unit> function1) {
        m8i m8i;
        int i;
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(function1, "observer");
        synchronized (this.e) {
            Object obj = this.c.get(str);
            if (obj instanceof m8i) {
                m8i = (m8i) obj;
            } else {
                m8i = null;
            }
            i = 0;
            if (m8i != null) {
                Intrinsics.checkNotNullParameter(function1, "observer");
                Observer<? super T> observer = (Observer) m8i.c.remove(function1);
                if (observer != null) {
                    m8i.b.removeObserver(observer);
                }
                Integer num = (Integer) this.f.get(Integer.valueOf(m8i.hashCode()));
                if (num != null) {
                    i = num.intValue();
                }
                int i2 = i - 1;
                this.f.put(Integer.valueOf(m8i.hashCode()), Integer.valueOf(i2));
                i = i2 + p(str);
            } else {
                kg8.K("VVMBusImpl", "unsubscribe: The topic is not exist, cannot unsubscribe this observer.", null);
                Unit unit = Unit.INSTANCE;
            }
        }
        Iterator<m8n> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().a(i, str);
        }
    }

    @Override // com.oplus.aiunit.vision.z4a
    public final <T, R> void i(String str, gmd<R> gmd, Function1<? super T, Unit> function1) {
        m8i m8i;
        int i;
        gmd gmd2;
        int i2;
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(gmd, "channel");
        Intrinsics.checkNotNullParameter(function1, "observer");
        synchronized (this.e) {
            Object obj = this.c.get(str);
            if (obj instanceof m8i) {
                m8i = (m8i) obj;
            } else {
                m8i = null;
            }
            int i3 = 0;
            if (m8i != null) {
                Intrinsics.checkNotNullParameter(function1, "observer");
                Observer<? super T> observer = (Observer) m8i.c.remove(function1);
                if (observer != null) {
                    m8i.b.removeObserver(observer);
                }
                Integer num = (Integer) this.f.get(Integer.valueOf(m8i.hashCode()));
                if (num != null) {
                    i2 = num.intValue();
                } else {
                    i2 = 0;
                }
                i = i2 - 1;
                this.f.put(Integer.valueOf(m8i.hashCode()), Integer.valueOf(i));
            } else {
                kg8.K("VVMBusImpl", "unsubscribeDuplex: The topic is not exist, cannot unsubscribe this observer.", null);
                Unit unit = Unit.INSTANCE;
                i = 0;
            }
            Object obj2 = this.d.get(str);
            if (obj2 instanceof gmd) {
                gmd2 = (gmd) obj2;
            } else {
                gmd2 = null;
            }
            if (gmd2 == null) {
                kg8.K("VVMBusImpl", "unsubscribeDuplex: The topic is not exist, cannot unsubscribe this notifierChannel.", null);
                Unit unit2 = Unit.INSTANCE;
            } else if (Intrinsics.areEqual(gmd2, gmd)) {
                Integer num2 = (Integer) this.f.get(Integer.valueOf(gmd2.hashCode()));
                if (num2 != null) {
                    i3 = num2.intValue();
                }
                int i4 = i3 - 1;
                this.f.put(Integer.valueOf(gmd2.hashCode()), Integer.valueOf(i4));
                i += i4;
            }
        }
        Iterator<m8n> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().a(i, str);
        }
    }

    @Override // com.oplus.aiunit.vision.y4a
    public final k8i j(Object obj, String str) {
        k8i k8i;
        Intrinsics.checkNotNullParameter(str, "topic");
        synchronized (this.e) {
            Object obj2 = this.c.get(str);
            if (obj2 instanceof k8i) {
                k8i = (k8i) obj2;
            } else {
                k8i = null;
            }
            if (k8i != null) {
                return k8i;
            }
            m8i m8i = new m8i(this.f5412a, obj);
            this.c.put(str, m8i);
            return m8i;
        }
    }

    @Override // com.oplus.aiunit.vision.y4a
    public final <T, R> k8i<T> k(String str, kui<R> kui) {
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(kui, "replier");
        o(str, kui);
        return j(null, str);
    }

    @Override // com.oplus.aiunit.vision.y4a
    public final <T> void l(String str, k8i<T> k8i) {
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(k8i, "channel");
        synchronized (this.e) {
            if (!this.c.remove(str, k8i)) {
                kg8.K("VVMBusImpl", "unregister: The topic is not exists,  cannot unregister this publisherChannel.", null);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.z4a
    public final <R> void m(String str, gmd<R> gmd) {
        gmd gmd2;
        int i;
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(gmd, "channel");
        synchronized (this.e) {
            Object obj = this.d.get(str);
            if (obj instanceof gmd) {
                gmd2 = (gmd) obj;
            } else {
                gmd2 = null;
            }
            i = 0;
            if (gmd2 == null) {
                kg8.K("VVMBusImpl", "unsubscribe: The topic is not exist, cannot unsubscribe this notifierChannel.", null);
                Unit unit = Unit.INSTANCE;
            } else if (Intrinsics.areEqual(gmd2, gmd)) {
                Integer num = (Integer) this.f.get(Integer.valueOf(gmd2.hashCode()));
                if (num != null) {
                    i = num.intValue();
                }
                int i2 = i - 1;
                this.f.put(Integer.valueOf(gmd2.hashCode()), Integer.valueOf(i2));
                i = i2 + q(str);
            }
        }
        Iterator<m8n> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().a(i, str);
        }
    }

    @Override // com.oplus.aiunit.vision.z4a
    public final <T> void n(String str, mna mna, Function1<? super T, Unit> function1) {
        int i;
        boolean z;
        m8i m8i;
        int i2;
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(mna, "config");
        Intrinsics.checkNotNullParameter(function1, "observer");
        if (this.b) {
            kg8.K("VVMBusImpl", "subscribe: Bus is released, it's unable to subscribe now.", null);
            return;
        }
        synchronized (this.e) {
            i = 0;
            if (!this.c.containsKey(str)) {
                if (!this.d.containsKey(str)) {
                    z = true;
                }
            }
            z = false;
        }
        if (z) {
            Iterator<m8n> it = this.g.iterator();
            while (it.hasNext()) {
                it.next().a(1, str);
            }
        }
        synchronized (this.e) {
            Object obj = this.c.get(str);
            if (obj instanceof m8i) {
                m8i = (m8i) obj;
            } else {
                m8i = null;
            }
            if (m8i != null) {
                Intrinsics.checkNotNullParameter(function1, "observer");
                l8i l8i = new l8i(function1, 0);
                m8i.c.put(function1, l8i);
                Unit unit = Unit.INSTANCE;
                m8i.b.observe(m8i.f7081a, l8i);
                Integer num = (Integer) this.f.get(Integer.valueOf(m8i.hashCode()));
                if (num != null) {
                    i = num.intValue();
                }
                int i3 = i + 1;
                this.f.put(Integer.valueOf(m8i.hashCode()), Integer.valueOf(i3));
                i2 = i3 + p(str);
            } else {
                kg8.K("VVMBusImpl", "subscribe: The topic " + str + " is not yet registered, please register the topic first.", null);
                Unit unit2 = Unit.INSTANCE;
                i2 = 1;
            }
        }
        if (i2 != 1) {
            Iterator<m8n> it2 = this.g.iterator();
            while (it2.hasNext()) {
                it2.next().a(i2, str);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.y4a
    public final <R> void o(String str, kui<R> kui) {
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(kui, "channel");
        synchronized (this.e) {
            if (this.d.containsKey(str)) {
                kg8.K("VVMBusImpl", "register: The topic is already exists, cannot register a replierChannel.", null);
                return;
            }
            this.d.put(str, new hmd(kui));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final int p(String str) {
        Integer num;
        gmd gmd = (gmd) this.d.get(str);
        if (gmd == null || (num = (Integer) this.f.get(Integer.valueOf(gmd.hashCode()))) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final int q(String str) {
        Integer num;
        k8i k8i = (k8i) this.c.get(str);
        if (k8i == null || (num = (Integer) this.f.get(Integer.valueOf(k8i.hashCode()))) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final void r(EditingVM.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "listener");
        this.g.addIfAbsent(hVar);
    }

    @Override // com.oplus.aiunit.vision.dan
    public final void release() {
        m8i m8i;
        this.b = true;
        synchronized (this.e) {
            for (k8i k8i : this.c.values()) {
                if (k8i instanceof m8i) {
                    m8i = (m8i) k8i;
                } else {
                    m8i = null;
                }
                if (m8i != null) {
                    m8i.b.removeObservers(m8i.f7081a);
                }
            }
            this.c.clear();
            this.d.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.dan
    public final void pause() {
    }

    @Override // com.oplus.aiunit.vision.dan
    public final void resume() {
    }
}
