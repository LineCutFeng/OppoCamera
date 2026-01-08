package com.oplus.aiunit.vision;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SelectionModel.kt */
/* loaded from: classes8.dex */
public abstract class ftj<Data> implements sla<Data>, CoroutineScope {

    /* renamed from: a  reason: collision with root package name */
    public final ctj<Data> f4276a;
    public lsj<Data> c;
    public final /* synthetic */ kmn b = new kmn();
    public final CopyOnWriteArraySet<hbe<Data>> d = new CopyOnWriteArraySet<>();
    public final ReentrantReadWriteLock e = new ReentrantReadWriteLock();

    public ftj(uue uue) {
        Intrinsics.checkNotNullParameter(uue, "selectionManager");
        this.f4276a = uue;
    }

    public final boolean B(Data data) {
        lsj<Data> lsj = this.c;
        if (lsj != null) {
            return lsj.b().contains(data);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void a(Set<? extends Data> set) {
        Intrinsics.checkNotNullParameter(set, "items");
        lsj<Data> lsj = this.c;
        if (lsj != null) {
            Intrinsics.checkNotNullParameter(set, "value");
            lsj.c = CollectionsKt.toSet(set);
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.sla
    public void b(Function1<? super Set<? extends Data>, Unit> function1) {
        Unit unit;
        Intrinsics.checkNotNullParameter(function1, "completedHandle");
        lsj<Data> lsj = this.c;
        if (lsj != null) {
            Intrinsics.checkNotNullParameter(function1, "completedHandle");
            ReentrantReadWriteLock.ReadLock readLock = lsj.g.readLock();
            readLock.lock();
            try {
                kg8.i("SelectionData", new nsj(lsj), 2);
                function1.invoke(lsj.e);
                Unit unit2 = Unit.INSTANCE;
                readLock.unlock();
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                readLock.unlock();
                throw th;
            }
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.K("SelectionModel", "submit, selectionData is null", null);
            function1.invoke(SetsKt.emptySet());
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b.getCoroutineContext();
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void h(hbe<Data> hbe) {
        CopyOnWriteArraySet<fbe<Data>> copyOnWriteArraySet;
        Intrinsics.checkNotNullParameter(hbe, "onSelectionListener");
        this.d.add(hbe);
        lsj<Data> lsj = this.c;
        if (lsj != null && (copyOnWriteArraySet = lsj.d) != null) {
            copyOnWriteArraySet.add(hbe);
        }
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void j() {
        lsj<Data> lsj = this.c;
        if (lsj != null) {
            uue uue = uue.c;
            int i = lsj.f6904a;
            synchronized (uue) {
                lsj<Data> remove = uue.b.remove(Integer.valueOf(i));
                if (remove != null) {
                    remove.a();
                }
            }
            lsj.d.clear();
        }
        this.c = null;
        kg8.e("SelectionModel", "destroySelectionData", null);
    }

    @Override // com.oplus.aiunit.vision.sla
    public final Set<Data> l(int i, int i2, boolean z) {
        Set<Data> g;
        lsj<Data> lsj = this.c;
        if (lsj == null || (g = lsj.g(i, i2, z)) == null) {
            return SetsKt.emptySet();
        }
        return g;
    }

    @Override // com.oplus.aiunit.vision.sla
    public final Set<Data> p(boolean z) {
        lsj<Data> lsj = this.c;
        if (lsj != null) {
            return lsj.h(z);
        }
        return SetsKt.emptySet();
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void w(hbe<Data> hbe) {
        CopyOnWriteArraySet<fbe<Data>> copyOnWriteArraySet;
        Intrinsics.checkNotNullParameter(hbe, "onSelectionListener");
        this.d.remove(hbe);
        lsj<Data> lsj = this.c;
        if (lsj != null && (copyOnWriteArraySet = lsj.d) != null) {
            copyOnWriteArraySet.remove(hbe);
        }
    }

    @Override // com.oplus.aiunit.vision.sla
    public final tqj<Data> x() {
        lsj<Data> lsj = this.c;
        if (lsj == null) {
            return new tqj<>(null);
        }
        ReentrantReadWriteLock.ReadLock readLock = lsj.g.readLock();
        readLock.lock();
        try {
            tqj<Data> b = lsj.e().b();
            kg8.e("SelectionData", "getSegmentSelectedItems: " + b.c() + " selectedItems:" + lsj.e.size(), null);
            return b;
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.sla
    public final int y(int i) {
        lsj<Data> a2 = this.f4276a.a(i);
        StringBuilder sb = new StringBuilder("createSelectionData success, sid:");
        int i2 = a2.f6904a;
        sb.append(i2);
        kg8.A("SelectionModel", sb.toString());
        this.c = a2;
        a2.d.addAll(this.d);
        return i2;
    }
}
