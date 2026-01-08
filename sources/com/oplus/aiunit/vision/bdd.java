package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* compiled from: MultiStack.kt */
@SourceDebugExtension({"SMAP\nMultiStack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiStack.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/stack/MultiStack\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,159:1\n1549#2:160\n1620#2,3:161\n*S KotlinDebug\n*F\n+ 1 MultiStack.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/stack/MultiStack\n*L\n49#1:160\n49#1:161,3\n*E\n"})
/* loaded from: classes10.dex */
public final class bdd<T> implements wda<T> {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayDeque<a<T>> f2322a = new ArrayDeque<>();

    /* compiled from: MultiStack.kt */
    /* loaded from: classes10.dex */
    public static final class a<T> implements qma<T> {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayDeque<T> f2323a = new ArrayDeque<>();
        public final ArrayDeque<T> b = new ArrayDeque<>();

        @Override // com.oplus.aiunit.vision.qma
        public final T a() {
            T removeLastOrNull;
            ArrayDeque<T> arrayDeque = this.f2323a;
            if (arrayDeque.isEmpty() || (removeLastOrNull = arrayDeque.removeLastOrNull()) == null) {
                return null;
            }
            this.b.add(removeLastOrNull);
            return removeLastOrNull;
        }

        @Override // com.oplus.aiunit.vision.qma
        public final boolean b() {
            return !this.f2323a.isEmpty();
        }

        @Override // com.oplus.aiunit.vision.qma
        public final List<T> clear() {
            this.b.clear();
            ArrayDeque<T> arrayDeque = this.f2323a;
            List<T> list = CollectionsKt.toList(arrayDeque);
            arrayDeque.clear();
            return list;
        }

        @Override // com.oplus.aiunit.vision.qma
        public final boolean d() {
            return !this.b.isEmpty();
        }

        @Override // com.oplus.aiunit.vision.qma
        public final List<T> e() {
            return CollectionsKt.reversed(this.f2323a);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: java.lang.Object */
        /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: kotlin.collections.ArrayDeque<T> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.qma
        public final void g(Function1<? super T, Unit> function1) {
            ArrayDeque<T> arrayDeque = this.b;
            if (arrayDeque.isEmpty()) {
                function1.invoke(null);
                return;
            }
            T removeLastOrNull = arrayDeque.removeLastOrNull();
            function1.invoke(removeLastOrNull);
            if (removeLastOrNull != 0) {
                this.f2323a.add(removeLastOrNull);
            }
        }

        @Override // com.oplus.aiunit.vision.qma
        public final T peek() {
            return this.f2323a.lastOrNull();
        }

        @Override // com.oplus.aiunit.vision.qma
        public final T pop() {
            T removeLastOrNull;
            ArrayDeque<T> arrayDeque = this.f2323a;
            if (!arrayDeque.isEmpty() && (removeLastOrNull = arrayDeque.removeLastOrNull()) != null) {
                return removeLastOrNull;
            }
            return null;
        }

        @Override // com.oplus.aiunit.vision.qma
        public final void push(T t) {
            this.f2323a.add(t);
            this.b.clear();
        }
    }

    @Override // com.oplus.aiunit.vision.qma
    public final T a() {
        a<T> k = k();
        if (k != null) {
            return k.a();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.qma
    public final boolean b() {
        a<T> k = k();
        if (k != null) {
            return k.b();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.wda
    public final List<T> c() {
        a<T> lastOrNull = this.f2322a.lastOrNull();
        if (lastOrNull != null) {
            return lastOrNull.clear();
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.oplus.aiunit.vision.qma
    public final List<T> clear() {
        ArrayList arrayList = new ArrayList();
        int f = f();
        for (int i = 0; i < f; i++) {
            arrayList.addAll(j());
        }
        i();
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.qma
    public final boolean d() {
        a<T> k = k();
        if (k != null) {
            return k.d();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.qma
    public final List<T> e() {
        IntProgression downTo = RangesKt.downTo(f() - 1, 0);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(downTo, 10));
        Iterator<Integer> it = downTo.iterator();
        while (it.hasNext()) {
            arrayList.add(h(((IntIterator) it).nextInt()));
        }
        return CollectionsKt.flatten(arrayList);
    }

    @Override // com.oplus.aiunit.vision.wda
    public final int f() {
        return this.f2322a.size();
    }

    @Override // com.oplus.aiunit.vision.qma
    public final void g(Function1<? super T, Unit> function1) {
        a<T> k = k();
        if (k != null) {
            k.g(function1);
        }
    }

    @Override // com.oplus.aiunit.vision.wda
    public final List<T> h(int i) {
        List<T> e;
        a aVar = (a) CollectionsKt.getOrNull(this.f2322a, i);
        if (aVar == null || (e = aVar.e()) == null) {
            return CollectionsKt.emptyList();
        }
        return e;
    }

    @Override // com.oplus.aiunit.vision.wda
    public final void i() {
        this.f2322a.add(new a<>());
    }

    @Override // com.oplus.aiunit.vision.wda
    public final List<T> j() {
        a<T> removeLastOrNull = this.f2322a.removeLastOrNull();
        if (removeLastOrNull == null) {
            return CollectionsKt.emptyList();
        }
        return removeLastOrNull.e();
    }

    public final a<T> k() {
        return this.f2322a.lastOrNull();
    }

    @Override // com.oplus.aiunit.vision.qma
    public final T peek() {
        a<T> k = k();
        if (k != null) {
            return k.peek();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.qma
    public final T pop() {
        a<T> k = k();
        if (k != null) {
            return k.pop();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.qma
    public final void push(T t) {
        a<T> k = k();
        if (k != null) {
            k.push(t);
        }
    }
}
