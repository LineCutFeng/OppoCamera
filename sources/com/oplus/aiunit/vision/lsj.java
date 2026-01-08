package com.oplus.aiunit.vision;

import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SelectionData.kt */
/* loaded from: classes8.dex */
public final class lsj<T> implements CoroutineScope {
    public static final AtomicInteger h = new AtomicInteger(1000);

    /* renamed from: a  reason: collision with root package name */
    public final int f6904a;
    public final /* synthetic */ kmn b;
    public volatile Set<? extends T> c;
    public final CopyOnWriteArraySet<fbe<T>> d;
    public final LinkedHashSet<T> e;
    public final Lazy f;
    public final ReentrantReadWriteLock g;

    /* compiled from: SelectionData.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<vqj<T>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final vqj<T> invoke() {
            return new vqj<>();
        }
    }

    /* compiled from: SelectionData.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ T $item;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(T t) {
            super(0);
            this.$item = t;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gx2.a(new StringBuilder("unSelectItem: unChangeItems contains "), this.$item, ". cannot select it.");
        }
    }

    /* compiled from: SelectionData.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Set<T> $items;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Set<? extends T> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Set<? extends T> set) {
            super(0);
            this.$items = set;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "selectItems, items:" + this.$items;
        }
    }

    /* compiled from: SelectionData.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ T $item;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(T t) {
            super(0);
            this.$item = t;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gx2.a(new StringBuilder("unSelectItem: unChangeItems contains "), this.$item, ". cannot unselect it.");
        }
    }

    public lsj() {
        this((Object) null);
    }

    public static String d(Collection collection) {
        if (collection.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : collection) {
            int i2 = i + 1;
            if (i >= 5) {
                break;
            }
            sb.append(obj);
            sb.append(",");
            i = i2;
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public static void j(lsj lsj, Object obj, boolean z, int i) {
        if ((i & 1) != 0) {
            obj = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        lsj.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(lsj, tfj.i(Dispatchers.INSTANCE), null, new ksj(lsj, z, obj, null), 2, null);
    }

    public final void a() {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = this.g;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            kg8.e("SelectionData", TrackHelper.KEY_CANCEL, null);
            this.e.clear();
            vqj<T> e = e();
            e.a().b.clear();
            e.b.b.clear();
            e.c.set(false);
            Set emptySet = SetsKt.emptySet();
            Intrinsics.checkNotNullParameter(emptySet, "value");
            this.c = CollectionsKt.toSet(emptySet);
            j(this, null, true, 1);
            Unit unit = Unit.INSTANCE;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    public final Set<T> b() {
        return CollectionsKt.toSet(this.c);
    }

    public final vqj<T> e() {
        return (vqj) this.f.getValue();
    }

    public final int f(boolean z) {
        int i;
        ReentrantReadWriteLock.ReadLock readLock = this.g.readLock();
        readLock.lock();
        try {
            boolean W = bi8.W();
            LinkedHashSet<T> linkedHashSet = this.e;
            if (W) {
                kg8.A("SelectionData", "getSelectedItemCount excludeUnChange:" + z + ", count:" + linkedHashSet.size());
            }
            if (z) {
                i = SetsKt.minus((Set) linkedHashSet, (Iterable) b()).size();
            } else {
                i = linkedHashSet.size();
            }
            return i;
        } finally {
            readLock.unlock();
        }
    }

    public final Set<T> g(int i, int i2, boolean z) {
        ReentrantReadWriteLock.ReadLock readLock = this.g.readLock();
        readLock.lock();
        LinkedHashSet<T> linkedHashSet = this.e;
        if (z) {
            try {
                linkedHashSet = (LinkedHashSet<T>) SetsKt.minus((Set) linkedHashSet, (Iterable) b());
            } catch (Throwable th) {
                readLock.unlock();
                throw th;
            }
        }
        List list = CollectionsKt.toList(linkedHashSet);
        Set<T> set = CollectionsKt.toSet(list.subList(i, RangesKt.coerceAtMost(i2 + i, list.size())));
        readLock.unlock();
        return set;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b.getCoroutineContext();
    }

    public final Set<T> h(boolean z) {
        Set<T> set;
        ReentrantReadWriteLock.ReadLock readLock = this.g.readLock();
        readLock.lock();
        try {
            LinkedHashSet<T> linkedHashSet = this.e;
            if (z) {
                set = b();
            } else {
                set = SetsKt.emptySet();
            }
            return new LinkedHashSet(SetsKt.minus((Set) linkedHashSet, (Iterable) set));
        } finally {
            readLock.unlock();
        }
    }

    public final boolean i(T t) {
        ReentrantReadWriteLock.ReadLock readLock = this.g.readLock();
        readLock.lock();
        try {
            boolean contains = this.e.contains(t);
            if (bi8.W()) {
                kg8.A("SelectionData", "isItemSelected item:" + t + ", result:" + contains);
            }
            return contains;
        } finally {
            readLock.unlock();
        }
    }

    public final boolean l(T t, boolean z) {
        int i;
        boolean z2;
        if (bi8.f2380a) {
            kg8.e("SelectionData", "selectItem, item:" + t, null);
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.g;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (b().contains(t)) {
                kg8.i("SelectionData", new b(t), 2);
                z2 = false;
            } else {
                z2 = this.e.add(t);
                vqj<T> e = e();
                if (e.a().a(t)) {
                    e.c.set(true);
                }
                if (z) {
                    j(this, t, false, 2);
                }
            }
            return z2;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    /* JADX INFO: finally extract failed */
    public final boolean m(Set<? extends T> set) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(set, "items");
        kg8.i("SelectionData", new c(set), 2);
        Set<T> minus = SetsKt.minus((Set) set, (Iterable) b());
        if (minus.isEmpty()) {
            kg8.e("SelectionData", "selectItems, items isNullOrEmpty", null);
            return false;
        }
        if (bi8.W()) {
            kg8.A("SelectionData", "selectItems, items:" + d(set) + ", count:" + set.size() + ", realCount:" + minus.size());
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.g;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i2 = 0; i2 < i; i2++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.e.addAll(minus);
            vqj<T> e = e();
            e.getClass();
            Intrinsics.checkNotNullParameter(minus, "realItems");
            tqj<T> a2 = e.a();
            a2.getClass();
            Intrinsics.checkNotNullParameter(minus, "realItems");
            loop1: while (true) {
                z = false;
                for (T t : minus) {
                    if (a2.a(t) || z) {
                        z = true;
                    }
                }
            }
            if (z) {
                e.c.set(true);
            }
            for (int i3 = 0; i3 < i; i3++) {
                readLock.lock();
            }
            writeLock.unlock();
            j(this, null, false, 3);
            return true;
        } catch (Throwable th) {
            for (int i4 = 0; i4 < i; i4++) {
                readLock.lock();
            }
            writeLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    public final boolean n(T t, boolean z) {
        int i;
        boolean z2;
        ReentrantReadWriteLock reentrantReadWriteLock = this.g;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (b().contains(t)) {
                kg8.i("SelectionData", new d(t), 2);
                z2 = false;
            } else {
                z2 = this.e.remove(t);
                vqj<T> e = e();
                if (e.a().e(t)) {
                    e.c.set(true);
                }
                if (z) {
                    j(this, t, false, 2);
                }
            }
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            if (bi8.W()) {
                kg8.A("SelectionData", "unSelectItem item:" + t + ", result:" + this);
            }
            return z2;
        } catch (Throwable th) {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    public final boolean o(Set<? extends T> set) {
        int i;
        Intrinsics.checkNotNullParameter(set, "items");
        kg8.e("SelectionData", "unSelectItems, items:" + set, null);
        Set minus = SetsKt.minus((Set) set, (Iterable) b());
        if (minus.isEmpty()) {
            kg8.e("SelectionData", "unSelectItems, items isNullOrEmpty", null);
            return false;
        }
        if (bi8.W()) {
            kg8.A("SelectionData", "unSelectItems, items:" + d(set) + ", count:" + set.size() + ", realCount:" + minus.size());
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.g;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i2 = 0; i2 < i; i2++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.e.removeAll(minus);
            e().c(minus);
            for (int i3 = 0; i3 < i; i3++) {
                readLock.lock();
            }
            writeLock.unlock();
            j(this, null, false, 3);
            return true;
        } catch (Throwable th) {
            for (int i4 = 0; i4 < i; i4++) {
                readLock.lock();
            }
            writeLock.unlock();
            throw th;
        }
    }

    public lsj(int i) {
        this.f6904a = i;
        this.b = new kmn();
        this.c = SetsKt.emptySet();
        this.d = new CopyOnWriteArraySet<>();
        this.e = new LinkedHashSet<>();
        this.f = LazyKt.lazy(a.INSTANCE);
        this.g = new ReentrantReadWriteLock();
    }

    public /* synthetic */ lsj(Object obj) {
        this(h.getAndIncrement());
    }
}
